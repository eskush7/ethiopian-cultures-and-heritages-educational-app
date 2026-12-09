package src;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * DatabaseHelper — single entry point for all SQLite access.
 *
 * On first run it:
 *   1. Creates culture_app.db in the project root
 *   2. Creates all tables
 *   3. Seeds every table from DataStore.java
 *
 * After the first run the seed is skipped (tables are not empty).
 * All other files call DatabaseHelper instead of DataStore directly.
 */
public class DatabaseHelper {

    // ── DB file sits in the project root folder ───────────────────────────
    private static final String DB_URL = "jdbc:sqlite:culture_app.db";

    // ═════════════════════════════════════════════════════════════════════
    //  INIT  —  call once from MainFrame before the UI opens
    // ═════════════════════════════════════════════════════════════════════
    public static void init() {
        try (Connection conn = connect()) {
            createTables(conn);
            if (isEmpty(conn, "instruments")) {
                seedAll(conn);
                System.out.println("[DB] Database seeded successfully.");
            } else {
                System.out.println("[DB] Database already seeded, skipping.");
            }
        } catch (SQLException e) {
            System.err.println("[DB] Init error: " + e.getMessage());
        }
    }

    // ── Open connection ───────────────────────────────────────────────────
    private static Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    // ── Check if a table is empty ─────────────────────────────────────────
    private static boolean isEmpty(Connection conn, String table) throws SQLException {
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery("SELECT COUNT(*) FROM " + table)) {
            return rs.getInt(1) == 0;
        }
    }

    // ═════════════════════════════════════════════════════════════════════
    //  CREATE TABLES
    // ═════════════════════════════════════════════════════════════════════
    private static void createTables(Connection conn) throws SQLException {
        try (Statement st = conn.createStatement()) {
            st.executeUpdate("PRAGMA foreign_keys = ON;");

            // ── instruments ──────────────────────────────────────────────
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS instruments (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    name        TEXT    NOT NULL,
                    description TEXT    NOT NULL,
                    image_path  TEXT,
                    material    TEXT
                );
            """);

            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS instrument_qa (
                    id            INTEGER PRIMARY KEY AUTOINCREMENT,
                    instrument_id INTEGER NOT NULL REFERENCES instruments(id),
                    question      TEXT    NOT NULL,
                    answer        TEXT    NOT NULL
                );
            """);

            // ── historical places ─────────────────────────────────────────
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS historical_places (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    name        TEXT    NOT NULL,
                    description TEXT    NOT NULL,
                    image_path  TEXT,
                    period      TEXT
                );
            """);

            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS place_qa (
                    id       INTEGER PRIMARY KEY AUTOINCREMENT,
                    place_id INTEGER NOT NULL REFERENCES historical_places(id),
                    question TEXT    NOT NULL,
                    answer   TEXT    NOT NULL
                );
            """);

            // ── cultural festivals ────────────────────────────────────────
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS festivals (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    name        TEXT    NOT NULL,
                    description TEXT    NOT NULL,
                    image_path  TEXT,
                    region      TEXT,
                    status      TEXT
                );
            """);

            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS festival_qa (
                    id          INTEGER PRIMARY KEY AUTOINCREMENT,
                    festival_id INTEGER NOT NULL REFERENCES festivals(id),
                    question    TEXT    NOT NULL,
                    answer      TEXT    NOT NULL
                );
            """);

            // ── quiz questions ────────────────────────────────────────────
            st.executeUpdate("""
                CREATE TABLE IF NOT EXISTS quiz_questions (
                    id             INTEGER PRIMARY KEY AUTOINCREMENT,
                    category       TEXT    NOT NULL,
                    question       TEXT    NOT NULL,
                    correct_answer TEXT    NOT NULL,
                    option1        TEXT    NOT NULL,
                    option2        TEXT    NOT NULL,
                    option3        TEXT    NOT NULL,
                    option4        TEXT    NOT NULL
                );
            """);
        }
    }

    // ═════════════════════════════════════════════════════════════════════
    //  SEED  —  pulls data straight from DataStore so nothing is duplicated
    // ═════════════════════════════════════════════════════════════════════
    private static void seedAll(Connection conn) throws SQLException {
        conn.setAutoCommit(false);   // wrap everything in one transaction
        try {
            seedInstruments(conn);
            seedHistoricalPlaces(conn);
            seedFestivals(conn);
            seedQuizQuestions(conn);
            conn.commit();
        } catch (SQLException e) {
            conn.rollback();
            throw e;
        } finally {
            conn.setAutoCommit(true);
        }
    }

    private static void seedInstruments(Connection conn) throws SQLException {
        String insItem = "INSERT INTO instruments(name,description,image_path,material) VALUES(?,?,?,?)";
        String insQA   = "INSERT INTO instrument_qa(instrument_id,question,answer) VALUES(?,?,?)";
        for (CulturalItem item : DataStore.getInstruments()) {
            Instrument inst = (Instrument) item;
            try (PreparedStatement ps = conn.prepareStatement(insItem, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, inst.getName());
                ps.setString(2, inst.getDescription());
                ps.setString(3, inst.getImagePath());
                ps.setString(4, inst.getMaterial());
                ps.executeUpdate();
                long id = getGeneratedId(ps);
                insertQA(conn, insQA, id, inst.getQaPairs());
            }
        }
    }

    private static void seedHistoricalPlaces(Connection conn) throws SQLException {
        String insItem = "INSERT INTO historical_places(name,description,image_path,period) VALUES(?,?,?,?)";
        String insQA   = "INSERT INTO place_qa(place_id,question,answer) VALUES(?,?,?)";
        for (CulturalItem item : DataStore.getHistoricalPlaces()) {
            Kingdom k = (Kingdom) item;
            try (PreparedStatement ps = conn.prepareStatement(insItem, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, k.getName());
                ps.setString(2, k.getDescription());
                ps.setString(3, k.getImagePath());
                ps.setString(4, k.getPeriod());
                ps.executeUpdate();
                long id = getGeneratedId(ps);
                insertQA(conn, insQA, id, k.getQaPairs());
            }
        }
    }

    private static void seedFestivals(Connection conn) throws SQLException {
        String insItem = "INSERT INTO festivals(name,description,image_path,region,status) VALUES(?,?,?,?,?)";
        String insQA   = "INSERT INTO festival_qa(festival_id,question,answer) VALUES(?,?,?)";
        for (CulturalItem item : DataStore.getCulturalFestivals()) {
            Tradition t = (Tradition) item;
            try (PreparedStatement ps = conn.prepareStatement(insItem, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, t.getName());
                ps.setString(2, t.getDescription());
                ps.setString(3, t.getImagePath());
                ps.setString(4, t.getRegion());
                ps.setString(5, t.getStatus());
                ps.executeUpdate();
                long id = getGeneratedId(ps);
                insertQA(conn, insQA, id, t.getQaPairs());
            }
        }
    }

    private static void seedQuizQuestions(Connection conn) throws SQLException {
        String ins = """
            INSERT INTO quiz_questions(category,question,correct_answer,option1,option2,option3,option4)
            VALUES(?,?,?,?,?,?,?)
        """;
        seedQuizCategory(conn, ins, "instruments",        DataStore.getInstrumentsQuiz());
        seedQuizCategory(conn, ins, "historical_places",  DataStore.getHistoricalPlacesQuiz());
        seedQuizCategory(conn, ins, "festivals",          DataStore.getCulturalFestivalsQuiz());
    }

    private static void seedQuizCategory(Connection conn, String sql,
                                         String category,
                                         List<CulturalItem.QuizQuestion> questions)
            throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (CulturalItem.QuizQuestion q : questions) {
                ps.setString(1, category);
                ps.setString(2, q.question);
                ps.setString(3, q.correctAnswer);
                // options array always has 4 entries (see DataStore.qq())
                ps.setString(4, q.options[0]);
                ps.setString(5, q.options[1]);
                ps.setString(6, q.options[2]);
                ps.setString(7, q.options[3]);
                ps.executeUpdate();
            }
        }
    }

    // ── Helper: insert Q&A pairs for any parent table ─────────────────────
    private static void insertQA(Connection conn, String sql, long parentId,
                                  List<String[]> pairs) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (String[] pair : pairs) {
                ps.setLong(1, parentId);
                ps.setString(2, pair[0]);
                ps.setString(3, pair[1]);
                ps.executeUpdate();
            }
        }
    }

    // ── Helper: read auto-generated PK after an INSERT ────────────────────
    private static long getGeneratedId(PreparedStatement ps) throws SQLException {
        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) return rs.getLong(1);
            throw new SQLException("No generated key returned.");
        }
    }

    // ═════════════════════════════════════════════════════════════════════
    //  PUBLIC READ METHODS  —  used by ListScreen / DetailScreen
    // ═════════════════════════════════════════════════════════════════════

    public static List<CulturalItem> getInstruments() {
        List<CulturalItem> list = new ArrayList<>();
        String sql = "SELECT i.id, i.name, i.description, i.image_path, i.material, " +
                     "q.question, q.answer " +
                     "FROM instruments i LEFT JOIN instrument_qa q ON q.instrument_id = i.id " +
                     "ORDER BY i.id, q.id";
        try (Connection conn = connect();
             Statement  st   = conn.createStatement();
             ResultSet  rs   = st.executeQuery(sql)) {
            list = buildItems(rs, "instruments");
        } catch (SQLException e) {
            System.err.println("[DB] getInstruments: " + e.getMessage());
        }
        return list;
    }

    public static List<CulturalItem> getHistoricalPlaces() {
        List<CulturalItem> list = new ArrayList<>();
        String sql = "SELECT p.id, p.name, p.description, p.image_path, p.period, " +
                     "q.question, q.answer " +
                     "FROM historical_places p LEFT JOIN place_qa q ON q.place_id = p.id " +
                     "ORDER BY p.id, q.id";
        try (Connection conn = connect();
             Statement  st   = conn.createStatement();
             ResultSet  rs   = st.executeQuery(sql)) {
            list = buildItems(rs, "historical_places");
        } catch (SQLException e) {
            System.err.println("[DB] getHistoricalPlaces: " + e.getMessage());
        }
        return list;
    }

    public static List<CulturalItem> getCulturalFestivals() {
        List<CulturalItem> list = new ArrayList<>();
        String sql = "SELECT f.id, f.name, f.description, f.image_path, f.region, f.status, " +
                     "q.question, q.answer " +
                     "FROM festivals f LEFT JOIN festival_qa q ON q.festival_id = f.id " +
                     "ORDER BY f.id, q.id";
        try (Connection conn = connect();
             Statement  st   = conn.createStatement();
             ResultSet  rs   = st.executeQuery(sql)) {
            list = buildItems(rs, "festivals");
        } catch (SQLException e) {
            System.err.println("[DB] getCulturalFestivals: " + e.getMessage());
        }
        return list;
    }

    public static List<CulturalItem.QuizQuestion> getQuiz(String category) {
        List<CulturalItem.QuizQuestion> list = new ArrayList<>();
        String sql = "SELECT question, correct_answer, option1, option2, option3, option4 " +
                     "FROM quiz_questions WHERE category = ?";
        try (Connection conn = connect();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, category);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new CulturalItem.QuizQuestion(
                        rs.getString("question"),
                        rs.getString("correct_answer"),
                        new String[]{
                            rs.getString("option1"),
                            rs.getString("option2"),
                            rs.getString("option3"),
                            rs.getString("option4")
                        }
                    ));
                }
            }
        } catch (SQLException e) {
            System.err.println("[DB] getQuiz(" + category + "): " + e.getMessage());
        }
        Collections.shuffle(list);
        return list;
    }

    // ═════════════════════════════════════════════════════════════════════
    //  PRIVATE BUILDER  —  converts a JOIN ResultSet into CulturalItem list
    // ═════════════════════════════════════════════════════════════════════
    private static List<CulturalItem> buildItems(ResultSet rs, String table) throws SQLException {
        List<CulturalItem> list = new ArrayList<>();
        CulturalItem current = null;
        int lastId = -1;

        while (rs.next()) {
            int id = rs.getInt("id");

            if (id != lastId) {
                // new item row
                switch (table) {
                    case "instruments" ->
                        current = new Instrument(
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getString("image_path"),
                            rs.getString("material"));
                    case "historical_places" ->
                        current = new Kingdom(
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getString("image_path"),
                            rs.getString("period"));
                    case "festivals" ->
                        current = new Tradition(
                            rs.getString("name"),
                            rs.getString("description"),
                            rs.getString("image_path"),
                            rs.getString("region"),
                            rs.getString("status"));
                }
                list.add(current);
                lastId = id;
            }

            // attach Q&A row if present
            String question = rs.getString("question");
            if (question != null && current != null) {
                current.addQA(question, rs.getString("answer"));
            }
        }
        return list;
    }
}