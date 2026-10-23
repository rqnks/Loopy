package com.loopy.app.data

object SampleData {

    private val ana = Seller(
        id = "s1",
        name = "Ana Hadžić",
        initials = "AH",
        rating = 4.9f,
        reviews = 86,
        memberSince = "2021",
        location = "Sarajevo"
    )

    private val lana = Seller(
        id = "s2",
        name = "Lana Kovač",
        initials = "LK",
        rating = 4.8f,
        reviews = 54,
        memberSince = "2022",
        location = "Sarajevo"
    )

    private val amina = Seller(
        id = "s3",
        name = "Amina Begić",
        initials = "AB",
        rating = 4.7f,
        reviews = 39,
        memberSince = "2020",
        location = "Ilidža"
    )

    private val emir = Seller(
        id = "s4",
        name = "Emir Hodžić",
        initials = "EH",
        rating = 4.9f,
        reviews = 61,
        memberSince = "2019",
        location = "Sarajevo"
    )

    private val lejla = Seller(
        id = "s5",
        name = "Lejla Mehić",
        initials = "LM",
        rating = 5.0f,
        reviews = 27,
        memberSince = "2023",
        location = "Vogošća"
    )

    private val tarik = Seller(
        id = "s6",
        name = "Tarik Softić",
        initials = "TS",
        rating = 4.6f,
        reviews = 44,
        memberSince = "2021",
        location = "Sarajevo"
    )

    val categories = listOf(
        Category("sve", "Sve"),
        Category("zenska", "Ženska odjeća"),
        Category("muska", "Muška odjeća"),
        Category("jakne", "Jakne"),
        Category("obuca", "Obuća"),
        Category("torbe", "Torbe"),
        Category("aksesoari", "Aksesoari"),
        Category("sport", "Sport")
    )

    val conditions = listOf("Sve", "Kao novo", "Odlično", "Vrlo dobro", "Dobro")

    val sortOptions = listOf(
        "Najnovije",
        "Cijena: rastuće",
        "Cijena: opadajuće",
        "Najbolje ocijenjene"
    )

