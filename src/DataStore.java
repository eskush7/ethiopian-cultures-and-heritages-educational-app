package src;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class DataStore {

    // ═══════════════════════════════════════════════════════════════
    //  INSTRUMENTS
    // ═══════════════════════════════════════════════════════════════
    public static List<CulturalItem> getInstruments() {
        List<CulturalItem> list = new ArrayList<>();

        Instrument krar = new Instrument("Krar",
            "The Krar is a 5- or 6-stringed bowl-shaped lyre played all across Ethiopia and neighboring Eritrea. " +
            "Tuned to a pentatonic scale, it produces a bright, buzzing tone and is the instrument most associated " +
            "with everyday secular Ethiopian music — heard in homes, bars, and on stage alike.",
            "images/Kirar.jpg", "Wood and animal hide");
        krar.addQA("What kind of instrument is the Krar?",
            "The Krar is a bowl-shaped lyre — a small, round resonating chamber with two arms and a crossbar that the strings stretch across. " +
            "It usually has 5 or 6 strings tuned to a pentatonic (5-note) scale, and players either pluck or strum it with their fingers or a small plectrum.");
        krar.addQA("What is it made of?",
            "The bowl-shaped body is traditionally carved from wood or made from a hollowed gourd, then covered with stretched animal hide (like goat skin) " +
            "to form a resonating surface, similar to a drum head. The strings were once made from animal gut but are now usually nylon, and modern Krars can even be electrically amplified, much like an electric guitar.");
        krar.addQA("Where is it played?",
            "The Krar is one of the most widespread instruments in Ethiopia, especially popular among the Amhara people, and is also played in Eritrea. " +
            "You'll hear it in traditional bands, theatre troupes, weddings, and casual gatherings across the country.");
        krar.addQA("When is it used?",
            "It's used in celebrations, festivals, and informal social music-making. Unlike some Ethiopian instruments tied strictly to church ceremony, " +
            "the Krar is considered a 'secular' instrument — in fact, old tradition sometimes jokingly nicknamed it 'the devil's instrument' because of its association with worldly, fun music rather than solemn religious music.");
        list.add(krar);

        Instrument masenqo = new Instrument("Masenqo",
            "The Masenqo (also spelled Masinko) is a single-stringed bowed lute with a diamond-shaped body, and it is the " +
            "signature instrument of Azmari musicians — traveling singer-poets who use it to accompany witty, improvised storytelling songs.",
            "images/Masinko.jpg", "Wood with horsehair bow");
        masenqo.addQA("What kind of instrument is the Masenqo?",
            "It is a single-stringed bowed lute: a diamond-shaped wooden frame is covered with stretched animal skin, and a single string runs up a long neck. " +
            "The player draws a curved bow across the string while pressing on it with their fingers to change the pitch, similar to a violin but much simpler.");
        masenqo.addQA("What is the bow made of?",
            "The bow is strung with horsehair, just like a violin bow, stretched between the two ends of a curved wooden stick. " +
            "Players often dust the horsehair with resin so it grips the string and produces a clear, singing tone.");
        masenqo.addQA("Who traditionally plays it?",
            "Azmari musicians are the traditional players — wandering singer-entertainers found especially in Amhara areas, who perform at weddings, parties, " +
            "and azmari-bet (music houses) using clever, often improvised lyrics that can praise guests, poke fun, or comment on current events.");
        masenqo.addQA("What is it used for?",
            "It's used to play songs that tell stories, praise people, or playfully tease the audience — Azmari performances are famous for their wordplay called 'wax and gold,' " +
            "where lyrics carry a surface meaning and a hidden, deeper meaning at the same time.");
        list.add(masenqo);

        Instrument kebero = new Instrument("Kebero",
            "The Kebero is a large, double-headed drum at the heart of Ethiopian Orthodox church music, played by deacons " +
            "during chants, hymns, and festival processions to set the rhythm for the whole congregation.",
            "images/kebero.jpg", "Wood and cowhide");
        kebero.addQA("What type of instrument is the Kebero?",
            "It is a large, barrel- or conical-shaped double-headed drum — meaning it has a drumhead stretched over both ends, " +
            "so it can be played from either side and produces a deep, resonant boom.");
        kebero.addQA("What is it made of?",
            "The body is carved from a hollowed wooden log, and cowhide (or other animal hide) is stretched tightly over both open ends and laced or pegged in place " +
            "to create the two drumheads.");
        kebero.addQA("Where is it used?",
            "It is used in Ethiopian Orthodox church ceremonies, where it accompanies sacred chanting, hymn-singing (called zema), and rhythmic dancing during major festivals like Timket and Meskel.");
        kebero.addQA("How is it played?",
            "It is played with both hands striking the two drumheads, often while the drum hangs from a strap around the player's neck or shoulder so they can move and dance " +
            "while keeping the beat for the choir of deacons.");
        list.add(kebero);

        Instrument washint = new Instrument("Washint",
            "The Washint is a simple, traditional bamboo flute played by shepherds and folk musicians throughout the Ethiopian " +
            "countryside, often heard drifting across the hills as herders pass the time while watching their cattle.",
            "images/washent.jpg", "Bamboo or wood");
        washint.addQA("What is the Washint made of?",
            "It is made of bamboo or light wood, hollowed out into a simple tube with finger holes cut along its length — a design found in many cultures around the world.");
        washint.addQA("Who traditionally plays the Washint?",
            "Shepherds and folk musicians play it, especially in rural highland areas, where herders pass long hours in the fields by playing improvised, breathy melodies.");
        washint.addQA("How do you play it?",
            "You blow air across or into one end while covering and uncovering the finger holes with your fingers to change the pitch, similar to a recorder, " +
            "letting players bend and slide between notes for an expressive, almost vocal-like sound.");
        washint.addQA("What type of instrument is it?",
            "It is a wind instrument — specifically an end-blown flute — and one of the oldest and simplest instrument types in Ethiopian folk music.");
        list.add(washint);

        Instrument begena = new Instrument("Begena",
            "The Begena is a large, ten-stringed lyre often called 'King David's Harp' because, according to legend, it was " +
            "brought to Ethiopia from Israel by Emperor Menelik I, who received it from his father, King David himself. It makes a " +
            "deep, hypnotic buzzing sound used for quiet prayer and reflection rather than lively entertainment.",
            "images/begena.jpg", "Large wooden lyre, 10 strings");
        begena.addQA("How many strings does the Begena have?",
            "The Begena has 10 strings, traditionally made from sheep's intestines, which are said to symbolize the Ten Commandments.");
        begena.addQA("Which Biblical king is it linked to?",
            "It is associated with the Biblical King David — Ethiopian tradition holds that Menelik I carried the instrument from Jerusalem around the 10th century BC, " +
            "which is why it's still nicknamed 'the Harp of King David' today.");
        begena.addQA("What kind of sound does it make?",
            "It makes a deep, buzzing, meditative sound, produced by small leather thongs along the bridge that softly rattle against each string as it vibrates, " +
            "giving the Begena its unmistakable, almost otherworldly hum.");
        begena.addQA("When is it played?",
            "It is played during religious fasting periods and quiet evening meditation, especially by monks and devout Ethiopian Orthodox Christians, " +
            "who consider its sound calming for the soul rather than music for dancing or celebration.");
        list.add(begena);

        Instrument meleket = new Instrument("Meleket",
            "The Meleket is a long, straight ceremonial trumpet used in grand Ethiopian Orthodox church celebrations, where its " +
            "deep, far-carrying blast announces important moments in religious processions.",
            "images/meleket.jpg", "Long brass trumpet");
        meleket.addQA("What does the Meleket look like?",
            "It is a very long, straight trumpet with no valves or curves — just a simple, elongated tube that can stretch over a meter in length, " +
            "often carried upright or rested on a player's shoulder.");
        meleket.addQA("What is it made of?",
            "It is made of metal, usually brass or a similar alloy, shaped into a long, narrow tube that widens slightly at the bell end to project sound.");
        meleket.addQA("Where is it used?",
            "It is used in Ethiopian Orthodox church celebrations and royal or ceremonial processions, where its blast traditionally signaled the arrival of " +
            "important religious or political figures.");
        meleket.addQA("What sound does it make?",
            "It makes a loud, deep, ceremonial blast that carries over long distances — historically it was used almost like a herald's announcement, " +
            "letting people know a procession or important event was beginning.");
        list.add(meleket);

        Instrument tsenatsel = new Instrument("Tsenatsel",
            "The Tsenatsel is a metal rattle, or sistrum, shaken rhythmically by deacons during Ethiopian Orthodox church music — " +
            "an instrument with roots stretching back to ancient Egyptian and Aksumite religious ceremony.",
            "images/tsenatsel.jpg", "Metal rattle / sistrum");
        tsenatsel.addQA("What type of instrument is the Tsenatsel?",
            "It is a metal rattle called a sistrum — a handheld frame instrument that's shaken rather than struck or blown, producing a bright, jingling rhythm.");
        tsenatsel.addQA("What is it made of?",
            "It is made of metal, usually with a handle and a U-shaped or looped frame, strung with small metal discs or rings that rattle and chime against each other when shaken.");
        tsenatsel.addQA("Where is it used?",
            "It is used in Ethiopian Orthodox church music and ceremonies, especially alongside chanting and the Kebero drum during festival processions, " +
            "where its bright jingle helps mark the rhythm for dancing deacons.");
        tsenatsel.addQA("How do you play it?",
            "You shake it back and forth in time with the music, letting the metal pieces strike together to create a continuous, sparkling rattle that complements the deeper drumbeat.");
        list.add(tsenatsel);

        Instrument turumba = new Instrument("Turumba",
            "The Turumba is a small, easy-to-carry hand drum used in lively festive celebrations and traditional dances, " +
            "providing an energetic beat that gets crowds moving at weddings and street festivities.",
            "images/turumba.jpg", "Small wood and hide drum");
        turumba.addQA("What size is the Turumba?",
            "It is a small hand drum — much smaller than the church Kebero — making it easy to carry, hold under one arm, or even play while dancing or walking in a procession.");
        turumba.addQA("What is it made of?",
            "It is made of wood and animal hide, with a hollow wooden shell and a stretched hide head, similar in construction to other Ethiopian drums but built smaller and lighter.");
        turumba.addQA("When is it used?",
            "It is used in festive celebrations and traditional dances, especially at weddings and street parties, where its upbeat rhythm keeps dancers in time.");
        turumba.addQA("How do you play it?",
            "You hold it in one hand and hit the drum skin with the other, often using quick, light taps to produce fast, danceable rhythms.");
        list.add(turumba);

        return list;
    }

    // ═══════════════════════════════════════════════════════════════
    //  HISTORICAL PLACES
    // ═══════════════════════════════════════════════════════════════
    public static List<CulturalItem> getHistoricalPlaces() {
        List<CulturalItem> list = new ArrayList<>();

        Kingdom lalibela = new Kingdom("Lalibela Rock Churches",
            "Lalibela is a holy city in northern Ethiopia famous for 11 incredible churches that were not built up brick by " +
            "brick, but carved straight down into solid volcanic rock about 900 years ago — making them some of the most " +
            "extraordinary religious monuments anywhere in the world.",
            "images/lalibela1.jpg", "12th Century – Present");
        lalibela.addQA("Where is Lalibela found?",
            "Lalibela is in the Amhara region of northern Ethiopia, set high in the rugged mountains, which made it a remote and protected place for pilgrims for centuries.");
        lalibela.addQA("How old are the churches?",
            "They were built about 900 years ago in the 12th century, commissioned by King Lalibela of the Zagwe Dynasty, who wanted to create a 'New Jerusalem' for Ethiopian Christians who could not easily travel to the Holy Land.");
        lalibela.addQA("What are they made of?",
            "They are carved from solid red volcanic rock — no bricks, mortar, or separate stone blocks at all. Workers dug down from the surface and chiseled out each church " +
            "from a single, continuous piece of stone, including the doors, windows, and even interior pillars.");
        lalibela.addQA("Why is Lalibela special?",
            "It is a UNESCO World Heritage Site and one of the holiest cities for Ethiopian Orthodox Christians, who still worship inside the very same churches today, nearly nine centuries after they were carved, " +
            "making it a living place of pilgrimage rather than a museum.");
        lalibela.addQA("Who built Lalibela?",
            "King Lalibela of the Zagwe Dynasty ordered them to be built, and tradition says the king himself worked alongside the laborers as an act of devotion. " +
            "The city and the churches were later named after him.");
        list.add(lalibela);

        Kingdom axumObelisk = new Kingdom("Obelisk of Axum",
            "The Obelisks (or stelae) of Axum are giant, single-piece granite pillars carved over 1,700 years ago to mark the " +
            "royal tombs of ancient Aksumite kings, each one elaborately decorated to look like a multi-story building.",
            "images/The Stele of Axum 1.jpg", "1st – 7th Century AD");
        axumObelisk.addQA("Where are the Axum Obelisks found?",
            "They are in Axum city in the Tigray region of northern Ethiopia, standing in a field known as the Northern Stelae Park, alongside dozens of smaller, less ornate stelae.");
        axumObelisk.addQA("What were they built for?",
            "They mark the burial tombs of ancient Aksumite kings and nobles — taller, more elaborately carved obelisks generally marked more important graves underneath them.");
        axumObelisk.addQA("What are they made of?",
            "They are carved from single, solid pieces of granite-like stone (technically a rock called nepheline syenite), quarried nearby and dragged into place by enormous teams of laborers — " +
            "an extraordinary feat of ancient engineering.");
        axumObelisk.addQA("How tall is the tallest one?",
            "The most famous standing obelisk — known as the Obelisk of Axum — is about 24 meters tall, roughly as tall as an 8-floor building, and weighs around 160 tonnes. " +
            "An even larger one, the Great Stele, was about 33 meters tall but collapsed, likely during construction.");
        axumObelisk.addQA("How old are they?",
            "They are about 1,700 years old, carved by Aksumite craftsmen between the 3rd and 4th centuries AD, during the height of the powerful Kingdom of Aksum.");
        list.add(axumObelisk);

        Kingdom axumCity = new Kingdom("Ancient City of Axum",
            "Axum was the capital of the Aksumite Empire — one of the most powerful trading empires of the ancient world, " +
            "stretching its influence from the Red Sea coast deep into the African interior, and one of the very first states " +
            "anywhere to officially adopt Christianity.",
            "images/axum 2.jpg", "100 AD – 940 AD");
        axumCity.addQA("Where is Axum located?",
            "Axum is in the Tigray region of northern Ethiopia, in the highlands not far from the border with Eritrea.");
        axumCity.addQA("Why was Axum so important?",
            "It was the capital of the powerful Aksumite Empire and a major hub of international trade, connecting routes between the Roman world, Arabia, India, " +
            "and the African interior — ancient writers even ranked it among the greatest kingdoms of its time.");
        axumCity.addQA("What religion did they practice?",
            "The Aksumites were among the very first peoples in the world — and the first major kingdom in Africa — to officially adopt Christianity, during the reign of King Ezana in the 4th century AD.");
        axumCity.addQA("What can you find in Axum today?",
            "Ancient obelisks, royal tombs, palace ruins, inscribed stone tablets, and the famous Church of St. Mary of Zion, which Ethiopian tradition holds is the resting place of the Ark of the Covenant.");
        list.add(axumCity);

        Kingdom konso = new Kingdom("Konso Cultural Landscape",
            "Konso is a UNESCO World Heritage site in southern Ethiopia known for its dramatic stone-walled terraces, fortified " +
            "hilltop towns, and tall wooden grave statues called Waka — a living cultural tradition shaped by the same families " +
            "for more than 400 years.",
            "images/konso1.jpg", "21 generations, 400+ years");
        konso.addQA("Where is Konso found?",
            "Konso is in the southern part of Ethiopia, in what was formerly the SNNPR region (now part of the South Ethiopia Regional State).");
        konso.addQA("What are the Konso terraces?",
            "Amazing stepped farm fields carved into the dry, hilly landscape, built up generation after generation over more than 400 years — UNESCO traces the tradition back across " +
            "21 generations of Konso communities working the same land.");
        konso.addQA("What are Waka statues?",
            "Waka are tall, carved wooden statues placed on the graves of respected Konso warriors and leaders, often grouped together to honor an individual's heroic deeds and standing in the community.");
        konso.addQA("Is Konso a UNESCO site?",
            "Yes! Konso was added to the UNESCO World Heritage list in 2011, recognized as a living cultural landscape that shows remarkable adaptation to a harsh, dry environment.");
        list.add(konso);

        Kingdom gedeo = new Kingdom("Gedeo Cultural Landscape",
            "The Gedeo Cultural Landscape in southern Ethiopia is celebrated for its agroforestry — a farming tradition where " +
            "coffee, enset, and food crops are grown together underneath a canopy of native forest trees, sustaining both people " +
            "and biodiversity at the same time.",
            "images/gedeo1.jpg", "Ancient – Present");
        gedeo.addQA("Where is the Gedeo landscape?",
            "It is in the Gedeo zone of southern Ethiopia, in a fertile highland area known for both lush forests and rich agricultural traditions.");
        gedeo.addQA("What is special about Gedeo farming?",
            "They grow crops together with natural forest trees in a multi-layered system called agroforestry — coffee bushes, false-banana plants, and vegetables all share the same plot of land beneath taller shade trees, " +
            "instead of clearing the forest for single-crop fields.");
        gedeo.addQA("Why is it a UNESCO site?",
            "It shows how human communities can farm productively while living in harmony with nature for generations, preserving forest cover, soil health, and biodiversity rather than depleting them.");
        gedeo.addQA("What grows there?",
            "Coffee, enset (false banana), vegetables, and hundreds of native tree and plant species all grow together in the same layered system, supporting both farming families and local wildlife.");
        list.add(gedeo);

        Kingdom fasilides = new Kingdom("Fasil Ghebbi (Gondar Castles)",
            "Fasil Ghebbi, nicknamed the 'Camelot of Africa,' is a fortified royal compound in Gondar built in 1636 by Emperor " +
            "Fasilides, blending Ethiopian, Portuguese, Indian, and Arab architectural styles into a unique skyline of castles, " +
            "churches, and palaces.",
            "images/Fasilidis.jpg", "Built 1636, UNESCO 1979");
        fasilides.addQA("Who built Fasil Ghebbi?",
            "Emperor Fasilides built the first castle around 1636, after he settled in Gondar and made it Ethiopia's permanent capital, ending centuries of rulers moving between temporary royal camps.");
        fasilides.addQA("What is inside the compound?",
            "Within its 900-meter-long surrounding wall are around twenty palaces, royal buildings, decorated churches, monasteries, a royal library, and even stables and lion cages, " +
            "added by Fasilides and the emperors who ruled after him.");
        fasilides.addQA("What architectural styles does it blend?",
            "It combines traditional Ethiopian building methods with Portuguese, Indian (Hindu and Arab), and later Baroque influences brought to Gondar by Jesuit missionaries — " +
            "giving it a look that's sometimes compared to a medieval European castle transplanted into the Ethiopian highlands.");
        fasilides.addQA("Is it a UNESCO site?",
            "Yes! UNESCO inscribed Fasil Ghebbi as a World Heritage Site in 1979, recognizing it as an exceptional example of cultural exchange in architecture.");
        list.add(fasilides);

        Kingdom hararJugol = new Kingdom("Harar Jugol",
            "Harar Jugol is a walled medieval city in eastern Ethiopia, often called the 'fourth holiest city of Islam.' Inside " +
            "its 16th-century stone walls are 82 mosques, over 100 shrines, and a dense maze of narrow alleys lined with " +
            "colorful, distinctively decorated Harari houses.",
            "images/Harar Jugol.jpg", "Walls completed 16th c., UNESCO 2006");
        hararJugol.addQA("Why is Harar Jugol called Islam's fourth holiest city?",
            "It earned this reputation thanks to its remarkable concentration of mosques and shrines for such a small area — 82 mosques (three dating back to the 10th century) and over 100 shrines, " +
            "packed into a walled town of just about one square kilometer.");
        hararJugol.addQA("How big is the city wall?",
            "The Jugol wall stretches roughly 3.5 kilometers around the old town and was completed in the 16th century, with several historic gates that once divided the city into separate neighborhoods.");
        hararJugol.addQA("What is the city like inside the walls?",
            "It's a dense maze of about 368 narrow alleyways winding between traditional Harari townhouses, known for their bright interior decoration, alongside busy markets and Quranic schools.");
        hararJugol.addQA("Is Harar Jugol a UNESCO site?",
            "Yes! UNESCO inscribed Harar Jugol as a World Heritage Site in 2006, honoring it as an outstanding example of African-Islamic urban heritage.");
        list.add(hararJugol);

        Kingdom tiya = new Kingdom("Tiya Stelae",
            "Tiya is a UNESCO World Heritage site south of Addis Ababa containing dozens of mysterious carved stone stelae, " +
            "thought to mark ancient graves and decorated with enigmatic symbols including swords — their full meaning still " +
            "puzzles archaeologists today.",
            "images/Tiya.jpg", "10th–15th Century, UNESCO 1980");
        tiya.addQA("What are the Tiya stelae?",
            "They are large, upright carved stone monuments, or stelae, found in a field believed to be an ancient cemetery — the site contains dozens of stones, many decorated with mysterious symbols.");
        tiya.addQA("What do the carvings show?",
            "Most show carved swords along with various enigmatic signs that are unlike carvings found anywhere else in Ethiopia; some stones also carry symbols thought to represent women, possibly marking the graves of female leaders.");
        tiya.addQA("How old are the stelae?",
            "Researchers estimate they date to somewhere between the 10th and 15th centuries AD, though Ethiopia has a much older tradition of erecting megalithic stones stretching back many centuries before that.");
        tiya.addQA("Is Tiya a UNESCO site?",
            "Yes! Tiya was added to the UNESCO World Heritage list in 1980, recognized as one of the most important megalithic sites in Ethiopia, and it remains one of the least understood.");
        list.add(tiya);

        Kingdom alNejashi = new Kingdom("Al-Nejashi Mosque",
            "The Al-Nejashi Mosque in the town of Negash is believed to be the very first mosque built in Africa, founded in " +
            "the 7th century after the Aksumite king Ashama ibn Abjar gave refuge to early followers of the Prophet Muhammad " +
            "fleeing persecution in Mecca.",
            "images/al nejashi.jpg", "Founded 7th Century AD");
        alNejashi.addQA("Why is Al-Nejashi Mosque historically important?",
            "It marks the site of the very first Hijra (migration) in Islamic history — when early Muslims sought asylum in the Christian Kingdom of Aksum around 615 AD, " +
            "and the Aksumite king, called 'the Nejashi,' welcomed and protected them.");
        alNejashi.addQA("Who was the Nejashi?",
            "The Nejashi (also rendered Negus or Negash) was the title given to the Aksumite king who sheltered the Muslim migrants — believed to be King Ashama ibn Abjar — and the mosque and town are named in his honor.");
        alNejashi.addQA("Where is the mosque located?",
            "It stands in the small town of Negash in Ethiopia's Tigray region, and its grounds also contain tombs linked to several companions of the Prophet who stayed and were later buried there.");
        alNejashi.addQA("Why does it matter to both faiths?",
            "It stands as a powerful symbol of religious tolerance and coexistence between Christians and Muslims in Ethiopia, a relationship of mutual respect that historians trace back to this very moment in the 7th century.");
        list.add(alNejashi);

        Kingdom sofUmer = new Kingdom("Sof Umer Cave",
            "Sof Umer Cave is the longest cave system in Ethiopia, stretching over 15 kilometers through dramatic limestone " +
            "passages carved by an underground river — and it's also a sacred pilgrimage site, named after the Muslim holy " +
            "man who is said to have once taken refuge there.",
            "images/sof umer.jpg", "Bale Zone, Oromia");
        sofUmer.addQA("How long is the Sof Umer cave system?",
            "It stretches around 15 kilometers, making it the longest known cave in Ethiopia and one of the longest river caves in Africa.");
        sofUmer.addQA("How was the cave formed?",
            "It was carved out of limestone over thousands of years by the flowing Weyib River, which still runs through parts of the cave today, creating dramatic underground chambers and passages.");
        sofUmer.addQA("What is the 'Chamber of Columns'?",
            "It's the cave's most famous chamber, named for its huge natural limestone pillars that rise from floor to ceiling like the columns of an ancient temple.");
        sofUmer.addQA("Why is the cave considered sacred?",
            "It is named after Sheikh Sof Umer, a Muslim holy man said to have taken refuge there centuries ago, and the site remains an important place of religious significance for both Islamic and local Oromo traditions.");
        list.add(sofUmer);

        Kingdom sheikhHussein = new Kingdom("Dirre Sheikh Hussein Shrine",
            "The shrine of Dirre Sheikh Hussein, in the remote Bale Mountains, is one of Ethiopia's most important Islamic " +
            "pilgrimage sites — tens of thousands of pilgrims travel on foot, by mule, or by horseback twice a year to honor " +
            "the 12th-century holy man buried there.",
            "images/shewalid.jpg", "12th Century shrine, Bale Mountains");
        sheikhHussein.addQA("Who was Sheikh Hussein?",
            "He was a revered Muslim holy man, believed to have lived in the 12th century, credited with spreading Islam across the Bale region and performing many miracles still remembered in local legend.");
        sheikhHussein.addQA("Where is the shrine located?",
            "It sits in a remote part of the Bale Mountains in southeastern Ethiopia's Oromia region, a long journey for most pilgrims, some of whom walk for weeks to arrive.");
        sheikhHussein.addQA("When do pilgrims visit?",
            "Pilgrims gather twice a year — once to celebrate the saint's birth and once to commemorate his death — with tens of thousands making the journey from across Ethiopia and the wider Horn of Africa each time.");
        sheikhHussein.addQA("What do pilgrims do at the shrine?",
            "Visitors pray at the tomb, sing devotional songs and poems known as Baahroo, and many carry a forked stick called a Dhanqee, believed to carry spiritual protection in honor of the saint.");
        list.add(sheikhHussein);

        return list;
    }

    // ═══════════════════════════════════════════════════════════════
    //  CULTURAL FESTIVALS
    // ═══════════════════════════════════════════════════════════════
    public static List<CulturalItem> getCulturalFestivals() {
        List<CulturalItem> list = new ArrayList<>();

        Tradition timket = new Tradition("Timket",
            "Timket is Ethiopia's most colorful festival, celebrating the baptism of Jesus Christ with grand processions, " +
            "all-night vigils, and the ceremonial carrying of the Tabot — a tradition so significant that UNESCO recognized " +
            "it as Intangible Cultural Heritage in 2019.",
            "images/timket.jpg", "Nationwide", "UNESCO Recognized 2019");
        timket.addQA("What does Timket celebrate?",
            "Timket celebrates the baptism of Jesus Christ in the Jordan River by John the Baptist, marking Ethiopian Orthodox Epiphany — one of the most important dates on the religious calendar.");
        timket.addQA("When is Timket celebrated?",
            "It is celebrated on January 19th and 20th every year (shifting a day later in leap years), beginning with an evening procession called Ketera the night before.");
        timket.addQA("What is the Tabot?",
            "The Tabot is a sacred replica of the Ark of the Covenant, normally kept hidden inside each church's inner sanctuary. During Timket, priests carefully wrap it in ornate cloth and carry it in colorful processions to a body of water for the blessing ceremony.");
        timket.addQA("Where is Timket celebrated?",
            "All across Ethiopia — most famously in Gondar, where pilgrims gather at Fasilides' Bath, and in Addis Ababa and Lalibela, where huge crowds follow the processions of Tabots from each local church.");
        timket.addQA("Is Timket on the UNESCO list?",
            "Yes! UNESCO recognized Timket as Intangible Cultural Heritage of Humanity in 2019, alongside other Ethiopian traditions like Meskel and Fichee-Chambalaalla.");
        list.add(timket);

        Tradition meskel = new Tradition("Meskel Festival",
            "Meskel celebrates the legendary finding of the True Cross by Queen Helena in the 4th century. The festival's " +
            "centerpiece is the lighting of a towering bonfire called the Demera, a spectacular sight that draws huge crowds " +
            "across Ethiopia every September.",
            "images/Meskel.jpg", "Nationwide", "UNESCO Recognized 2013");
        meskel.addQA("What does Meskel celebrate?",
            "Meskel celebrates the discovery of the True Cross — the cross believed to have been used at the crucifixion of Jesus — found, according to tradition, in Jerusalem in the 4th century.");
        meskel.addQA("When is Meskel celebrated?",
            "Every year on September 27th (or the 28th in leap years), marking the end of the rainy season, when bright yellow Meskel daisies bloom across the highlands.");
        meskel.addQA("What is the Demera?",
            "The Demera is a huge, cone-shaped bonfire of branches topped with a cross of Meskel flowers, lit at the center of the celebration the evening before Meskel. Everyone gathers around it to sing, dance, and watch the flames rise into the night sky.");
        meskel.addQA("Who found the True Cross?",
            "Queen Helena, mother of the Roman Emperor Constantine, is said to have found it in the 4th century after a vision told her that the smoke from a bonfire would reveal its hidden location.");
        meskel.addQA("Is Meskel on the UNESCO list?",
            "Yes! UNESCO recognized Meskel as Intangible Cultural Heritage of Humanity in 2013, honoring a tradition that has been celebrated in Ethiopia for well over a thousand years.");
        list.add(meskel);

        Tradition fichee = new Tradition("Fichee-Chambalaalla",
            "Fichee-Chambalaalla is the New Year festival of the Sidama people of southern Ethiopia, celebrated with feasting, " +
            "songs, dance, and the special enset-based dish called Buurisame — a holiday so culturally significant that UNESCO " +
            "added it to the world's Intangible Cultural Heritage list in 2015.",
            "images/fiche chembelala.jpg", "Sidama region", "UNESCO Recognized 2015");
        fichee.addQA("What is Fichee-Chambalaalla?",
            "It is the New Year celebration of the Sidama people of southern Ethiopia, marked according to the traditional Sidama lunar-stellar calendar rather than the Gregorian calendar most of the world uses.");
        fichee.addQA("Which people celebrate Fichee?",
            "The Sidama people of southern Ethiopia celebrate it, and the date is determined each year by traditional astrologers, called Ayyaantos, who track the movement of stars to set the holiday.");
        fichee.addQA("How is it celebrated?",
            "Families feast on traditional food called Buurisame, sing songs, and dance together, while children go door to door receiving food and small gifts, similar in spirit to a harvest homecoming.");
        fichee.addQA("What is Buurisame?",
            "Buurisame is a special festival food made from enset (false banana), a starchy plant that's a staple crop across much of southern Ethiopia, prepared specifically for the New Year celebration.");
        fichee.addQA("Is it on the UNESCO list?",
            "Yes! UNESCO added Fichee-Chambalaalla to the Intangible Cultural Heritage list in 2015, recognizing its role in strengthening social bonds and peaceful coexistence within Sidama communities.");
        list.add(fichee);

        Tradition geda = new Tradition("Geda System",
            "The Geda system is the ancient, democratic governance system of the Oromo people, in which power passes " +
            "peacefully between elected leadership classes every eight years — a tradition so remarkable that UNESCO " +
            "recognized it as a model of indigenous democracy in 2016.",
            "images/geda.jpg", "Oromia region", "UNESCO Recognized 2016");
        geda.addQA("What is the Geda system?",
            "It is the traditional democratic governance system of the Oromo people, organizing society into generational classes that take turns holding political, economic, and ceremonial responsibility.");
        geda.addQA("Which people practice the Geda system?",
            "The Oromo people of Ethiopia practice it — it has historically helped organize Oromo society across a huge area and population, and elements of it are still respected and practiced today.");
        geda.addQA("What does Geda decide?",
            "It governs laws, leadership selection, ceremonies, and peaceful conflict resolution, with elected leaders serving fixed eight-year terms before power transfers to the next generational class.");
        geda.addQA("Is Geda recognized internationally?",
            "Yes! UNESCO added Geda to the Intangible Cultural Heritage list in 2016, highlighting it as an indigenous democratic system that predates many Western forms of constitutional government.");
        geda.addQA("How old is the Geda system?",
            "Most historians trace its practiced form back at least 500–600 years, to around the 15th–16th century, while some Oromo oral traditions describe even older roots.");
        list.add(geda);

        Tradition gifata = new Tradition("Gifata Festival",
            "Gifata is a colorful Oromo festival celebrating the end of the rainy season, when communities come together with " +
            "dancing, singing, and feasting to welcome the harvest season ahead.",
            "images/gifata.jpg", "Oromia region", "Traditional Festival");
        gifata.addQA("What is Gifata?",
            "Gifata is a traditional seasonal festival of the Oromo people, marking an important turning point in the farming calendar.");
        gifata.addQA("When is Gifata celebrated?",
            "At the end of the rainy season, around September, when the heaviest rains have passed and fields begin preparing for the upcoming harvest.");
        gifata.addQA("How do people celebrate?",
            "With colorful dances, singing, feasting, and wearing traditional clothes — entire communities gather to mark the changing season together.");
        gifata.addQA("What does Gifata mark?",
            "It marks the end of the rainy season and the start of harvest time, a moment of relief and celebration after months of heavy rain and hard agricultural labor.");
        list.add(gifata);

        Tradition irreecha = new Tradition("Irreecha Festival",
            "Irreecha is the Oromo thanksgiving festival, where millions of people gather at lakes and rivers — most famously " +
            "Lake Hora in Bishoftu — to thank Waaqa (God) for the blessings of the past year and to welcome the new season " +
            "with grass and flowers as symbols of peace.",
            "images/Irrecha.jpg", "Lake Hora, Bishoftu", "UNESCO Recognized");
        irreecha.addQA("What is Irreecha?",
            "Irreecha is the Oromo thanksgiving festival, a joyful celebration to thank Waaqa (God) for the blessings of the past year and to pray for peace and prosperity in the season ahead.");
        irreecha.addQA("Where is the main celebration?",
            "The biggest celebration is at Lake Hora in Bishoftu (also called Debre Zeit), a town not far from Addis Ababa, where huge crowds gather along the lakeshore at sunrise.");
        irreecha.addQA("When is Irreecha celebrated?",
            "At the end of the rainy season — typically in September or October — as the dark clouds clear and the highlands turn green and full of new growth.");
        irreecha.addQA("How many people attend?",
            "Millions of people attend Irreecha celebrations across Ethiopia every year, making it one of the largest annual gatherings of any kind on the African continent.");
        irreecha.addQA("What do people bring?",
            "People bring fresh grass and yellow flowers as symbols of thanksgiving, peace, and the renewal of life, often dipping them in the lake water as part of the blessing ritual.");
        list.add(irreecha);

        Tradition xeerCiise = new Tradition("Xeer Ciise",
            "Xeer Ciise is the oral customary law of the Somali-Issa communities of Ethiopia, Djibouti, and Somalia — a " +
            "centuries-old, highly structured system covering governance, justice, and social conduct, recognized by UNESCO " +
            "as Intangible Cultural Heritage in 2024.",
            "images/xeer ciise.jpg", "Somali region (Sitti Zone)", "UNESCO Recognized 2024");
        xeerCiise.addQA("What is Xeer Ciise?",
            "It is an oral customary legal system practiced by the Somali-Issa communities across Ethiopia, Djibouti, and Somalia, covering everything from political organization to dispute resolution and codes of social conduct.");
        xeerCiise.addQA("Where did Xeer Ciise come from?",
            "Tradition says it was established over 500 years ago on Sitti Mountain in Ethiopia's Somali region, where 44 elders representing the Somali-Issa clans came together to draft its principles.");
        xeerCiise.addQA("What does Xeer Ciise cover?",
            "It has three main parts: a political constitution that defines leadership and decision-making, a penal code focused on reconciliation and compensation rather than punishment, and a code of social conduct guiding everyday behavior.");
        xeerCiise.addQA("Is Xeer Ciise recognized internationally?",
            "Yes! UNESCO inscribed Xeer Ciise on the Representative List of the Intangible Cultural Heritage of Humanity in December 2024, jointly nominated by Ethiopia, Djibouti, and Somalia.");
        list.add(xeerCiise);

        return list;
    }

    // ═══════════════════════════════════════════════════════════════
    //  CATEGORY QUIZZES
    //  One combined quiz per category, covering every item in that
    //  section. Shown once, at the end of the category's list screen —
    //  not per item — so users don't have to hunt for a quiz tied to a
    //  single topic. Every question/answer here is drawn directly from
    //  the facts already presented in that category's item descriptions
    //  and Q&A pairs above.
    // ═══════════════════════════════════════════════════════════════

    public static List<CulturalItem.QuizQuestion> getInstrumentsQuiz() {
        List<CulturalItem.QuizQuestion> q = new ArrayList<>();
        q.add(qq("How many strings does the Krar have?", "5 or 6 strings",
            "5 or 6 strings", "3 strings", "10 strings", "8 strings"));
        q.add(qq("What type of instrument is the Krar?", "A stringed lyre",
            "A stringed lyre", "A drum", "A flute", "A horn"));
        q.add(qq("How many strings does the Masenqo have?", "1 string",
            "1 string", "4 strings", "6 strings", "2 strings"));
        q.add(qq("Who traditionally plays the Masenqo?", "Azmari musicians",
            "Azmari musicians", "Priests", "Farmers", "Kings"));
        q.add(qq("The Kebero is a type of...", "Drum",
            "Drum", "Flute", "Harp", "Trumpet"));
        q.add(qq("The Kebero is used in...", "Church ceremonies",
            "Church ceremonies", "Dance parties", "Football games", "School events"));
        q.add(qq("What is the Washint made of?", "Bamboo or wood",
            "Bamboo or wood", "Metal", "Animal hide", "Clay"));
        q.add(qq("The Washint is a...", "Wind instrument",
            "Wind instrument", "String instrument", "Drum", "Bell"));
        q.add(qq("How many strings does the Begena have?", "10 strings",
            "10 strings", "5 strings", "3 strings", "12 strings"));
        q.add(qq("The Begena is linked to which Biblical figure?", "King David",
            "King David", "King Solomon", "Moses", "Abraham"));
        q.add(qq("The Meleket looks like a...", "Long straight trumpet",
            "Long straight trumpet", "Round drum", "Short flute", "Curved horn"));
        q.add(qq("The Meleket is played in...", "Church celebrations",
            "Church celebrations", "Dance parties", "School plays", "Markets"));
        q.add(qq("The Tsenatsel is a type of...", "Metal rattle",
            "Metal rattle", "String instrument", "Flute", "Drum"));
        q.add(qq("You play the Tsenatsel by...", "Shaking it",
            "Shaking it", "Blowing it", "Plucking strings", "Hitting with sticks"));
        q.add(qq("The Turumba is a...", "Small hand drum",
            "Small hand drum", "Large drum", "Flute", "String instrument"));
        q.add(qq("The Turumba is used for...", "Festive celebrations",
            "Festive celebrations", "Funerals only", "Church prayers only", "School lessons"));
        Collections.shuffle(q);
        return q;
    }

    public static List<CulturalItem.QuizQuestion> getHistoricalPlacesQuiz() {
        List<CulturalItem.QuizQuestion> q = new ArrayList<>();
        q.add(qq("Where are the Lalibela Churches?", "Amhara region, northern Ethiopia",
            "Amhara region, northern Ethiopia", "Addis Ababa", "Somali region", "Oromia"));
        q.add(qq("The Lalibela churches are carved from...", "Solid volcanic rock",
            "Solid volcanic rock", "Mud bricks", "Wood", "Marble"));
        q.add(qq("The Axum Obelisks are in which region?", "Tigray",
            "Tigray", "Amhara", "Oromia", "Addis Ababa"));
        q.add(qq("The obelisks were built as...", "Royal tomb markers",
            "Royal tomb markers", "Water towers", "Bridges", "Fences"));
        q.add(qq("Axum was the capital of which empire?", "The Aksumite Empire",
            "The Aksumite Empire", "The Roman Empire", "The Egyptian Empire", "The Ottoman Empire"));
        q.add(qq("The people of Axum were among the first Africans to adopt...", "Christianity",
            "Christianity", "Islam", "Buddhism", "Hinduism"));
        q.add(qq("Konso is famous for its...", "Terraced farmlands and walled towns",
            "Terraced farmlands and walled towns", "Tall skyscrapers", "Desert dunes", "Ocean beaches"));
        q.add(qq("What are Waka in Konso?", "Wooden grave markers",
            "Wooden grave markers", "Musical instruments", "Food containers", "Boats"));
        q.add(qq("Gedeo is famous for its...", "Agroforestry system",
            "Agroforestry system", "Desert farming", "Underground caves", "Mountain climbing"));
        q.add(qq("Gedeo farming mixes food crops with...", "Natural forest trees",
            "Natural forest trees", "Factories", "Concrete buildings", "Rivers"));
        q.add(qq("Who built Fasil Ghebbi?", "Emperor Fasilides",
            "Emperor Fasilides", "King Lalibela", "King Ezana", "Emperor Menelik I"));
        q.add(qq("In which city is Fasil Ghebbi located?", "Gondar",
            "Gondar", "Axum", "Harar", "Lalibela"));
        q.add(qq("Harar Jugol is known as Islam's...", "Fourth holiest city",
            "Fourth holiest city", "Second holiest city", "Newest city", "Largest city"));
        q.add(qq("About how many mosques are inside Harar Jugol's walls?", "Around 82",
            "Around 82", "Around 10", "Around 200", "Around 5"));
        q.add(qq("Tiya is best known for its...", "Carved stone stelae",
            "Carved stone stelae", "Rock churches", "Royal palace", "Underground caves"));
        q.add(qq("Many Tiya stelae are carved with...", "Swords and symbols",
            "Swords and symbols", "Animal paintings", "Musical notes", "Maps"));
        q.add(qq("Al-Nejashi Mosque is considered Africa's...", "First mosque",
            "First mosque", "Largest mosque", "Newest mosque", "Tallest mosque"));
        q.add(qq("The mosque is connected to which historic event?", "The first Hijra (migration) of early Muslims",
            "The first Hijra (migration) of early Muslims", "The coronation of King Lalibela", "The founding of Axum", "The Battle of Adwa"));
        q.add(qq("Sof Umer Cave is Ethiopia's...", "Longest cave system",
            "Longest cave system", "Tallest mountain", "Largest lake", "Oldest mosque"));
        q.add(qq("What carved out the Sof Umer cave system?", "An underground river",
            "An underground river", "Wind erosion", "Volcanic lava", "Human tunneling"));
        q.add(qq("Sheikh Hussein's shrine is located in which mountains?", "The Bale Mountains",
            "The Bale Mountains", "The Simien Mountains", "The Atlas Mountains", "The Entoto Mountains"));
        q.add(qq("How often do pilgrims gather at Sheikh Hussein's shrine each year?", "Twice a year",
            "Twice a year", "Once a year", "Every month", "Once every ten years"));
        Collections.shuffle(q);
        return q;
    }

    public static List<CulturalItem.QuizQuestion> getCulturalFestivalsQuiz() {
        List<CulturalItem.QuizQuestion> q = new ArrayList<>();
        q.add(qq("What does Timket celebrate?", "The baptism of Jesus",
            "The baptism of Jesus", "Ethiopian New Year", "The harvest season", "A battle victory"));
        q.add(qq("When is Timket held every year?", "January 19-20",
            "January 19-20", "September 11", "March 25", "December 25"));
        q.add(qq("What is the big bonfire at Meskel called?", "Demera",
            "Demera", "Tabot", "Waka", "Geda"));
        q.add(qq("When is Meskel celebrated?", "September 27",
            "September 27", "January 19", "July 4", "December 25"));
        q.add(qq("Fichee-Chambalaalla is the New Year of...", "The Sidama people",
            "The Sidama people", "The Oromo people", "The Amhara people", "The Tigray people"));
        q.add(qq("What special food is eaten at Fichee?", "Buurisame",
            "Buurisame", "Injera", "Pizza", "Rice"));
        q.add(qq("The Geda system belongs to which people?", "The Oromo people",
            "The Oromo people", "The Amhara people", "The Tigray people", "The Somali people"));
        q.add(qq("What type of system is Geda?", "A democratic governance system",
            "A democratic governance system", "A music system", "A farming method", "A cooking style"));
        q.add(qq("Gifata festival is celebrated by...", "The Oromo people",
            "The Oromo people", "The Tigray people", "The Somali people", "The Sidama people"));
        q.add(qq("Gifata marks the end of...", "The rainy season",
            "The rainy season", "The school year", "The dry season", "Winter"));
        q.add(qq("Irreecha is celebrated by which people?", "The Oromo people",
            "The Oromo people", "The Amhara people", "The Tigray people", "The Somali people"));
        q.add(qq("The main Irreecha festival is held at...", "Lake Hora in Bishoftu",
            "Lake Hora in Bishoftu", "Axum", "Lalibela", "Addis Ababa stadium"));
        q.add(qq("Xeer Ciise is the customary law of which community?", "The Somali-Issa communities",
            "The Somali-Issa communities", "The Sidama people", "The Konso people", "The Gedeo people"));
        q.add(qq("Where was Xeer Ciise traditionally established?", "Sitti Mountain, Ethiopia",
            "Sitti Mountain, Ethiopia", "Lake Hora, Bishoftu", "Axum city", "Harar Jugol"));
        Collections.shuffle(q);
        return q;
    }

    // Small helper to keep the category-quiz question lists above compact and readable.
    private static CulturalItem.QuizQuestion qq(String question, String correct, String... options) {
        return new CulturalItem.QuizQuestion(question, correct, options);
    }
}