    val products = listOf(
        Product(
            id = "p1",
            title = "Zimska parka jakna",
            brand = "Zara",
            price = 120.0,
            size = "M",
            condition = "Odlično",
            category = "Jakne",
            audience = "Ženska",
            description = "Topla zimska parka u maslinastoj boji. Nošena jednu sezonu, bez oštećenja i bez mrlja. Ima skidivu kapuljaču, duboke džepove i vuneni podstav. Savršena za hladne sarajevske dane.",
            seller = ana,
            location = "Sarajevo",
            postedAgo = "Prije 2 h",
            artStyle = 0,
            iconKey = "jacket",
            material = "Poliester i vuna",
            colorName = "Maslinasta"
        ),
        Product(
            id = "p2",
            title = "Smeđi kožni kaput",
            brand = "Vintage",
            price = 85.0,
            size = "M",
            condition = "Vrlo dobro",
            category = "Jakne",
            audience = "Ženska",
            description = "Autentični kožni kaput iz devedesetih. Koža je mekana i redovno njegovana, postava je nedavno zamijenjena. Ima diskretne tragove nošenja koji mu daju poseban karakter.",
            seller = lana,
            location = "Sarajevo",
            postedAgo = "Prije 5 h",
            artStyle = 4,
            iconKey = "coat",
            material = "Prava koža",
            colorName = "Karamel"
        ),
        Product(
            id = "p3",
            title = "Pleteni džemper",
            brand = "H&M",
            price = 35.0,
            size = "L",
            condition = "Kao novo",
            category = "Muška odjeća",
            audience = "Muška",
            description = "Mekani pleteni džemper u krem nijansi. Stoji lijepo uz farmerke i košulju. Kupljen prošle zime i nošen samo nekoliko puta.",
            seller = amina,
            location = "Ilidža",
            postedAgo = "Prije 6 h",
            artStyle = 2,
            iconKey = "sweater",
            material = "Vuna i akril",
            colorName = "Krem"
        ),
        Product(
            id = "p4",
            title = "Trenč kaput",
            brand = "Burberry",
            price = 95.0,
            size = "M",
            condition = "Odlično",
            category = "Jakne",
            audience = "Ženska",
            description = "Klasični trenč kaput sa pojasom. Lagana tkanina otporna na vjetar, idealna za prijelaznu sezonu. Bez oštećenja na postavi ili kopčama.",
            seller = lejla,
            location = "Vogošća",
            postedAgo = "Juče",
            artStyle = 3,
            iconKey = "coat",
            material = "Pamučni gabarden",
            colorName = "Bež"
        ),
        Product(
            id = "p5",
            title = "Lanena košulja",
            brand = "COS",
            price = 25.0,
            size = "L",
            condition = "Kao novo",
            category = "Muška odjeća",
            audience = "Muška",
            description = "Prozračna lanena košulja u svijetloj nijansi. Savršena za ljeto, može se nositi i preko majice. Ostala mi je premala nakon preseljenja.",
            seller = emir,
            location = "Sarajevo",
            postedAgo = "Juče",
            artStyle = 5,
            iconKey = "shirt",
            material = "100% lan",
            colorName = "Svijetlo plava"
        ),
        Product(
            id = "p6",
            title = "Zelena bomber jakna",
            brand = "Weekday",
            price = 45.0,
            size = "L",
            condition = "Dobro",
            category = "Jakne",
            audience = "Muška",
            description = "Bomber jakna u tamnozelenoj boji sa diskretnim sjajem. Ima manja habanja na manžetnama, zbog čega je cijena snižena. Sve kopče rade besprijekorno.",
            seller = tarik,
            location = "Sarajevo",
            postedAgo = "Juče",
            artStyle = 1,
            iconKey = "jacket",
            material = "Najlon",
            colorName = "Tamnozelena"
        ),
        Product(
            id = "p7",
            title = "Mini kožna torba",
            brand = "Mango",
            price = 40.0,
            size = "One size",
            condition = "Odlično",
            category = "Torbe",
            audience = "Ženska",
            description = "Kompaktna kožna torba sa dugim i kratkim remenom. Stane telefon, novčanik i ključevi. Bez ogrebotina na koži i sa originalnom kutijom.",
            seller = lana,
            location = "Sarajevo",
            postedAgo = "Prije 1 dan",
            artStyle = 6,
            iconKey = "bag",
            material = "Ekološka koža",
            colorName = "Karamel"
        ),
        Product(
            id = "p8",
            title = "Bijela pamučna košulja",
            brand = "Arket",
            price = 20.0,
            size = "M",
            condition = "Kao novo",
            category = "Ženska odjeća",
            audience = "Ženska",
            description = "Čista pamučna košulja sa dugmadima, klasičnog kroja. Nekoliko puta nošena i redovno peglana. Bez mrlja i bez izlizanih manžetni.",
            seller = amina,
            location = "Ilidža",
            postedAgo = "Prije 1 dan",
            artStyle = 7,
            iconKey = "shirt",
            material = "100% pamuk",
            colorName = "Bijela"
        ),
        Product(
            id = "p9",
            title = "Vunena kapa",
            brand = "Rukotvorine",
            price = 12.0,
            size = "One size",
            condition = "Kao novo",
            category = "Aksesoari",
            audience = "Unisex",
            description = "Ručno pletena kapa od čiste vune. Mekana, topla i bez iritacije na koži. Pletena u maloj radionici u Bosni.",
            seller = lejla,
            location = "Vogošća",
            postedAgo = "Prije 2 dana",
            artStyle = 2,
            iconKey = "hat",
            material = "100% vuna",
            colorName = "Bordo"
        ),
        Product(
            id = "p10",
            title = "Cargo pantalone",
            brand = "Dickies",
            price = 30.0,
            size = "32",
            condition = "Vrlo dobro",
            category = "Muška odjeća",
            audience = "Muška",
            description = "Široke cargo pantalone sa bočnim džepovima. Robusna tkanina, idealna za svakodnevno nošenje. Mali trag nošenja na lijevom koljenu.",
            seller = emir,
            location = "Sarajevo",
            postedAgo = "Prije 2 dana",
            artStyle = 4,
            iconKey = "pants",
            material = "Pamučni drill",
            colorName = "Maslinasta"
        ),
        Product(
            id = "p11",
            title = "Kožne čizme",
            brand = "Timberland",
            price = 60.0,
            size = "38",
            condition = "Odlično",
            category = "Obuća",
            audience = "Ženska",
            description = "Tipske kožne čizme, udobne i spremne za zimu. Đon je nedavno očišćen i impregniran. Dolaze sa originalnom kutijom.",
            seller = ana,
            location = "Sarajevo",
            postedAgo = "Prije 3 dana",
            artStyle = 4,
            iconKey = "shoes",
            material = "Nubuk koža",
            colorName = "Pješčana"
        ),
        Product(
            id = "p12",
            title = "Retro sportska jakna",
            brand = "Adidas",
            price = 55.0,
            size = "M",
            condition = "Vrlo dobro",
            category = "Sport",
            audience = "Muška",
            description = "Retro sportska jakna sa prepoznatljivim prugama. Lagana i prozračna, savršena za proljeće. Patent zatvarač radi glatko.",
            seller = tarik,
            location = "Sarajevo",
            postedAgo = "Prije 3 dana",
            artStyle = 1,
            iconKey = "sport",
            material = "Poliester",
            colorName = "Tamnoplava"
        ),
        Product(
            id = "p13",
            title = "Svilena haljina",
            brand = "Ganni",
            price = 70.0,
            size = "S",
            condition = "Kao novo",
            category = "Ženska odjeća",
            audience = "Ženska",
            description = "Svilena haljina midi dužine, nošena samo na jednoj proslavi. Lagano pada i ima diskretan cvjetni uzorak. Bez oštećenja.",
            seller = lana,
            location = "Sarajevo",
            postedAgo = "Prije 4 dana",
            artStyle = 6,
            iconKey = "dress",
            material = "Svila",
            colorName = "Breskva"
        ),
        Product(
            id = "p14",
            title = "Pletena torba",
            brand = "Rukotvorine",
            price = 28.0,
            size = "One size",
            condition = "Kao novo",
            category = "Torbe",
            audience = "Ženska",
            description = "Prostrana pletena torba za svakodnevne obaveze. Unutrašnja podstava i mali džep za telefon. Ručno rađena, unikatni primjerak.",
            seller = amina,
            location = "Ilidža",
            postedAgo = "Prije 4 dana",
            artStyle = 5,
            iconKey = "bag",
            material = "Pamuk",
            colorName = "Prirodna"
        ),
        Product(
            id = "p15",
            title = "Sportske patike",
            brand = "New Balance",
            price = 65.0,
            size = "42",
            condition = "Odlično",
            category = "Obuća",
            audience = "Muška",
            description = "Udobne patike za trčanje i svakodnevno nošenje. Đon ima malo tragova na peti, gornji dio je kao nov. Dolaze sa dodatnim pertlama.",
            seller = tarik,
            location = "Sarajevo",
            postedAgo = "Prije 5 dana",
            artStyle = 3,
            iconKey = "shoes",
            material = "Mreža i tekstil",
            colorName = "Siva"
        ),
        Product(
            id = "p16",
            title = "Zlatni sat",
            brand = "Seiko",
            price = 90.0,
            size = "One size",
            condition = "Vrlo dobro",
            category = "Aksesoari",
            audience = "Unisex",
            description = "Elegantni sat sa zlatnim kućištem i kožnim remenom. Mehanički mehanizam je nedavno servisiran. Remen ima tragove nošenja.",
            seller = lejla,
            location = "Vogošća",
            postedAgo = "Prije 5 dana",
            artStyle = 7,
            iconKey = "watch",
            material = "Čelik i koža",
            colorName = "Zlatna"
        )
    )

    val deliveryOptions = listOf(
        DeliveryOption(
            title = "Standardna dostava",
            description = "2–4 radna dana",
            price = 5.0
        ),
        DeliveryOption(
            title = "Brza dostava",
            description = "Sutra do 18 h",
            price = 9.0
        ),
        DeliveryOption(
            title = "Lično preuzimanje",
            description = "Dogovor sa prodavcem",
            price = 0.0
        )
    )

    val paymentOptions = listOf(
        PaymentOption(
            title = "Kartica",
            description = "Visa •••• 4242",
            iconKey = "card"
        ),
        PaymentOption(
            title = "Pouzećem",
            description = "Plaćaš pri dostavi",
            iconKey = "cash"
        ),
        PaymentOption(
            title = "PayPal",
            description = "Sigurno plaćanje online",
            iconKey = "paypal"
        )
    )

    private fun message(
        id: String,
        text: String,
        mine: Boolean,
        time: String,
        isOffer: Boolean = false,
        amount: Double? = null
    ) = ChatMessage(
        id = id,
        text = text,
        isMine = mine,
        time = time,
        isOffer = isOffer,
        offerAmount = amount
    )

    fun initialConversations(): List<Conversation> = listOf(
        Conversation(
            id = "c1",
            participantName = "Ana Hadžić",
            initials = "AH",
            productId = "p1",
            productTitle = "Zimska parka jakna",
            online = true,
            initialUnread = 2,
            initialMessages = listOf(
                message("m1", "Zdravo! Je li jakna još dostupna?", true, "10:12"),
                message("m2", "Zdravo! Jest, dostupna je. Koja ti je veličina?", false, "10:14"),
                message("m3", "Nosim M, ali volim širi kroj.", true, "10:15"),
                message("m4", "M će ti savršeno stajati. Mogu poslati još slika izbliza.", false, "10:16")
            )
        ),
        Conversation(
            id = "c2",
            participantName = "Lana Kovač",
            initials = "LK",
            productId = "p2",
            productTitle = "Smeđi kožni kaput",
            online = false,
            initialUnread = 0,
            initialMessages = listOf(
                message("m5", "Zdravo, kaput je prekrasan. Ima li tragova na postavi?", true, "Juče"),
                message("m6", "Nema, postava je nova. Mogu ti poslati sliku iznutra.", false, "Juče"),
                message("m7", "Nudim 70 KM, ako ti odgovara.", false, "08:40", isOffer = true, amount = 70.0),
                message("m8", "Hvala na ponudi, javim se do večeras.", true, "08:42")
            )
        ),
        Conversation(
            id = "c3",
            participantName = "Amina Begić",
            initials = "AB",
            productId = "p3",
            productTitle = "Pleteni džemper",
            online = true,
            initialUnread = 1,
            initialMessages = listOf(
                message("m9", "Je li džemper mekan? Malo sam osjetljiva na vunu.", true, "09:05"),
                message("m10", "Jest, ima i akrila pa ne bode. Slobodno svrati da probaš.", false, "09:08")
            )
        ),
        Conversation(
            id = "c4",
            participantName = "Emir Hodžić",
            initials = "EH",
            productId = "p5",
            productTitle = "Lanena košulja",
            online = false,
            initialUnread = 0,
            initialMessages = listOf(
                message("m11", "Može li dostava u ponedjeljak?", true, "Srijeda"),
                message("m12", "Može, šaljem odmah ujutro.", false, "Srijeda")
            )
        )
    )

    val initialOffers = listOf(
        Offer(
            id = "o1",
            productId = "p2",
            productTitle = "Smeđi kožni kaput",
            listPrice = 85.0,
            amount = 70.0,
            senderName = "Ana Hadžić",
            receiverName = "Sanjin Lugić",
            message = "Zdravo, da li bi prihvatili 70 KM? Kaput mi se jako sviđa.",
            createdAt = "Prije 2 h",
            direction = OfferDirection.RECEIVED,
            status = OfferStatus.PENDING
        ),
        Offer(
            id = "o2",
            productId = "p1",
            productTitle = "Zimska parka jakna",
            listPrice = 120.0,
            amount = 100.0,
            senderName = "Sanjin Lugić",
            receiverName = "Ana Hadžić",
            message = "Da li je cijena fiksna? Nudim 100 KM uz preuzimanje danas.",
            createdAt = "Juče",
            direction = OfferDirection.SENT,
            status = OfferStatus.PENDING
        ),
        Offer(
            id = "o3",
            productId = "p3",
            productTitle = "Pleteni džemper",
            listPrice = 35.0,
            amount = 28.0,
            senderName = "Sanjin Lugić",
            receiverName = "Amina Begić",
            message = "Može li 28 KM ako preuzmem sutra?",
            createdAt = "Prije 2 dana",
            direction = OfferDirection.SENT,
            status = OfferStatus.ACCEPTED
        ),
        Offer(
            id = "o4",
            productId = "p7",
            productTitle = "Mini kožna torba",
            listPrice = 40.0,
            amount = 32.0,
            senderName = "Lana Kovač",
            receiverName = "Sanjin Lugić",
            message = "Nudim 32 KM, torba mi treba za vikend.",
            createdAt = "Prije 3 dana",
            direction = OfferDirection.RECEIVED,
            status = OfferStatus.DECLINED
        ),
        Offer(
            id = "o5",
            productId = "p4",
            productTitle = "Trenč kaput",
            listPrice = 95.0,
            amount = 80.0,
            senderName = "Sanjin Lugić",
            receiverName = "Lejla Mehić",
            message = "Nudim 80 KM, mogu preuzeti odmah.",
            createdAt = "Prije 4 dana",
            direction = OfferDirection.SENT,
            status = OfferStatus.PENDING
        )
    )

    fun productById(id: String): Product? = products.firstOrNull { it.id == id }

    fun productsForCategory(category: String): List<Product> = when (category) {
        "Sve" -> products
        "Ženska odjeća" -> products.filter { it.audience == "Ženska" }
        "Muška odjeća" -> products.filter { it.audience == "Muška" }
        else -> products.filter { it.category == category }
    }

    fun searchProducts(
        query: String,
        category: String,
        condition: String,
        sort: String
    ): List<Product> {
        var result = productsForCategory(category)
        if (query.isNotBlank()) {
            val normalized = query.trim().lowercase()
            result = result.filter {
                it.title.lowercase().contains(normalized) ||
                    it.brand.lowercase().contains(normalized) ||
                    it.category.lowercase().contains(normalized) ||
                    it.colorName.lowercase().contains(normalized)
            }
        }
        if (condition != "Sve") {
            result = result.filter { it.condition == condition }
        }
        return when (sort) {
            "Cijena: rastuće" -> result.sortedBy { it.price }
            "Cijena: opadajuće" -> result.sortedByDescending { it.price }
            "Najbolje ocijenjene" -> result.sortedByDescending { it.seller.rating }
            else -> result
        }
    }
}
