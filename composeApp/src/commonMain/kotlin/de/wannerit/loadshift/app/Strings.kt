package de.wannerit.loadshift.app

/**
 * German texts of the app, keyed by the English text (the English text is shown as it is). Placeholders as in
 * the old string catalog: %@ for text, %lld for whole numbers, positional %1\$@ … in the translation; a
 * literal % in a text with placeholders is written %%.
 */
internal val GERMAN: Map<String, String> = mapOf(
    "%@ %@ TB" to
        "%@ %@ TB",
    "%@ (%@)" to
        "%@ (%@)",
    "%@ a year" to
        "%@ im Jahr",
    "%@ and %@" to
        "%1\$@ und %2\$@",
    "%@ days" to
        "%@ Tage",
    "%@ down per failure · %@ available" to
        "%@ Ausfall je Störung · %@ verfügbar",
    "%@ eliminated, but it has high business value or is required by law" to
        "%@ eliminiert, hat aber hohen Geschäftswert oder muss gesetzlich bleiben",
    "%@ h" to
        "%@ h",
    "%@ has no start time and must start by %@, or it misses its deadline." to
        "%1\$@ hat keine Startzeit und muss bis %2\$@ starten, sonst verpasst er seine Frist.",
    "%@ hosts on average (at most %lld)" to
        "im Mittel %1\$@ Hosts (höchstens %2\$lld)",
    "%@ is down %@ (at most %@)" to
        "%@ fällt %@ aus (höchstens %@)",
    "%@ needs %lld GB – host %lld has only %lld GB free." to
        "%1\$@ braucht %2\$lld GB, Host %3\$lld hat aber nur %4\$lld GB frei.",
    "%@ of the answers within %lld s" to
        "%1\$@ der Antworten innerhalb von %2\$lld s",
    "%@ of the questions" to
        "%@ der Fragen",
    "%@ of the viewers" to
        "%@ des Publikums",
    "%@ outside Germany" to
        "%@ außerhalb Deutschlands",
    "%@ t CO₂" to
        "%@ t CO₂",
    "%@ t (%@)" to
        "%@ t (%@)",
    "%@ t CO₂ (%@)" to
        "%@ t CO₂ (%@)",
    "%@ TB" to
        "%@ TB",
    "%@ TB a year" to
        "%@ TB im Jahr",
    "%@ TB a year become older than 90 days; the shop has %lld years of them." to
        "%@ TB im Jahr werden älter als 90 Tage; der Shop hat %lld Jahre davon.",
    "%@ times a year; each time open %lld min, closed %lld min; %@ changes; an answer is %lld KB." to
        "%@-mal im Jahr; jedes Mal %lld min offen, %lld min geschlossen; %@ Änderungen; eine Antwort hat %lld KB.",
    "%@ Wh · %@ s" to
        "%1\$@ Wh · %2\$@ s",
    "%@ · %@ t a year · €%@/t" to
        "%@ · %@ t im Jahr · %@ €/t",
    "%@ · grid on average %lld g/kWh" to
        "%1\$@ · Strommix im Mittel %2\$lld g/kWh",
    "%@ · −%lld %%" to
        "%@ · −%lld %%",
    "%@ – %@, then %@ less CO₂." to
        "%@ (%@), danach %@ weniger CO₂.",
    "%@ – %@. The new system needs %@ of today's CO₂; it runs next to the old one from the start. The old system runs until it is switched off." to
        "%@ (%@). Das neue System braucht %@ des heutigen CO₂; es läuft vom Start an neben dem alten. Das alte System läuft, bis es abgeschaltet wird.",
    "%@ → %lld" to
        "%@ → %lld",
    "%@, batching %@" to
        "%1\$@, Batching %2\$@",
    "%@, eco %@ above %lld g/kWh" to
        "%1\$@, Eco %2\$@ über %3\$lld g/kWh",
    "%@, no batching" to
        "%@, kein Batching",
    "%@, setpoint %lld °C" to
        "%1\$@, Sollwert %2\$lld °C",
    "%@, with deadline safety" to
        "%@, mit Fristsicherung",
    "%@, without deadline safety" to
        "%@, ohne Fristsicherung",
    "%@: %@" to
        "%@: %@",
    "%@: %@ GB" to
        "%1\$@: %2\$@ GB",
    "%@: %@ t CO₂ (%@ t hardware), capacity %lld, peak %lld" to
        "%1\$@: %2\$@ t CO₂ (%3\$@ t Hardware), Kapazität %4\$lld, Spitze %5\$lld",
    "%@: %@ → %@" to
        "%1\$@: %2\$@ → %3\$@",
    "%@: %lld projects (at most %lld)" to
        "%@: %lld Projekte (höchstens %lld)",
    "%@: peak %lld" to
        "%1\$@: Spitze %2\$lld",
    "%lld (+%lld booting)" to
        "%lld (+%lld starten)",
    "%lld / %lld ★" to
        "%lld / %lld ★",
    "%lld agents always on, or only as many as the waiting jobs need; an agent started on demand boots for 3 minutes." to
        "%lld Agents immer an oder nur so viele, wie die wartenden Jobs brauchen; ein Agent auf Abruf startet in 3 Minuten.",
    "%lld agents, %lld environment servers" to
        "%1\$lld Agents, %2\$lld Umgebungsserver",
    "%lld applications" to
        "%lld Anwendungen",
    "%lld applications as SaaS" to
        "%lld Anwendungen als SaaS",
    "%lld applications in the cloud" to
        "%lld Anwendungen in der Cloud",
    "%lld applications in the cloud in Frankfurt" to
        "%lld Anwendungen in der Cloud in Frankfurt",
    "%lld applications in the company's own data center" to
        "%lld Anwendungen im eigenen Rechenzentrum",
    "%lld applications · a year" to
        "%lld Anwendungen · ein Jahr",
    "%lld applications · three years" to
        "%lld Anwendungen · drei Jahre",
    "%lld batch jobs that can wait" to
        "%lld Batch-Jobs, die warten können",
    "%lld building blocks · a year" to
        "%lld Bausteine · ein Jahr",
    "%lld building blocks, %lld quality scenarios" to
        "%lld Bausteine, %lld Qualitätsszenarien",
    "%lld building blocks, today one instance of each per customer" to
        "%lld Bausteine, heute je Firma eine eigene Instanz von jedem",
    "%lld cache servers" to
        "%lld Cache-Server",
    "%lld cache servers, %lld kinds cached" to
        "%1\$lld Cache-Server, %2\$lld Arten im Cache",
    "%lld cores" to
        "%lld Kerne",
    "%lld CPU servers for the shop and the batch jobs" to
        "%lld CPU-Server für den Shop und die Batch-Jobs",
    "%lld customers" to
        "%lld Firmen",
    "%lld days" to
        "%lld Tage",
    "%lld days, from 00:00" to
        "%lld Tage, ab 00:00",
    "%lld deadlines missed" to
        "%lld Fristen verpasst",
    "%lld developers commit about %lld times a working day. Every commit starts the pipeline on the build agents; %lld test environments serve testing and acceptance. The team needs the result of build and unit tests within %lld minutes, and the UI tests must have run in the 24 hours before Friday's release at 14:00." to
        "%1\$lld Personen im Team committen etwa %2\$lld-mal pro Arbeitstag. Jeder Commit startet die Pipeline auf den Build-Agents; %3\$lld Testumgebungen dienen Test und Abnahme. Das Team braucht das Ergebnis von Build und Unit-Tests innerhalb von %4\$lld Minuten. Die UI-Tests müssen in den 24 Stunden vor dem Release am Freitag um 14:00 gelaufen sein.",
    "%lld developers, %lld build agents" to
        "Ein Team aus %1\$lld Personen, %2\$lld Build-Agents",
    "%lld free servers, already manufactured" to
        "%lld freie Server, schon hergestellt",
    "%lld GB free" to
        "%lld GB frei",
    "%lld GB memory, %lld W all day" to
        "%1\$lld GB Speicher, %2\$lld W den ganzen Tag",
    "%lld GB RAM · peak %lld load units" to
        "%1\$lld GB RAM · Spitze %2\$lld Lasteinheiten",
    "%lld GPU servers for the language models" to
        "%lld GPU-Server für die Sprachmodelle",
    "%lld GPU servers for the training" to
        "%lld GPU-Server für das Training",
    "%lld GPU servers on, progress %@" to
        "%1\$lld GPU-Server an, Fortschritt %2\$@",
    "%lld hosts for %lld virtual machines" to
        "%lld Hosts für %lld virtuelle Maschinen",
    "%lld hosts in use" to
        "%lld Hosts in Benutzung",
    "%lld jobs with deadlines" to
        "%lld Jobs mit Fristen",
    "%lld kinds of data · a year" to
        "%lld Datenarten · ein Jahr",
    "%lld kinds of data, today nothing is deleted" to
        "%lld Datenarten, heute wird nichts gelöscht",
    "%lld kinds of question" to
        "%lld Arten von Fragen",
    "%lld kinds of update · a year" to
        "%lld Arten von Updates · ein Jahr",
    "%lld kinds of update, open and closed" to
        "%lld Arten von Updates, bei offener und geschlossener App",
    "%lld measures on a consultant's list" to
        "%lld Maßnahmen auf der Liste eines Beratungshauses",
    "%lld measures · three years" to
        "%lld Maßnahmen · drei Jahre",
    "%lld of %lld" to
        "%1\$lld von %2\$lld",
    "%lld of %lld GB" to
        "%1\$lld von %2\$lld GB",
    "%lld of %lld servers on" to
        "%1\$lld von %2\$lld Servern an",
    "%lld of %lld servers on + %lld cache servers" to
        "%1\$lld von %2\$lld Servern an + %3\$lld Cache-Server",
    "%lld of %lld servers on + %lld cache servers · %@ kW IT power" to
        "%1\$lld von %2\$lld Servern an + %3\$lld Cache-Server · %4\$@ kW IT-Leistung",
    "%lld of %lld servers on + %lld GPU servers" to
        "%1\$lld von %2\$lld Servern an + %3\$lld GPU-Server",
    "%lld of %lld servers on + %lld GPU servers · %@ kW IT power" to
        "%1\$lld von %2\$lld Servern an + %3\$lld GPU-Server · %4\$@ kW IT-Leistung",
    "%lld of %lld servers on · %@ kW IT power" to
        "%1\$lld von %2\$lld Servern an · %3\$@ kW IT-Leistung",
    "%lld of %lld story points" to
        "%1\$lld von %2\$lld Story Points",
    "%lld of %lld story points – %lld carry over" to
        "%1\$lld von %2\$lld Story Points, %3\$lld laufen weiter",
    "%lld of 3 stars" to
        "%lld von 3 Sternen",
    "%lld old servers (%@ years), %lld failed; %lld new" to
        "%1\$lld alte Server (%2\$@ Jahre), %3\$lld ausgefallen; %4\$lld neue",
    "%lld quarters" to
        "%lld Quartale",
    "%lld replicas" to
        "%lld Replikas",
    "%lld s" to
        "%lld s",
    "%lld servers" to
        "%lld Server",
    "%lld servers at each site, %lld load units each" to
        "%1\$lld Server je Standort mit je %2\$lld Lasteinheiten",
    "%lld servers for batch jobs" to
        "%lld Server für Batch-Jobs",
    "%lld servers for the shop" to
        "%lld Server für den Shop",
    "%lld servers in %@, %lld in %@" to
        "%1\$lld Server in %2\$@, %3\$lld in %4\$@",
    "%lld servers run" to
        "%lld Server laufen",
    "%lld servers run all the time (%lld load units)." to
        "%1\$lld Server laufen die ganze Zeit (%2\$lld Lasteinheiten).",
    "%lld servers · %lld h · %@ – %@" to
        "%1\$lld Server · %2\$lld h · %3\$@ – %4\$@",
    "%lld servers · %lld h · due %@" to
        "%1\$lld Server · %2\$lld h · fällig %3\$@",
    "%lld servers, %lld load units each" to
        "%1\$lld Server mit je %2\$lld Lasteinheiten",
    "%lld servers, on average %@ busy. It fails about %lld times a year." to
        "%lld Server, im Mittel zu %@ ausgelastet. Der Baustein fällt etwa %lld-mal im Jahr aus.",
    "%lld SP" to
        "%lld SP",
    "%lld subsystems · a year" to
        "%lld Teilsysteme · ein Jahr",
    "%lld test environments with 3 replicas each" to
        "%lld Testumgebungen mit je 3 Replikas",
    "%lld years, quarter by quarter" to
        "%lld Jahre, Quartal für Quartal",
    "(at the start)" to
        "(zu Beginn)",
    "(from %@)" to
        "(ab %@)",
    "+ route optimization" to
        "+ Routenoptimierung",
    "1 core" to
        "1 Kern",
    "1 customer" to
        "1 Firma",
    "1 day" to
        "1 Tag",
    "1 day, from 00:00" to
        "1 Tag, ab 00:00",
    "1 deadline missed" to
        "1 Frist verpasst",
    "1 quarter" to
        "1 Quartal",
    "1 replica" to
        "1 Replika",
    "1 year" to
        "1 Jahr",
    "1 year hot, then warm" to
        "1 Jahr hot, dann warm",
    "1,000 MWh a year from hydro plants that have run for decades; the market-based report counts them as zero" to
        "1.000 MWh im Jahr aus Wasserkraftwerken, die seit Jahrzehnten laufen; der marktbasierte Bericht zählt sie als null",
    "1,500 users" to
        "1.500 Nutzende",
    "10 servers: loads at night, reports by day" to
        "10 Server: nachts Ladeläufe, tagsüber Berichte",
    "10 years" to
        "10 Jahre",
    "100 kWp, about 95 MWh a year used on site; building takes four quarters" to
        "100 kWp, rund 95 MWh im Jahr, die vor Ort verbraucht werden; der Bau dauert vier Quartale",
    "100 per list" to
        "100 pro Liste",
    "100 products" to
        "100 Produkte",
    "12 servers with 400 TB of disks" to
        "12 Server mit 400 TB Plattenspeicher",
    "120 licences" to
        "120 Lizenzen",
    "2 PB, region Frankfurt" to
        "2 PB, Region Frankfurt",
    "2 years" to
        "2 Jahre",
    "2 years warm, then cold" to
        "2 Jahre warm, dann cold",
    "2 years, then only the monthly figures (1 %)" to
        "2 Jahre, danach nur die Monatszahlen (1 %)",
    "20 currencies, fetched from the bank." to
        "20 Währungen, von der Bank geholt.",
    "20,000 images of about 2 MB each." to
        "20.000 Bilder mit je etwa 2 MB.",
    "24 and a \"more\" button" to
        "24 und ein „Mehr“-Button",
    "24 per list" to
        "24 pro Liste",
    "24 small servers" to
        "24 kleine Server",
    "24/7 carbon-free" to
        "24/7 CO₂-frei",
    "24/7 carbon-free, 90 % in every hour" to
        "24/7 CO₂-frei, 90 % in jeder Stunde",
    "24/7 carbon-free, autoscaling at 80 %" to
        "24/7 CO₂-frei, Autoscaling bei 80 %",
    "3 years" to
        "3 Jahre",
    "3,000 employees" to
        "3.000 Beschäftigte",
    "3,000 users" to
        "3.000 Nutzende",
    "3,000 users, about 9,000 hours of meetings a week" to
        "3.000 Nutzende, rund 9.000 Stunden Meetings pro Woche",
    "30 days" to
        "30 Tage",
    "37 companies with 50 to 2,000 employees" to
        "37 Unternehmen mit 50 bis 2.000 Beschäftigten",
    "4 servers, cap 70 %, at once" to
        "4 Server, Cap 70 %, sofort",
    "4K on every device (reference)" to
        "4K auf jedem Gerät (Referenz)",
    "5 years" to
        "5 Jahre",
    "50,000 pages of about 500 KB, expensive to build; new prices on day 2 at 18:00." to
        "50.000 Seiten mit je etwa 500 KB, aufwendig zu bauen; neue Preise an Tag 2 um 18:00.",
    "50,000 people follow their lines; a delay changes every minute or so" to
        "50.000 Menschen folgen ihren Linien; eine Verspätung ändert sich etwa jede Minute",
    "6 servers, cap 60 %, greenest hours" to
        "6 Server, Cap 60 %, grünste Stunden",
    "8 large database servers, busy around the clock" to
        "8 große Datenbankserver, rund um die Uhr ausgelastet",
    "8 older servers, on around the clock, used on weekdays 8:00–18:00" to
        "8 ältere Server, rund um die Uhr an, genutzt werktags 8–18 Uhr",
    "8 servers" to
        "8 Server",
    "8 servers, cap 70 %, at once" to
        "8 Server, Cap 70 %, sofort",
    "8 servers, cap 70 %, greenest hours" to
        "8 Server, Cap 70 %, grünste Stunden",
    "8 servers, no cap, at once (reference)" to
        "8 Server, kein Cap, sofort (Referenz)",
    "8 servers, no cap, greenest hours" to
        "8 Server, kein Cap, grünste Stunden",
    "8 servers, used on weekdays 8:00–18:00" to
        "8 Server, genutzt werktags 8–18 Uhr",
    "8 years" to
        "8 Jahre",
    "99.99 % for everything was more than any scenario asked for. Each building block needs only what the scenarios that call it need – but shared blocks need more than any single one: reporting a claim waits for the claims intake, the login and the policy database, and their availabilities multiply. Three warm standbys in a row come to 3.0 hours a year, 4.4 are allowed; with a cold database they are not. Decoupling changes the calculation: with claims in a queue the intake no longer waits for the database, which can then run as a cold standby, and the queue evens out the peaks. With a circuit breaker the contract overview shows the contracts even when the recommendations fail, so these need no redundancy at all. Availability is bought with running servers; the architecture decides where it is needed." to
        "99,99 % für alles war mehr, als irgendein Szenario verlangte. Jeder Baustein braucht nur, was die Szenarien brauchen, die ihn aufrufen. Gemeinsam genutzte Bausteine brauchen aber mehr als jeder einzelne: Eine Schadenmeldung wartet auf die Schadenannahme, das Login und die Bestandsdatenbank. Deren Verfügbarkeiten multiplizieren sich. Drei Warm Standbys hintereinander kommen auf 3,0 Stunden im Jahr, erlaubt sind 4,4; mit einer kalten Datenbank reicht es nicht. Entkopplung ändert die Rechnung: Mit einer Queue für Schadenmeldungen wartet die Annahme nicht mehr auf die Datenbank. Diese kann dann als Cold Standby laufen, außerdem glättet die Queue die Spitzen. Mit einem Circuit Breaker zeigt die Vertragsübersicht die Verträge auch dann, wenn die Empfehlungen ausfallen. Diese brauchen dann gar keine Redundanz. Verfügbarkeit kostet laufende Server; wo sie nötig ist, ist eine Entscheidung der Architektur.",
    "\"Hello\", \"Thank you\", \"Bye\"." to
        "„Hallo“, „Danke“, „Tschüss“.",
    "A bank and a health insurer, 3,000 employees each" to
        "Eine Bank und eine Krankenkasse mit je 3.000 Beschäftigten",
    "A booking in the plant sends %lld queries to it, one after the other." to
        "Eine Buchung im Werk schickt %lld Abfragen nacheinander dorthin.",
    "a booking in the plant takes %@ s" to
        "eine Buchung im Werk dauert %@ s",
    "A booking in the plant under %@ s" to
        "Buchung im Werk unter %@ s",
    "A cache instance (Redis) keeps the answers; without it every request asks both providers." to
        "Eine Cache-Instanz (Redis) hält die Antworten; ohne sie fragt jede Anfrage beide Anbieter.",
    "A cache is a bet on repetition. It wins where many requests ask for the same thing – images, rates, popular pages – and loses where the answer must be current or is asked only once: a cached account balance is an error, a cached search that nobody repeats only fills memory. The hot set fits into one server; more servers only draw power. After a price change only invalidation keeps the answers right – the hard part of caching is forgetting at the right moment. Warming the cache every night is work for nothing: the pages expire after 15 minutes, long before anyone shops. Two measures trade a little accuracy or storage for computation: HyperLogLog counts the visitors with about 2 % error instead of keeping every ID, and a materialized view stores the dashboard's result instead of recomputing it every 15 minutes." to
        "Ein Cache lohnt sich, wenn viele Anfragen dieselbe Antwort brauchen, etwa bei Bildern, Kursen und beliebten Seiten. Er lohnt sich nicht, wenn die Antwort aktuell sein muss oder nur einmal gebraucht wird: Ein gecachter Kontostand ist ein Fehler, eine gecachte Suche, die niemand wiederholt, füllt nur den Speicher. Der heiße Bestand passt auf einen Server, weitere Server ziehen nur Strom. Nach einer Preisänderung hält nur die Invalidierung die Antworten richtig. Schwierig am Caching ist es, veraltete Einträge rechtzeitig zu entfernen. Den Cache jede Nacht vorzuwärmen ist Arbeit für nichts: Die Seiten laufen nach 15 Minuten ab, lange bevor jemand einkauft. Zwei Maßnahmen tauschen etwas Genauigkeit oder Speicher gegen Rechenarbeit: HyperLogLog zählt die Besuchenden mit etwa 2 % Fehler, statt jede ID aufzuheben. Eine materialisierte Sicht speichert das Ergebnis des Dashboards, statt es alle 15 Minuten neu zu berechnen.",
    "A cache keeps answers for a while, so that the next request is cheap. It works because a few items get most of the requests – the bestsellers, the euro rate. Four things decide: what may be cached at all, how long an entry may live (the TTL – a business question, not a technical one), whether the same thing is asked again, and how much memory is worth its power." to
        "Ein Cache hält Antworten eine Zeit lang vor, damit die nächste Anfrage billig wird. Das funktioniert, weil wenige Dinge die meisten Anfragen bekommen, etwa die Bestseller und der Eurokurs. Vier Dinge legst du fest: was überhaupt in den Cache darf, wie lange ein Eintrag lebt (die TTL, eine fachliche Frage, keine technische), ob dasselbe noch einmal gefragt wird und wie viel Speicher seinen Strom wert ist.",
    "A cache keeps answers so they need not be computed or fetched again. All kinds you tick share the memory of the cache servers; when it is full, the entry used least recently goes first (LRU). A cache server draws power all day. How old an answer may be is a business decision." to
        "Ein Cache hält Antworten vor, damit sie nicht neu berechnet oder geholt werden müssen. Alle Arten, die du ankreuzt, teilen sich den Speicher der Cache-Server; ist er voll, fliegt der am längsten nicht genutzte Eintrag zuerst (LRU). Ein Cache-Server zieht den ganzen Tag Strom. Wie alt eine Antwort sein darf, ist eine fachliche Frage.",
    "A cap does not make the GPUs work less: they stay fully busy, only at a lower clock – and the last watts bring little speed. Below a certain cap, though, the rest of the server runs so much longer that it costs more than it saves." to
        "Ein Cap lässt die GPUs nicht weniger arbeiten: Sie bleiben voll ausgelastet, nur mit niedrigerem Takt. Die letzten Watt bringen wenig Tempo. Unterhalb eines bestimmten Caps läuft aber der Rest des Servers so viel länger, dass es mehr kostet, als es spart.",
    "A circuit breaker: when the recommendations do not answer, the contract overview shows the contracts without them." to
        "Ein Circuit Breaker: Antworten die Empfehlungen nicht, zeigt die Vertragsübersicht die Verträge ohne sie.",
    "A claim is stored in a queue at once and checked against the policy database later; the intake no longer waits for the database. The queue evens out the peaks: 3 servers instead of 6. The message broker runs on 2 servers, active-active." to
        "Eine Schadenmeldung wird sofort in einer Queue gespeichert und später gegen die Bestandsdatenbank geprüft; die Annahme wartet nicht mehr auf die Datenbank. Die Queue glättet die Spitzen: 3 Server statt 6. Der Message Broker läuft auf 2 Servern, Active-Active.",
    "A client asks, and the server holds the request open until there is something new or a time limit is reached; then the client asks again. Fewer requests than polling, but each waits on the server." to
        "Ein Client stellt eine Anfrage. Der Server hält sie offen, bis es etwas Neues gibt oder eine Zeitgrenze erreicht ist; dann fragt der Client neu. Weniger Anfragen als beim Polling, aber jede wartet auf dem Server.",
    "A connection between client and server that stays open, so that both can send at any time (RFC 6455). Good for frequent changes while an app is open; kept open in the background, it needs heartbeat messages that wake the device." to
        "Eine Verbindung zwischen Client und Server, die offen bleibt, sodass beide jederzeit senden können (RFC 6455). Gut für häufige Änderungen, solange eine App offen ist; im Hintergrund offen gehalten, braucht sie Lebenszeichen, die das Gerät wecken.",
    "A connection query is answered within a second, also at the peak." to
        "Eine Verbindungsanfrage wird innerhalb einer Sekunde beantwortet, auch in der Spitze.",
    "A connection stays open in the background too; a heartbeat message every %lld minutes wakes the phone." to
        "Eine Verbindung bleibt auch im Hintergrund offen; alle %lld Minuten weckt ein Lebenszeichen das Smartphone.",
    "A contract keeps its data in Germany." to
        "Laut Vertrag bleiben die Daten in Deutschland.",
    "A customer of a software as a service, with its own users and data. A tenant ID tells the customers apart in shared instances and databases." to
        "Eine Kundenfirma einer Software as a Service, mit eigenen Nutzenden und Daten. Eine Tenant-ID unterscheidet die Firmen in gemeinsamen Instanzen und Datenbanken.",
    "A customer who comes back can log in at once" to
        "Wer zurückkommt, kann sich sofort anmelden",
    "A data center in which many companies rent space, power and cooling; each brings its own servers and runs them itself." to
        "Ein Rechenzentrum, in dem viele Unternehmen Platz, Strom und Kühlung mieten; jedes bringt eigene Server mit und betreibt sie selbst.",
    "A delay is on the phone of everyone who follows the line within 30 seconds." to
        "Eine Verspätung ist innerhalb von 30 Sekunden auf dem Smartphone aller, die der Linie folgen.",
    "A delivery app on %@ phones" to
        "Eine Liefer-App auf %@ Smartphones",
    "A delivery service's app runs on 400,000 phones. It learns about changes the way it did in its first version: it asks the server – every 10 seconds for the delivery status, every 2 seconds on the map and in the chat, every 30 or 60 seconds for the rest, and in the background every 15 minutes. Customers complain that \"The courier is at the door\" comes too late when the app is closed. The team is to fix that – and the app's CO₂ should go down too." to
        "Die App eines Lieferdienstes läuft auf 400.000 Smartphones. Von Änderungen erfährt sie noch wie in ihrer ersten Version: Sie fragt den Server alle 10 Sekunden nach dem Lieferstatus, alle 2 Sekunden auf der Karte und im Chat, alle 30 oder 60 Sekunden nach dem Rest und im Hintergrund alle 15 Minuten. Die Kundschaft beschwert sich, dass „Der Kurier steht vor der Tür“ bei geschlossener App zu spät kommt. Das Team soll das beheben. Dabei soll auch das CO₂ der App sinken.",
    "A faulty file from one company does not stop the import of the others." to
        "Eine fehlerhafte Datei eines Unternehmens hält den Import der anderen nicht an.",
    "A fixed threshold works while the wind blows. When it drops, the jobs wait in vain: without the deadline safety they miss their deadlines, with it they start at the last moment – often in the dirtiest hours. A rule that compares the hours of the forecast adapts to the weather – as long as the plan is made again when the forecast changes. Real schedulers plan again regularly for this reason." to
        "Ein fester Schwellwert funktioniert, solange der Wind weht. Lässt er nach, warten die Jobs vergeblich: Ohne Fristsicherung verpassen sie ihre Fristen, mit ihr starten sie im letzten Moment, oft in den schmutzigsten Stunden. Eine Regel, die die Stunden der Prognose vergleicht, passt sich dem Wetter an, solange neu geplant wird, wenn sich die Prognose ändert. Echte Scheduler planen deshalb regelmäßig neu.",
    "A full backup of the databases at the end of each month (the daily ones are kept for 30 days)" to
        "Ein volles Backup der Datenbanken an jedem Monatsende (die täglichen bleiben 30 Tage)",
    "A host draws about a quarter of its maximum power when idle" to
        "Ein Host braucht im Leerlauf etwa ein Viertel seiner Höchstleistung",
    "A job starts as soon as the grid is at or below %lld g/kWh – the value now, not the forecast." to
        "Ein Job startet, sobald der Strom höchstens %lld g/kWh hat. Es zählt der Wert jetzt, nicht die Prognose.",
    "A job that would otherwise miss its deadline starts when there is just enough time left (only with a fixed hour or a threshold)." to
        "Ein Job, der sonst seine Frist verpassen würde, startet, wenn die Zeit gerade noch reicht (bei fester Uhrzeit und Schwellwert).",
    "A laptop uses about 65 % less electricity; manufacturing one laptop emits about 300 kg CO₂" to
        "Ein Laptop braucht rund 65 % weniger Strom; seine Herstellung verursacht rund 300 kg CO₂e",
    "A logistics company's system: customers track their deliveries, dispatchers plan the trucks' routes. It was split into four microservices – tracking, routes, customers and trucks – that call each other with REST and JSON; the routes service also asks a GPS provider and a traffic service on every request. In the evening, up to 15,000 customers per second check where their parcel is – and the tracking takes a third of a second. Once an hour the dispatchers' route optimization needs 200 cores for ten minutes." to
        "Das System einer Spedition: Die Kundschaft verfolgt ihre Lieferungen, die Disposition plant die Routen der LKWs. Es wurde in vier Microservices geschnitten (Tracking, Routen, Kunden und LKWs), die sich mit REST und JSON aufrufen; der Routen-Service fragt außerdem bei jeder Anfrage einen GPS-Anbieter und einen Verkehrsdienst. Abends wird bis zu 15.000-mal pro Sekunde nachgesehen, wo ein Paket ist. Das Tracking braucht dafür eine Drittelsekunde. Einmal pro Stunde braucht die Routenoptimierung der Disposition 200 Kerne für zehn Minuten.",
    "A logistics system: four microservices, two external providers" to
        "Ein Logistiksystem: vier Microservices, zwei externe Anbieter",
    "A message the server hands to the phone platform's push service (for example APNs or Firebase Cloud Messaging); the service delivers it to the device, even when the app is closed. Usually within seconds, but without a guarantee, and throttled when there are many." to
        "Eine Nachricht, die der Server an den Push-Dienst der Smartphone-Plattform übergibt (etwa APNs oder Firebase Cloud Messaging); der Dienst stellt sie dem Gerät zu, auch wenn die App geschlossen ist. Meist binnen Sekunden, aber ohne Garantie und gedrosselt, wenn es viele sind.",
    "A mobility platform with %lld subsystems" to
        "Eine Mobilitätsplattform mit %lld Teilsystemen",
    "A new analytics platform" to
        "Eine neue Analyseplattform",
    "A new ERP in the cloud" to
        "Ein neues ERP in der Cloud",
    "A new position every 5 seconds while the map is open" to
        "Alle 5 Sekunden eine neue Position, solange die Karte offen ist",
    "A new run starts with the solution in the panel; press play and watch it." to
        "Ein neuer Lauf beginnt mit der Lösung im Panel; drück auf Start und sieh zu.",
    "A pattern for calls between building blocks: after repeated failures the caller stops calling for a while and answers without the other block – for example with less content – instead of failing too." to
        "Ein Muster für Aufrufe zwischen Bausteinen: Nach wiederholten Fehlern ruft der Aufrufer eine Weile nicht mehr auf und antwortet ohne den anderen Baustein (etwa mit weniger Inhalt), statt selbst auszufallen.",
    "A phone gets a smaller image than a large monitor (srcset); now every screen gets the 2,000-pixel image." to
        "Ein Smartphone bekommt ein kleineres Bild als ein großer Monitor (srcset); jetzt bekommt jeder Bildschirm das Bild mit 2.000 Pixeln.",
    "A phone that is woken up switches its radio on for some seconds – about %@ J each time, whether there is news or not." to
        "Ein Smartphone, das geweckt wird, schaltet sein Funkmodul für einige Sekunden ein. Das kostet jedes Mal etwa %@ J, ob es Neues gibt oder nicht.",
    "A pipeline is a data center of its own, and most of it waits: agents without a job, environments nobody uses at night. Start only what is needed, run only the tests a change can break, run the slow tests when the grid is clean – and keep the team's feedback fast and the release tested." to
        "Eine Pipeline ist ein eigenes Rechenzentrum. Das meiste davon wartet: Agents ohne Job, Umgebungen, die nachts niemand nutzt. Starte nur, was gebraucht wird, lass nur die Tests laufen, die eine Änderung brechen kann, lass die langsamen Tests laufen, wenn der Strom sauber ist. Halte dabei die Rückmeldung für das Team schnell und das Release getestet.",
    "A plan you have not found yet" to
        "Ein Plan, den du noch nicht gefunden hast",
    "A product that comes back has its images within a day – it happens within a year, if at all" to
        "Ein Produkt, das zurückkommt, hat seine Bilder innerhalb eines Tages (das passiert, wenn überhaupt, innerhalb eines Jahres)",
    "A region with clean power; the move takes two quarters" to
        "Eine Region mit sauberem Strom; der Umzug dauert zwei Quartale",
    "A requirement for a quality attribute, written as a small story: a source, a stimulus, the part of the system it hits, the response and a measure – for example: after a storm many customers report damage (stimulus), the portal takes every report (response), down at most 4.4 hours a year (measure)." to
        "Eine Anforderung an ein Qualitätsmerkmal als kleine Geschichte: eine Quelle, ein Auslöser, der betroffene Teil des Systems, die Reaktion und ein Maß. Beispiel: Nach einem Sturm melden viele Schäden (Auslöser), das Portal nimmt jede Meldung an (Reaktion), höchstens 4,4 Stunden Ausfall im Jahr (Maß).",
    "A retail chain with 30,000 employees" to
        "Eine Handelskette mit 30.000 Beschäftigten",
    "A rule sets when each job starts – you no longer plan every job by hand. Choose a rule and apply it; you can change it at any time." to
        "Eine Regel legt fest, wann jeder Job startet. Du planst nicht mehr jeden Job von Hand. Wähle eine Regel und übernimm sie; du kannst sie jederzeit ändern.",
    "A rule switches the servers – you no longer do it by hand. One server handles %lld load units; it takes 30 minutes to boot. Above 85 %% utilization, requests get slow." to
        "Eine Regel schaltet die Server. Du machst es nicht mehr von Hand. Ein Server schafft %lld Lasteinheiten und braucht 30 Minuten zum Starten. Über 85 %% Auslastung werden Requests langsam.",
    "A scenario is available only while every building block it waits for is: their availabilities multiply." to
        "Ein Szenario ist nur verfügbar, solange jeder Baustein verfügbar ist, auf den es wartet: Die Verfügbarkeiten multiplizieren sich.",
    "A scheduler starts jobs by rules that follow the carbon intensity – now or in the forecast. It automates Time Shifting; Google shifts flexible work in its data centers this way, with day-ahead forecasts." to
        "Ein Scheduler startet Jobs nach Regeln, die sich nach der CO₂-Intensität richten, jetzt oder in der Prognose. Das automatisiert Time Shifting; Google verschiebt so flexible Arbeit in seinen Rechenzentren, mit Prognosen für den nächsten Tag.",
    "A second set is prepared but off; the data are copied. After a failure it is started." to
        "Ein zweiter Satz Server steht bereit, ist aber aus; die Daten werden kopiert. Nach einer Störung wird er gestartet.",
    "A second, smaller set runs and keeps the data current; it takes over after a failure." to
        "Ein zweiter, kleinerer Satz läuft mit und hält die Daten aktuell; nach einer Störung übernimmt er.",
    "A server for a year: about %@ kWh, with a PUE of %@ and %lld g CO₂ per kWh about %@ t CO₂. A TB of storage: about %lld kg a year." to
        "Ein Server ein Jahr lang: etwa %@ kWh, mit einer PUE von %@ und %lld g CO₂ pro kWh etwa %@ t CO₂. Ein TB Speicher: etwa %lld kg im Jahr.",
    "A setting of the cloud provider" to
        "Eine Einstellung beim Cloud-Anbieter",
    "A setting of the pipeline" to
        "Eine Einstellung der Pipeline",
    "A setting of the supplier" to
        "Eine Einstellung beim Anbieter",
    "A setting you have not found yet" to
        "Eine Einstellung, die du noch nicht gefunden hast",
    "A shop assistant: up to %lld questions a second" to
        "Ein Shop-Assistent: bis zu %lld Fragen pro Sekunde",
    "A simulation game for teaching Green IT, in three tracks:" to
        "Ein Planspiel zu Green IT in drei Strängen:",
    "A single customer's data can be restored to yesterday's state within 4 hours, without touching the others." to
        "Die Daten einer einzelnen Firma lassen sich innerhalb von 4 Stunden auf den Stand von gestern zurücksetzen, ohne die anderen anzufassen.",
    "A single script reads all files in one go. 0.8 servers on average." to
        "Ein einziges Skript liest alle Dateien in einem Durchgang. Im Mittel 0,8 Server.",
    "A smaller server" to
        "Ein kleinerer Server",
    "A software company offers HR software as a service to 40 companies. Each customer got its own installation when it signed up: its own web front end, application services, payroll run, database, document storage, search and reports – 886 servers in all, most of them idle most of the time. Among the customers are a bank and a health insurer with strict contracts and a retail chain with 30,000 employees." to
        "Ein Softwarehaus bietet 40 Firmen eine HR-Software as a Service an. Jede Firma bekam beim Vertragsabschluss eine eigene Installation: eigenes Web-Frontend, eigene Anwendungsdienste, eigener Gehaltslauf, eigene Datenbank, Dokumentenablage, Suche und Berichte. Zusammen sind das 886 Server, die meisten davon die meiste Zeit untätig. Unter der Kundschaft sind eine Bank und eine Krankenkasse mit strengen Verträgen und eine Handelskette mit 30.000 Beschäftigten.",
    "A spell of dark doldrums is the hard case of Carbon Awareness: when every hour is dirty, shifting within the day gains nothing. Two things remained. Using less – the autoscaler saves in every hour, wind or not; it is the lever that never depends on the weather. And waiting for days – only work whose deadline is far enough away can do that: the training and three of the batch jobs, about a quarter of the energy. In the forecast the wind came back a day early; a plan made with it put the waiting jobs into a day that was still dirty – plans that look days ahead must be made again when the forecast changes. Germany has a few such weeks every winter; grids with storage, hydropower and links to their neighbours bridge them, and data centers that can wait help them." to
        "Eine Dunkelflaute ist der schwere Fall von Carbon Awareness: Wenn jede Stunde schmutzig ist, bringt Verschieben innerhalb des Tages nichts. Zwei Dinge blieben. Weniger verbrauchen: Der Autoscaler spart in jeder Stunde, mit Wind oder ohne; diese Einsparung hängt nicht vom Wetter ab. Und Tage warten: Das kann nur Arbeit, deren Frist weit genug weg ist: das Training und drei der Batch-Jobs, rund ein Viertel der Energie. In der Prognose kam der Wind einen Tag zu früh zurück; ein Plan mit ihr legte die wartenden Jobs in einen Tag, der noch schmutzig war. Pläne für mehrere Tage müssen neu gemacht werden, wenn sich die Prognose ändert. Deutschland hat jeden Winter einige solche Wochen; Netze mit Speichern, Wasserkraft und Leitungen zu den Nachbarn überbrücken sie. Rechenzentren, die warten können, helfen dabei.",
    "A standard SaaS for warehouses" to
        "Ein Standard-SaaS für Lager",
    "A supplier covers %@ of every hour with wind, sun and storage, +%@ cents/kWh." to
        "Ein Anbieter deckt %1\$@ jeder Stunde mit Wind, Sonne und Speicher, +%2\$@ ct/kWh.",
    "A team of 40 developers works on the web shop. Every commit starts the full pipeline – build, unit and system tests and the slow UI tests – on 16 build agents that run day and night. Six test environments – integration, acceptance and four for previews – run with three replicas each, at night and at the weekend too. On Friday at 14:00 the week's release goes out." to
        "Ein Team von 40 Personen entwickelt den Webshop. Jeder Commit startet die ganze Pipeline (Build, Unit- und Systemtests und die langsamen UI-Tests) auf 16 Build-Agents, die Tag und Nacht laufen. Sechs Testumgebungen (Integration, Abnahme und vier für Previews) laufen mit je drei Replikas, auch nachts und am Wochenende. Am Freitag um 14:00 geht das Release der Woche raus.",
    "A transport association's mobility platform: timetable information, booking, payment, delay notifications, analytics for the control center, and the nightly import of the transport companies' timetables. The team built it the modern way: Event Sourcing and CQRS in every subsystem, a Lambda architecture for the analytics, every event to every app, each import step as a service of its own. It works – on 51 servers with 143 TB of storage. The IT management asks whether it could be leaner." to
        "Die Mobilitätsplattform eines Verkehrsverbunds: Fahrplanauskunft, Buchung, Zahlung, Verspätungsmeldungen, Auswertungen für die Leitstelle und der nächtliche Import der Fahrpläne der Verkehrsunternehmen. Das Team hat sie modern gebaut: Event Sourcing und CQRS in jedem Teilsystem, eine Lambda-Architektur für die Auswertungen, jedes Event an jede App, jeder Importschritt als eigener Service. Das funktioniert, braucht aber 51 Server mit 143 TB Speicher. Die IT-Leitung fragt, ob es schlanker geht.",
    "A video streaming service with its servers in Poland. It is summer: the sun makes the middays cleaner, but in the evening – when most people watch – coal carries the grid. The viewers watch on phones (40 %), laptops (25 %) and TVs (35 %). Today every device gets 4K." to
        "Ein Video-Streamingdienst mit seinen Servern in Polen. Es ist Sommer: Die Sonne macht die Mittage sauberer, aber am Abend, wenn die meisten schauen, kommt der Strom vor allem aus Kohle. Geschaut wird auf Smartphones (40 %), Laptops (25 %) und Fernsehern (35 %). Heute bekommt jedes Gerät 4K.",
    "A visit to the pages online now" to
        "Ein Besuch der Seiten, die gerade online sind",
    "A visit: about 12 MB" to
        "Ein Besuch: rund 12 MB",
    "A way to store data safely without full copies: the data is cut into pieces and extra pieces are computed from them, so that it survives the loss of some disks – often with 1.5 times the space instead of two or three times." to
        "Eine Art, Daten ohne volle Kopien sicher zu speichern: Die Daten werden in Stücke geteilt und daraus zusätzliche Stücke berechnet, sodass sie den Ausfall einiger Platten überstehen, oft mit anderthalbfachem statt doppeltem oder dreifachem Platz.",
    "A WebSocket for everything, open and closed" to
        "Ein WebSocket für alles, offen und geschlossen",
    "A week in January. A high-pressure area lies over Germany: hardly any wind, hardly any sun – dark doldrums. Coal and gas carry the grid, around 500 g CO₂ per kWh. The forecast expects the wind back on day 5. In the data center: the web shop on 40 CPU servers, six batch jobs, and an AI model that must be trained on 4 GPU servers by the end of the week. The previous shift has left everything as it was: all servers on, every job at once, the training at full power." to
        "Eine Woche im Januar. Ein Hochdruckgebiet liegt über Deutschland: kaum Wind, kaum Sonne, also eine Dunkelflaute. Der Strom kommt vor allem aus Kohle und Gas, mit rund 500 g CO₂ pro kWh. Die Prognose erwartet den Wind an Tag 5 zurück. Im Rechenzentrum: der Webshop auf 40 CPU-Servern, sechs Batch-Jobs und ein KI-Modell, das bis Ende der Woche auf 4 GPU-Servern trainiert werden muss. Die vorige Schicht hat alles gelassen, wie es war: alle Server an, jeder Job sofort, das Training mit voller Leistung.",
    "A week of the web shop in Germany: the shop runs with autoscaling at 50 %, six large batch jobs – backups, reloads, billing – start as soon as they arrive. The board has announced a \"green data center\" and asks for a contract that makes the report green. Three offers are on the table: green certificates, a contract with a wind farm, and 24/7 carbon-free energy." to
        "Eine Woche des Webshops in Deutschland: Der Shop läuft mit Autoscaling bei 50 %, sechs große Batch-Jobs (Backups, Neuladen, Rechnungslauf) starten, sobald sie ankommen. Der Vorstand hat ein „grünes Rechenzentrum“ angekündigt und will einen Vertrag, der den Bericht grün macht. Drei Angebote liegen auf dem Tisch: grüne Zertifikate, ein Vertrag mit einem Windpark und 24/7 CO₂-freier Strom.",
    "A wind farm delivers as much energy over the week as the data center uses without changes – when the wind blows; what is not used in that hour goes to the grid. +%@ ct for each of its kWh." to
        "Ein Windpark liefert über die Woche so viel Strom, wie das Rechenzentrum ohne Änderungen verbraucht, aber nur, wenn der Wind weht; was in der Stunde nicht gebraucht wird, geht ins Netz. +%@ ct für jede seiner kWh.",
    "A write model and a read model, kept in step by messages. 6 servers, 5 TB." to
        "Ein Schreib- und ein Lesemodell, über Nachrichten synchron gehalten. 6 Server, 5 TB.",
    "A year" to
        "Ein Jahr",
    "About %@ t CO₂ a year." to
        "Etwa %@ t CO₂ im Jahr.",
    "About 2 % error, which the marketing team accepts – instead of keeping every visitor ID." to
        "Rund 2 % Fehler, die das Marketing akzeptiert. Dafür muss nicht jede Besucher-ID aufbewahrt werden.",
    "About Load Shift" to
        "Über Load Shift",
    "About one visitor in twenty watches the video." to
        "Bei etwa jedem zwanzigsten Besuch wird das Video angeschaut.",
    "Above" to
        "Über",
    "Above the threshold every device gets at most the eco quality." to
        "Über der Schwelle bekommt jedes Gerät höchstens die Eco-Qualität.",
    "Above: CO₂ per quarter and site, electricity and hardware. Below: capacity of each site and the peak load, which grows." to
        "Oben: CO₂ je Quartal und Standort, Strom und Hardware. Unten: Kapazität je Standort und die wachsende Spitzenlast.",
    "According to the consultant's list" to
        "Laut Liste des Beratungshauses",
    "According to the list" to
        "Laut Liste",
    "According to your inventory, the measures save %@ t a year – %@ of %@ t." to
        "Nach deiner Inventur sparen die Maßnahmen %@ t im Jahr (%@ von %@ t).",
    "Account balance before a transfer" to
        "Kontostand vor einer Überweisung",
    "Accounts without a login" to
        "Konten ohne Anmeldung",
    "Active-active" to
        "Active-Active",
    "Active: %@" to
        "Aktiv: %@",
    "Adapting the demand to the supply of clean electricity – here through the quality of the service – instead of moving it in time or place. Eco modes of apps and streaming services are the common examples; the users should notice little and be able to choose." to
        "Die Nachfrage an das Angebot an sauberem Strom anpassen (hier über die Qualität des Dienstes), statt sie zeitlich oder räumlich zu verschieben. Eco-Modi von Apps und Streamingdiensten sind die bekannten Beispiele; wer den Dienst nutzt, soll wenig merken und wählen können.",
    "Add an index to the order table" to
        "Index auf die Bestelltabelle legen",
    "Add caching" to
        "Caching einführen",
    "after %@" to
        "nach %@",
    "After a storm thousands of customers report damage at the same time; the portal takes every report." to
        "Nach einem Sturm melden Tausende gleichzeitig Schäden; das Portal nimmt jede Meldung an.",
    "After the forecast changed" to
        "Nachdem sich die Prognose geändert hat",
    "agents %@" to
        "Agents %@",
    "Agents and environments always on, all tests with every commit (reference)" to
        "Agents und Umgebungen immer an, alle Tests bei jedem Commit (Referenz)",
    "AI training is the most flexible load there is: it needs a lot of energy, but not at a particular hour, and it can pause at a checkpoint. Three levers: when it runs (the greenest hours of the forecast), how much power each GPU may draw (a power cap saves more energy than it costs in time), and how many servers train together (more are faster, but they spend time waiting for each other)." to
        "KI-Training ist die flexibelste Last überhaupt: Es braucht viel Energie, aber zu keiner bestimmten Stunde. Außerdem kann es an einem Checkpoint pausieren. Drei Dinge stellst du ein: wann es läuft (die grünsten Stunden der Prognose), wie viel Leistung jede GPU ziehen darf (ein Power Cap spart mehr Energie, als er an Zeit kostet) und wie viele Server zusammen trainieren (mehr sind schneller, verbringen aber Zeit mit Warten aufeinander).",
    "All %lld servers run all the time." to
        "Alle %lld Server laufen die ganze Zeit.",
    "All contracts and customers" to
        "Alle Verträge und Kundendaten",
    "all images" to
        "alle Bilder",
    "All in Frankfurt, as soon as possible (reference)" to
        "Alles in Frankfurt, so bald wie möglich (Referenz)",
    "All in Frankfurt, greenest hours" to
        "Alles in Frankfurt, grünste Stunden",
    "All on" to
        "Alle an",
    "all on" to
        "alle an",
    "All on, jobs at once, training at once (reference)" to
        "Alles an, Jobs sofort, Training sofort (Referenz)",
    "All servers on" to
        "Alle Server an",
    "All servers on (reference)" to
        "Alle Server an (Referenz)",
    "All servers on, 27 °C (the best PUE)" to
        "Alle Server an, 27 °C (die beste PUE)",
    "All sprints are done." to
        "Alle Sprints sind vorbei.",
    "All three levers work, and they add up. The greenest hours move the work into wind and sun; the power cap saves energy because the last watts of a GPU bring little speed (MIT Lincoln Laboratory measured 12–15 % less energy for about 3 % more time); and fewer servers waste less time waiting for each other – as long as the training still finishes in time. Each pause costs a checkpoint load: a plan that jumps between hours pays for it." to
        "Alle drei Maßnahmen sparen CO₂. Zusammen sparen sie mehr als jede einzelne. Die grünsten Stunden verschieben die Arbeit in Wind und Sonne; der Power Cap spart Energie, weil die letzten Watt einer GPU wenig Tempo bringen (das MIT Lincoln Laboratory hat 12–15 % weniger Energie bei etwa 3 % mehr Zeit gemessen); und weniger Server verschwenden weniger Zeit mit Warten aufeinander, solange das Training noch rechtzeitig fertig wird. Jede Pause kostet das Laden eines Checkpoints: Ein Plan mit vielen Unterbrechungen kostet deshalb zusätzliche Energie.",
    "All three, planned again" to
        "Alle drei, neu geplant",
    "All three, training without a cap" to
        "Alle drei, Training ohne Cap",
    "All three, without planning again after the forecast update" to
        "Alle drei, ohne neue Planung nach dem Prognose-Update",
    "All year" to
        "Jahresmittel",
    "Along the consultant's curve" to
        "Entlang der Kurve des Beratungshauses",
    "Along the curve, but without the certificates: their money goes to the next measures (also the best plan within the budget)" to
        "Entlang der Kurve, das Geld der Zertifikate für die nächsten Maßnahmen (zugleich der beste Plan im Budget)",
    "Altogether about %@ t CO₂ a year." to
        "Insgesamt etwa %@ t CO₂ im Jahr.",
    "always on" to
        "immer an",
    "An architecture pattern in which data flows through a chain of independent steps (filters) connected by pipes; each step does one thing." to
        "Ein Architekturmuster, bei dem Daten durch eine Kette unabhängiger Schritte (Filter) fließen, verbunden durch Pipes; jeder Schritt erledigt eine Sache.",
    "An architecture pattern is a proven solution to a recurring problem in a given context – for example Layers, CQRS, Event Sourcing, Publish/Subscribe, Pipes and Filters, Lambda and Kappa. It comes with forces and consequences; its benefit depends on whether its problem is there." to
        "Ein Architekturmuster ist eine bewährte Lösung für ein wiederkehrendes Problem in einem bestimmten Kontext, etwa Layers, CQRS, Event Sourcing, Publish/Subscribe, Pipes and Filters, Lambda und Kappa. Es bringt Kräfte und Konsequenzen mit; sein Nutzen hängt davon ab, ob sein Problem da ist.",
    "An architecture pattern solves a recurring problem in a context and comes with consequences: a second model to keep in step, a store of events that only grows, a computation done twice, messages for everyone. The quality scenarios say what the platform must do. For each subsystem, look at the problem it has – and at what each pattern costs." to
        "Ein Architekturmuster löst ein wiederkehrendes Problem in einem Kontext und bringt seine Konsequenzen mit: ein zweites Modell, das synchron bleiben muss, einen Event-Speicher, der nur wächst, eine Berechnung, die doppelt läuft, Nachrichten an alle. Die Qualitätsszenarien sagen, was die Plattform können muss. Sieh dir für jedes Teilsystem an, welches Problem es hat und was jedes Muster kostet.",
    "An archive service in the cloud" to
        "Ein Archivdienst in der Cloud",
    "An idle server still draws about a quarter of its maximum power. Switch off the servers that are not needed – and switch them on again in time: a server takes 30 minutes before it can work. Your goal is an SLA of at least 99 %: at least 99 of 100 requests get a fast answer." to
        "Ein Server im Leerlauf zieht noch etwa ein Viertel seiner Maximalleistung. Schalte die Server ab, die nicht gebraucht werden. Schalte sie rechtzeitig wieder ein: Ein Server braucht 30 Minuten, bis er arbeiten kann. Dein Ziel ist eine SLA von mindestens 99 %: Mindestens 99 von 100 Anfragen bekommen schnell eine Antwort.",
    "An idle server still draws about a quarter of its maximum power. Switch off what is not needed – but a server you switch on takes 30 minutes before it can work." to
        "Ein Server im Leerlauf zieht noch etwa ein Viertel seiner Maximalleistung. Schalte ab, was nicht gebraucht wird, aber denk daran: Ein eingeschalteter Server braucht 30 Minuten, bis er arbeiten kann.",
    "An insurer's customer portal has seven building blocks. After an outage last winter the board decided: 99.99 % for everything – since then every building block runs active-active on two sites, each site big enough for the whole load. The IT management now asks what that costs in CO₂. The architecture team has written down the quality scenarios with the departments: five of them, each with the downtime it may have in a year." to
        "Das Kundenportal einer Versicherung besteht aus sieben Bausteinen. Nach einem Ausfall im letzten Winter hat der Vorstand entschieden: 99,99 % für alles. Seitdem läuft jeder Baustein Active-Active an zwei Standorten, jeder Standort groß genug für die ganze Last. Die IT-Leitung fragt jetzt, was das an CO₂ kostet. Das Architekturteam hat mit den Fachbereichen die Qualitätsszenarien aufgeschrieben: fünf, jedes mit der Ausfallzeit, die es im Jahr haben darf.",
    "An online retailer has been selling for twelve years and has kept every byte of it: orders and invoices, images of old products, customer accounts, logs, monthly backups and every click in the shop. New data stays on the fast SSD storage for a year and then moves to the HDD storage; nothing is ever deleted. The data protection officer has asked about the old customer accounts, and the IT management asks what all this data costs in CO₂." to
        "Ein Onlinehändler verkauft seit zwölf Jahren und hat jedes Byte davon aufgehoben: Bestellungen und Rechnungen, Bilder alter Produkte, Kundenkonten, Logs, monatliche Backups und jeden Klick im Shop. Neue Daten liegen ein Jahr auf dem schnellen SSD-Speicher und wandern dann auf den HDD-Speicher; gelöscht wird nie etwas. Der Datenschutz hat nach den alten Kundenkonten gefragt. Die IT-Leitung will wissen, was all diese Daten an CO₂ kosten.",
    "An online retailer with %lld years of data" to
        "Ein Onlinehändler mit Daten aus %lld Jahren",
    "Analytics" to
        "Auswertungen",
    "Analytics platform" to
        "Analyseplattform",
    "Another try: your last choices are set, and every one can be changed – the data too." to
        "Neuer Versuch: Deine letzten Entscheidungen sind gesetzt. Jede lässt sich ändern, auch die Daten.",
    "Answers in time" to
        "Antworten in der Zeit",
    "answers in time %@ (at least %@)" to
        "Antworten in der Zeit %1\$@ (mindestens %2\$@)",
    "Answers must show within 5 seconds while the chat is open" to
        "Antworten müssen binnen 5 Sekunden erscheinen, solange der Chat offen ist",
    "Answers within %lld s" to
        "Antworten innerhalb von %lld s",
    "Application" to
        "Anwendung",
    "Application services" to
        "Anwendungsdienste",
    "Apply" to
        "Übernehmen",
    "Architecture" to
        "Architektur",
    "Architecture in place" to
        "Architektur umgesetzt",
    "Architecture pattern" to
        "Architekturmuster",
    "Architecture patterns" to
        "Architekturmuster",
    "Architecture Patterns" to
        "Architecture Patterns",
    "Archive old data of the data warehouse" to
        "Altdaten des Data Warehouse archivieren",
    "Archive old data, shorten the loads" to
        "Altdaten archivieren, Ladeläufe verkürzen",
    "Archive old mailboxes" to
        "Alte Postfächer archivieren",
    "Archive old reports" to
        "Alte Berichte archivieren",
    "Archive on tape, two copies: reading takes about %lld hours. About %@ kg CO₂ per TB and year." to
        "Archiv auf Band, zwei Kopien: Lesen dauert etwa %lld Stunden. Etwa %@ kg CO₂ je TB und Jahr.",
    "arrives %@" to
        "kommt %@",
    "As allowed, 1 cache server, invalidation, HyperLogLog and materialized view" to
        "Wie erlaubt, 1 Cache-Server, Invalidierung, HyperLogLog und materialisierte Sicht",
    "As allowed, without search, 1 cache server" to
        "Wie erlaubt, ohne Suche, 1 Cache-Server",
    "As soon as possible" to
        "So früh wie möglich",
    "as soon as possible" to
        "so früh wie möglich",
    "As today, the accounts deleted after 3 years" to
        "Wie heute, die Konten nach 3 Jahren gelöscht",
    "As today, the accounts deleted after 3 years, everything warm" to
        "Dasselbe, alles warm",
    "As today, with push for the delivery status" to
        "Wie heute, mit Push für den Lieferstatus",
    "ASHRAE recommends 18 to 27 °C at the server inlets." to
        "ASHRAE empfiehlt 18 bis 27 °C am Lufteinlass der Server.",
    "Ask a supplier for data on its card, %@ each. Not every supplier answers." to
        "Frag einen Anbieter auf seiner Karte nach Daten, je %@. Nicht jeder Anbieter antwortet.",
    "Ask the supplier for data · %@" to
        "Anbieter nach Daten fragen · %@",
    "at %@" to
        "um %@ Uhr",
    "At a fixed hour" to
        "Zu einer festen Uhrzeit",
    "At a time" to
        "Gleichzeitig",
    "At least %lld servers every day from %@ to %@ (scheduled scaling)." to
        "Mindestens %1\$lld Server, jeden Tag von %2\$@ bis %3\$@ (Scheduled Scaling).",
    "at most %lld hosts running" to
        "höchstens %lld Hosts in Betrieb",
    "At most %lld projects at a time" to
        "Höchstens %lld Projekte gleichzeitig",
    "At most three projects at a time, nothing eliminated that has high business value or must be kept by law, and less CO₂ over three years" to
        "Höchstens drei Projekte gleichzeitig; nichts eliminiert, was hohen Geschäftswert hat oder gesetzlich bleiben muss; weniger CO₂ in drei Jahren",
    "At the end of the month the payroll run takes every worker and every database connection it gets." to
        "Am Monatsende belegt der Gehaltslauf jeden Worker und jede Datenbankverbindung, die er bekommt.",
    "At the top: CO₂ a year, the change compared with today, the data stored and how many requirements are met; below it your goals." to
        "Oben: CO₂ im Jahr, die Änderung gegenüber heute, die gespeicherten Daten und wie viele Anforderungen erfüllt sind; darunter deine Ziele.",
    "At the top: CO₂ a year, the change compared with today, the servers and how many quality scenarios are met; below it your goals." to
        "Oben: CO₂ im Jahr, die Änderung gegenüber heute, die Server und wie viele Qualitätsszenarien erfüllt sind; darunter deine Ziele.",
    "At the top: CO₂ a year, the change compared with today, the servers on and how many quality scenarios are met; below it your goals." to
        "Oben: CO₂ im Jahr, die Änderung gegenüber heute, die laufenden Server und wie viele Qualitätsszenarien erfüllt sind; darunter deine Ziele.",
    "At the top: CO₂ a year, the change compared with today, the share of the phones and how many kinds of update are fresh enough; below it your goals." to
        "Oben: CO₂ im Jahr, die Änderung gegenüber heute, der Anteil der Smartphones und wie viele Arten von Updates aktuell genug sind; darunter deine Ziele.",
    "At the top: CO₂ in the report, CO₂ location-based, including server manufacturing, and the costs over three years; below it your goals." to
        "Oben: CO₂ im Bericht, CO₂ standortbasiert mit der Herstellung der Server und die Kosten über drei Jahre; darunter deine Ziele.",
    "At the top: how many projects you plan, the most at a time and the CO₂ of your plan compared with today; below it your goals." to
        "Oben: wie viele Projekte du planst, wie viele höchstens gleichzeitig laufen und wie viel CO₂ dein Plan gegenüber heute verursacht; darunter deine Ziele.",
    "At the top: what the consultant's list gives for your plan and the budget left; below it your goals." to
        "Oben: die Einsparung deines Plans laut Liste des Beratungshauses und das restliche Budget; darunter deine Ziele.",
    "At the top: your inventory, the saving your data expect and the budget left; below it your goals." to
        "Oben: deine Inventur, die nach deinen Daten erwartete Einsparung und das restliche Budget; darunter deine Ziele.",
    "Audit trail" to
        "Prüfpfad",
    "Autoscale" to
        "Autoscaling",
    "Autoscaling and training" to
        "Autoscaling und Training",
    "Autoscaling at %@" to
        "Autoscaling bei %@",
    "autoscaling at %@" to
        "Autoscaling bei %@",
    "Autoscaling at %@ (as at the start)" to
        "Autoscaling bei %@ (wie zu Beginn)",
    "autoscaling at %@, at least %lld servers %@–%@" to
        "Autoscaling bei %1\$@, mindestens %2\$lld Server %3\$@–%4\$@",
    "Autoscaling at %@, every day at least %lld servers 18:00–22:00" to
        "Autoscaling bei %1\$@, jeden Tag mindestens %2\$lld Server 18:00–22:00",
    "Autoscaling at 50 %, 20 °C (reference)" to
        "Autoscaling bei 50 %, 20 °C (Referenz)",
    "Autoscaling at 50 %, 27 °C" to
        "Autoscaling bei 50 %, 27 °C",
    "Autoscaling at 70 % (from scenario O4)" to
        "Autoscaling mit 70 % (ab Szenario B4)",
    "Autoscaling at 80 %" to
        "Autoscaling bei 80 %",
    "Autoscaling at 80 %, 20 °C" to
        "Autoscaling bei 80 %, 20 °C",
    "Autoscaling at 80 %, 25 °C" to
        "Autoscaling bei 80 %, 25 °C",
    "Autoscaling does what you did by hand in scenario O1: it switches servers on and off for the load. The target utilization decides how much headroom stays free. Little headroom saves energy – but a server takes 30 minutes to boot, and the autoscaler knows only the usual day; it is not ready for a sudden peak. Headroom all the time costs energy all the time; a minimum for fixed hours costs energy only in those hours – but every day." to
        "Autoscaling macht, was du in Szenario B1 von Hand gemacht hast: Es schaltet Server passend zur Last ein und aus. Die Zielauslastung bestimmt, wie viel Reserve frei bleibt. Wenig Reserve spart Energie. Ein Server braucht aber 30 Minuten zum Starten. Das Autoscaling kennt nur den gewöhnlichen Tag; eine plötzliche Spitze trifft es unvorbereitet. Reserve rund um die Uhr kostet rund um die Uhr Energie; ein Minimum für feste Stunden kostet sie nur in diesen Stunden, dafür an jedem Tag.",
    "Autoscaling, region Frankfurt" to
        "Autoscaling, Region Frankfurt",
    "Autumn" to
        "Herbst",
    "Availability Tactics" to
        "Availability Tactics",
    "Average utilization" to
        "Mittlere Auslastung",
    "average utilization %@ (at least %@)" to
        "mittlere Auslastung %@ (mindestens %@)",
    "average utilization at least %@" to
        "mittlere Auslastung mindestens %@",
    "AVIF, converted on every request" to
        "AVIF, bei jedem Request umgewandelt",
    "AVIF, converted once" to
        "AVIF, einmal umgewandelt",
    "Back" to
        "Zurück",
    "Back to the start placement" to
        "Wieder verteilen (wie vorgefunden)",
    "Back to the web shop – this time to its code. Autoscaling keeps the servers in line with the load, so less CPU work per request means fewer servers. Your team has 8 story points per sprint and a backlog of ideas, each with the team's estimate of what it saves. Four sprints; each game day stands for one week of operation after a sprint." to
        "Zurück zum Webshop, diesmal zu seinem Code. Das Autoscaling hält die Server passend zur Last; weniger CPU-Arbeit pro Request heißt also weniger Server. Dein Team hat 8 Story Points pro Sprint und einen Backlog voller Ideen, jede mit der Schätzung des Teams, was sie spart. Vier Sprints; jeder Spieltag zeigt die Woche nach einem Sprint.",
    "Backup storage" to
        "Backup-Speicher",
    "Basics" to
        "Grundlagen",
    "Batch" to
        "Batch",
    "Batch job" to
        "Batch-Job",
    "Batch jobs" to
        "Batch-Jobs",
    "Batch jobs may use at most %lld servers at a time – the others belong to the shop." to
        "Batch-Jobs dürfen höchstens %lld Server gleichzeitig nutzen, die anderen gehören dem Shop.",
    "Batch jobs – light: arrival to deadline, outlined: planned, filled: running or done" to
        "Batch-Jobs (hell: Ankunft bis Frist, umrandet: geplant, gefüllt: läuft oder fertig)",
    "Batch rule" to
        "Batch-Regel",
    "Batch rule at both sites" to
        "Batch-Regel an beiden Standorten",
    "batch work %lld g/kWh (at most %lld)" to
        "Batch-Arbeit %1\$lld g/kWh (höchstens %2\$lld)",
    "batch work at %lld g/kWh or less on average" to
        "Batch-Arbeit im Schnitt bei höchstens %lld g/kWh",
    "Batch work, average g/kWh" to
        "Batch-Arbeit, Ø g/kWh",
    "Batch work: average %lld g/kWh (reference %lld)" to
        "Batch-Arbeit Ø %1\$lld g/kWh (Referenz %2\$lld)",
    "Batch work: no job has run yet" to
        "Batch-Arbeit: noch kein Job gelaufen",
    "Batch worker" to
        "Batch-Worker",
    "batch ≤ %lld g/kWh" to
        "Batch ≤ %lld g/kWh",
    "Before the start you decide which jobs run in Oslo: the grid there is almost free of CO₂, but only %lld servers are available. A job that moves needs its data there first – the transfer takes time, and the network needs energy in the German grid." to
        "Vor dem Start entscheidest du, welche Jobs in Oslo laufen: Der Strom dort ist fast CO₂-frei, aber nur %lld Server stehen bereit. Ein Job, der umzieht, braucht dort zuerst seine Daten. Die Übertragung dauert und braucht im Netz Energie, gerechnet mit dem deutschen Strommix.",
    "Before you can cut, you have to know where. Each hosting path has its own source of data, and each source counts in its own way. Decide where better data is worth its money – then put the measures where the footprint is." to
        "Bevor du kürzen kannst, musst du wissen, wo. Jeder Hosting-Pfad hat seine eigene Datenquelle und jede Quelle ihre eigene Zählweise. Entscheide, wo bessere Daten ihr Geld wert sind. Setz die Maßnahmen dort an, wo der Fußabdruck ist.",
    "below %lld g/kWh" to
        "unter %lld g/kWh",
    "Below 150 g/kWh, with deadline safety" to
        "Unter 150 g/kWh, mit Fristsicherung",
    "Below 150 g/kWh, without deadline safety" to
        "Unter 150 g/kWh, ohne Fristsicherung",
    "Below a threshold" to
        "Unter einem Schwellwert",
    "below the fold" to
        "unterhalb des ersten Bildschirms",
    "Best result" to
        "Bestes Ergebnis",
    "Between the services" to
        "Zwischen den Services",
    "Billing run" to
        "Rechnungslauf",
    "Booking" to
        "Buchung",
    "Booting" to
        "Startet",
    "booting" to
        "startet",
    "Both data centers: an orange mark shows an old server; failed servers are gone." to
        "Beide Rechenzentren: Eine orange Markierung zeigt einen alten Server; ausgefallene Server sind weg.",
    "Both sites side by side: grey servers are off, light blue ones are booting, the amber bar shows a server working on a job." to
        "Beide Standorte nebeneinander: Graue Server sind aus, hellblaue starten, der gelbe Balken zeigt einen Server, der an einem Job arbeitet.",
    "Both sites side by side: the carbon intensity of the grid with the forecast (the other site as a thin line), and below it one row per job of that site – light: the time between arrival and deadline, filled: running or done." to
        "Beide Standorte nebeneinander: die CO₂-Intensität des Stroms mit der Prognose (der andere Standort als dünne Linie), darunter eine Zeile pro Job dieses Standorts (hell: die Zeit zwischen Ankunft und Frist, gefüllt: läuft oder fertig).",
    "Both trainings to Oslo" to
        "Beide Trainings nach Oslo",
    "Both, plus test impact analysis and one replica" to
        "Beides, Test Impact Analysis, eine Replika",
    "bought" to
        "gekauft",
    "Bridge: the customers share the database servers, but each has a database of its own on them – which costs some memory and work per database." to
        "Bridge: Die Firmen teilen sich die Datenbankserver, aber jede hat darauf eine eigene Datenbank. Das kostet je Datenbank etwas Speicher und Arbeit.",
    "Budget" to
        "Budget",
    "Budget for data and measures" to
        "Budget für Daten und Maßnahmen",
    "Budget for data and measures: €%@" to
        "Budget für Daten und Maßnahmen: %@ €",
    "Budget for the measures: €%@" to
        "Budget für die Maßnahmen: %@ €",
    "Budget left" to
        "Budget übrig",
    "Budget year %lld: %lld of %lld new servers left – what is not spent by the end of the year is gone." to
        "Budget Jahr %1\$lld: noch %2\$lld von %3\$lld neuen Servern. Was bis zum Jahresende nicht ausgegeben ist, verfällt.",
    "Budget: %lld new servers a year for both sites" to
        "Budget: %lld neue Server im Jahr für beide Standorte",
    "Build agent at work" to
        "Build-Agent arbeitet",
    "Build agents" to
        "Build-Agents",
    "Build agents always on, region Frankfurt" to
        "Build-Agents immer an, Region Frankfurt",
    "Build agents only on demand" to
        "Build-Agents nur auf Abruf",
    "Build pipeline" to
        "Build-Pipeline",
    "Build software and architectures that do the same work with less – measure first, cache what repeats, choose the pattern that fits the problem." to
        "Baue Software und Architekturen, die dieselbe Arbeit mit weniger erledigen: erst messen, Wiederholtes cachen, das Muster wählen, das zum Problem passt.",
    "Building block" to
        "Baustein",
    "Built for a project that ended two years ago" to
        "Gebaut für ein Projekt, das vor zwei Jahren endete",
    "Built in-house; one person still maintains the code" to
        "Eigenentwicklung; eine einzige Person pflegt den Code noch",
    "Built with Kotlin and Compose Multiplatform" to
        "Gebaut mit Kotlin und Compose Multiplatform",
    "Business value %@ · technical condition %@ · %@ t CO₂ a year" to
        "Geschäftswert %@ · technischer Zustand %@ · %@ t CO₂ im Jahr",
    "Buy when capacity runs short (reference)" to
        "Kaufen, wenn die Kapazität knapp wird (Referenz)",
    "By CPU time (monitoring)" to
        "Nach CPU-Zeit (Monitoring)",
    "by hand" to
        "von Hand",
    "By number of servers (CMDB export)" to
        "Nach Anzahl Server (CMDB-Export)",
    "By the saving in a year per story point" to
        "Nach der Einsparung in einem Jahr pro Story Point",
    "By the team's estimates" to
        "Nach den Schätzungen des Teams",
    "By today's saving per story point" to
        "Nach der heutigen Einsparung pro Story Point",
    "Cache" to
        "Cache",
    "Cache memory, GB – areas: used, by kind; line: memory of the running cache servers; dotted: expected; red: stale answers" to
        "Cache-Speicher, GB (Flächen: belegt, je Art; Linie: Speicher der laufenden Cache-Server; gepunktet: erwartet; rot: veraltete Antworten)",
    "Cache memory: what the running cache servers hold, what is used and what is expected (dotted). Below it the load and capacity of the web servers." to
        "Cache-Speicher: was die laufenden Cache-Server fassen, was belegt ist und was erwartet wird (gepunktet). Darunter Last und Kapazität der Web-Server.",
    "Cache server" to
        "Cache-Server",
    "Cache servers" to
        "Cache-Server",
    "Cache the catalog responses" to
        "Katalog-Antworten cachen",
    "Cache the resized images" to
        "Skalierte Bilder cachen",
    "Cache the session lookups" to
        "Session-Abfragen cachen",
    "Cache, events for the master data" to
        "Cache, Events für die Stammdaten",
    "Cache, gRPC with Protobuf" to
        "Cache, gRPC mit Protobuf",
    "Cache, gRPC, events, serverless functions" to
        "Cache, gRPC, Events, Serverless-Funktionen",
    "Cache, serverless functions, but synchronous calls" to
        "Cache, Serverless-Funktionen, aber synchrone Aufrufe",
    "Cache: %lld of %lld GB, %@ hits" to
        "Cache: %1\$lld von %2\$lld GB, %3\$@ Treffer",
    "Cache: positions 1 min, traffic 5 min" to
        "Cache: Positionen 1 min, Verkehr 5 min",
    "Caching and smaller pages" to
        "Caching und kleinere Seiten",
    "Caching: the cache servers and the memory used right now, for each kind of data whether it is cached, its TTL and what the business allows, four more measures. Below it: the current situation." to
        "Caching: die Cache-Server und der gerade belegte Speicher, für jede Art von Daten, ob sie in den Cache kommt, ihre TTL und was die Fachlichkeit erlaubt, vier weitere Maßnahmen. Darunter die Lage gerade jetzt.",
    "Calculate a tariff" to
        "Tarif berechnen",
    "Calculating …" to
        "Wird gerechnet …",
    "Camera off by default in large meetings" to
        "Kamera in großen Runden standardmäßig aus",
    "Camera off by default in large meetings, 720p" to
        "Kamera in großen Runden standardmäßig aus, 720p",
    "Campaign" to
        "Kampagne",
    "Campaigns bring up to five times the load" to
        "Kampagnen bringen bis zur fünffachen Last",
    "Cancel unused licences" to
        "Ungenutzte Lizenzen kündigen",
    "cap %@" to
        "Cap %@",
    "Capacity" to
        "Kapazität",
    "Capacity %lld, peak this quarter %lld" to
        "Kapazität %1\$lld, Spitze in diesem Quartal %2\$lld",
    "Capacity follows the load automatically: servers are added when the utilization rises above a target and removed when it falls. The target decides the headroom. Scheduled scaling adds capacity for known events in advance." to
        "Die Kapazität folgt der Last automatisch: Server kommen hinzu, wenn die Auslastung über ein Ziel steigt. Sie werden abgeschaltet, wenn die Auslastung fällt. Das Ziel bestimmt die Reserve (Headroom). Scheduled Scaling stellt für bekannte Ereignisse vorab Kapazität bereit.",
    "Capacity of the servers – red: Warsaw, green: Paris; black: peak load of a site, dotted ahead; load units" to
        "Kapazität der Server in Lasteinheiten (rot: Warschau, grün: Paris; schwarz: Spitzenlast eines Standorts, gepunktet voraus)",
    "Capacity rule" to
        "Kapazitätsregel",
    "Capacity: %lld load units" to
        "Kapazität: %lld Lasteinheiten",
    "Capstone" to
        "Abschluss",
    "Carbon intensity of the grid with the forecast, the eco threshold and the hours with eco mode on (green); below it the load and capacity." to
        "CO₂-Intensität des Stroms mit Prognose, der Eco-Schwelle und den Stunden mit Eco-Modus (grün); darunter Last und Kapazität.",
    "Carbon intensity of the grid with the forecast, the load of all VMs and the capacity of the running hosts." to
        "Die CO₂-Intensität des Stroms mit Prognose, die Last aller VMs und die Kapazität der laufenden Hosts.",
    "Carbon intensity of the grid with the forecast, the load so far and the expected load (dotted). The campaign is marked – but it is not in the expected load." to
        "Die CO₂-Intensität des Stroms mit Prognose, die Last bisher und die erwartete Last (gepunktet). Die Kampagne ist markiert, aber nicht in der erwarteten Last enthalten.",
    "Carbon intensity of the grid with the forecast, the load so far and the expected load (dotted); the lines on the right show how many servers a load needs." to
        "Die CO₂-Intensität des Stroms mit Prognose, die Last bisher und die erwartete Last (gepunktet); die Linien rechts zeigen, wie viele Server eine Last braucht.",
    "Carbon intensity of the grid with the forecast; below it all three kinds of work: the shop's load and capacity, the batch jobs and the training's progress." to
        "CO₂-Intensität des Stroms mit der Prognose; darunter alle drei Arten von Arbeit: Last und Kapazität des Shops, die Batch-Jobs und der Fortschritt des Trainings.",
    "Carbon intensity of the grid with the forecast; below it: when the GPUs train and how far the training is; dashed, ahead of now: the plan with the current rules." to
        "CO₂-Intensität des Stroms mit Prognose; darunter die Trainingszeiten der GPUs und der Fortschritt, voraus der Plan mit den aktuellen Regeln.",
    "Carbon intensity of the grid, g CO₂/kWh – dashed: forecast" to
        "CO₂-Intensität des Stroms, g CO₂/kWh (gestrichelt: Prognose)",
    "Carbon intensity of the grid, g CO₂/kWh – dashed: forecast; green: eco mode on" to
        "CO₂-Intensität des Stroms, g CO₂/kWh (gestrichelt: Prognose; grün: Eco-Modus an)",
    "Carbon intensity of the grid; below it the assistant's power by kind of question (colors as in the panel) and the idle rest of the GPU servers." to
        "CO₂-Intensität des Stroms; darunter die Leistung des Assistenten nach Art der Frage (Farben wie im Panel) und der Leerlauf der GPU-Server.",
    "Carbon intensity of the grid; below it the CPU: tracking, route optimization, and what communication, external calls and idle instances add; the line shows the servers ready." to
        "CO₂-Intensität des Stroms; darunter die CPU: Tracking, Routenoptimierung und was Kommunikation, externe Aufrufe und Instanzen im Leerlauf dazulegen; die Linie zeigt die bereitstehenden Server.",
    "Carbon intensity of the grid; below it the power of the three parts: data center, network and the visitors' devices." to
        "CO₂-Intensität des Stroms; darunter die Leistung der drei Teile: Rechenzentrum, Netz und die Geräte der Besuchenden.",
    "Carbon intensity of the grid; below it the servers on – build agents and test environments – and the UI tests at night." to
        "CO₂-Intensität des Stroms; darunter die laufenden Server (Build-Agents und Testumgebungen) und die UI-Tests in der Nacht.",
    "Carbon intensity of the grid; below it, one under the other, the data center's power with the clean energy of the contract in the same hour, the shop's load and the batch jobs." to
        "CO₂-Intensität des Stroms; darunter, übereinander, die Leistung des Rechenzentrums mit dem sauberen Strom aus dem Vertrag in derselben Stunde, die Last des Shops und die Batch-Jobs.",
    "Carry out the plan" to
        "Plan umsetzen",
    "Catalog pages" to
        "Katalogseiten",
    "Change to another CRM" to
        "Zu einem anderen CRM wechseln",
    "Change to another supplier" to
        "Zu einem anderen Anbieter wechseln",
    "Changes go to a write model; a read model with the connections computed in advance answers the queries and is rebuilt when the timetable changes. 9 servers, 2 TB." to
        "Änderungen gehen in ein Schreibmodell; ein Lesemodell mit vorab berechneten Verbindungen beantwortet die Anfragen und wird neu aufgebaut, wenn sich der Fahrplan ändert. 9 Server, 2 TB.",
    "Chatty services" to
        "Gesprächige Services",
    "chiller" to
        "Kältemaschine",
    "chiller %@, outside air" to
        "Kältemaschine %@, Außenluft",
    "Chiller: %@" to
        "Kältemaschine: %@",
    "Choose for each kind of question who answers it. The average quality of the answers must stay at %@ or above, and %@ of the answers must come within %lld seconds." to
        "Wähle für jede Art von Frage, wer sie beantwortet. Die mittlere Qualität der Antworten muss bei %1\$@ oder darüber bleiben. %2\$@ der Antworten müssen innerhalb von %3\$lld Sekunden kommen.",
    "Choosing the architecture style, how the system is split and how its parts communicate, with energy in mind: fewer remote calls, compact formats, asynchronous events where data may be a little late, caches for external calls, scale to zero for rarely used parts." to
        "Architekturstil, Schnitt und Kommunikation mit Blick auf ihre Energie wählen: weniger entfernte Aufrufe, kompakte Formate, asynchrone Events, wo Daten etwas später ankommen dürfen, Caches für externe Aufrufe, Scale to Zero für selten genutzte Teile.",
    "Choosing the smallest model that is good enough for a task – or no model at all – and serving it efficiently, for example with batching or a cache for frequent answers. More and more of the energy of AI goes into answering (inference), not into training." to
        "Das kleinste Modell wählen, das für eine Aufgabe gut genug ist, oder gar keins. Das Modell effizient betreiben, etwa mit Batching oder einem Cache für häufige Antworten. Immer mehr der Energie von KI geht ins Antworten (Inferenz), nicht ins Training.",
    "circuit breaker" to
        "Circuit Breaker",
    "Circuit Breaker" to
        "Circuit Breaker",
    "Claims intake" to
        "Schadenannahme",
    "Claims into a queue" to
        "Schadenmeldungen in eine Queue",
    "Clean up attachments and old records" to
        "Anhänge und Altdaten bereinigen",
    "Clean up old records" to
        "Altdaten bereinigen",
    "Clean up the slowest batch jobs" to
        "Die langsamsten Batch-Jobs aufräumen",
    "Click a bar of the curve or a card to put a measure into the plan. All measures start now; each works once its project is done." to
        "Ein Klick auf einen Balken der Kurve oder eine Karte nimmt die Maßnahme in den Plan. Alle Maßnahmen beginnen jetzt; jede wirkt, sobald ihr Projekt fertig ist.",
    "Click events" to
        "Klick-Events",
    "closed %@" to
        "geschlossen %@",
    "Cloud file sharing" to
        "Cloud-Dateiablage",
    "Cloud Frankfurt" to
        "Cloud Frankfurt",
    "Cloud recalculated, the rest free" to
        "Cloud nachgerechnet, der Rest kostenlos",
    "Cloud Repatriation" to
        "Cloud Repatriation",
    "Cloud Stockholm" to
        "Cloud Stockholm",
    "Cluster of 120 VMs around the clock, region Frankfurt" to
        "Cluster mit 120 VMs rund um die Uhr, Region Frankfurt",
    "cold" to
        "cold",
    "Cold standby" to
        "Cold Standby",
    "Cold storage for old years" to
        "Kalter Speicher für alte Jahrgänge",
    "Cold, TB" to
        "Cold, TB",
    "Collected commits share one run – and wait for it." to
        "Gesammelte Commits teilen sich einen Lauf und warten auf ihn.",
    "Colocation" to
        "Colocation",
    "Colocation Stuttgart" to
        "Colocation Stuttgart",
    "Command Query Responsibility Segregation: separate models for changing data (commands) and for reading it (queries); the read model can be prepared for the queries in advance." to
        "Command Query Responsibility Segregation: getrennte Modelle zum Ändern (Commands) und zum Lesen (Queries); das Lesemodell lässt sich für die Abfragen vorab aufbereiten.",
    "compared with the app as it is today, location-based; the rest of the app (browsing, ordering) is the same in both." to
        "verglichen mit der App, wie sie heute ist, standortbasiert; der Rest der App (Stöbern, Bestellen) ist in beiden gleich.",
    "compared with the reference operator, who buys new servers wherever capacity runs short." to
        "verglichen mit dem Referenzbetreiber, der neue Server kauft, wo die Kapazität knapp wird.",
    "compared with the reference operator, who buys the grid mix, runs the shop with autoscaling at 50 % and starts every job at once." to
        "verglichen mit dem Referenzbetreiber, der den Netzstrom kauft, den Shop mit Autoscaling bei 50 % betreibt und jeden Job sofort startet.",
    "compared with the reference operator, who caches nothing." to
        "verglichen mit dem Referenzbetreiber, der nichts cacht.",
    "compared with the reference operator, who keeps the four microservices with REST, synchronous calls and no cache." to
        "verglichen mit dem Referenzbetreiber, der die vier Microservices mit REST, synchronen Aufrufen und ohne Cache lässt.",
    "compared with the reference operator, who keeps the VMs spread over all ten hosts." to
        "verglichen mit dem Referenzbetreiber, der die VMs auf alle zehn Hosts verteilt lässt.",
    "compared with the reference operator, who leaves agents and environments on and runs all tests with every commit." to
        "verglichen mit dem Referenzbetreiber, der Agents und Umgebungen laufen lässt und bei jedem Commit alle Tests ausführt.",
    "compared with the reference operator, who leaves all servers on, starts every job at once and trains at full power without a break." to
        "verglichen mit dem Referenzbetreiber, der alle Server anlässt, jeden Job sofort startet und ohne Pause mit voller Leistung trainiert.",
    "compared with the reference operator, who leaves every server on." to
        "verglichen mit dem Referenzbetreiber, der alle Server laufen lässt.",
    "compared with the reference operator, who leaves the pages as they are." to
        "verglichen mit dem Referenzbetreiber, der die Seiten lässt, wie sie sind.",
    "compared with the reference operator, who runs every job in Frankfurt as soon as it arrives." to
        "verglichen mit dem Referenzbetreiber, der jeden Job in Frankfurt startet, sobald er ankommt.",
    "compared with the reference operator, who sends every question to the large model, one at a time." to
        "verglichen mit dem Referenzbetreiber, der jede Frage an das große Modell schickt, eine nach der anderen.",
    "compared with the reference operator, who starts every job as soon as it arrives." to
        "verglichen mit dem Referenzbetreiber, der jeden Job sofort bei Ankunft startet.",
    "compared with the reference operator, who streams 4K to every device." to
        "verglichen mit dem Referenzbetreiber, der jedem Gerät 4K liefert.",
    "compared with the reference operator, whose team changes nothing in the code." to
        "verglichen mit dem Referenzbetreiber, dessen Team nichts am Code ändert.",
    "compared with the reference operator: autoscaling at 50 %, setpoint 20 °C." to
        "verglichen mit dem Referenzbetreiber: Autoscaling bei 50 %, Sollwert 20 °C.",
    "compared with the reference operator: eight servers, no cap, at once." to
        "verglichen mit dem Referenzbetreiber: acht Server, kein Cap, sofort.",
    "compared with this year's real footprint, location-based." to
        "verglichen mit dem wahren Fußabdruck dieses Jahres, standortbasiert.",
    "compared with three years in which everything keeps running as it is, location-based." to
        "verglichen mit drei Jahren, in denen alles weiterläuft wie bisher, standortbasiert.",
    "compared with three years in which everything stays in the cloud in Frankfurt, location-based, including server manufacturing." to
        "verglichen mit drei Jahren, in denen alles in der Cloud in Frankfurt bleibt, standortbasiert mit der Herstellung der Server.",
    "compared with three years without any measure, location-based." to
        "verglichen mit drei Jahren ohne jede Maßnahme, standortbasiert.",
    "Compared with today" to
        "Gegenüber heute",
    "compared with today's one instance per customer, location-based." to
        "verglichen mit der heutigen eigenen Instanz je Firma, standortbasiert.",
    "compared with today's platform, location-based." to
        "verglichen mit der heutigen Plattform, standortbasiert.",
    "compared with today's storage, location-based, including the manufacturing of the storage media; the live data is the same in both." to
        "verglichen mit dem heutigen Speicher, standortbasiert mit der Herstellung der Speichermedien; die Live-Daten sind in beiden gleich.",
    "compared with today: everything active-active on two sites, location-based." to
        "verglichen mit heute: alles Active-Active an zwei Standorten, standortbasiert.",
    "Computes the pay of every employee at the end of the month" to
        "Berechnet am Monatsende das Gehalt aller Beschäftigten",
    "Computing: about %@ kWh – in Frankfurt about %@ kg CO₂, in Oslo about %@ kg" to
        "Rechnen: rund %1\$@ kWh; in Frankfurt rund %2\$@ kg CO₂, in Oslo rund %3\$@ kg",
    "Conditional requests" to
        "Bedingte Anfragen",
    "connection" to
        "Verbindung",
    "Connections from A to B – 2,000 queries a second at the peak; the timetable changes a few times a year, disruptions every day" to
        "Verbindungen von A nach B, in der Spitze 2.000 Anfragen pro Sekunde; der Fahrplan ändert sich ein paarmal im Jahr, Störungen gibt es täglich",
    "Consolidate onto 4 servers" to
        "Auf 4 Server konsolidieren",
    "Consolidation" to
        "Konsolidierung",
    "Constant asking" to
        "Ständiges Fragen",
    "Continue upright" to
        "Trotzdem hochkant weiter",
    "Continue with" to
        "Weiter mit",
    "Contract" to
        "Vertrag",
    "Contract overview" to
        "Vertragsübersicht",
    "Contracts and documents of the logged-in customer" to
        "Verträge und Dokumente der angemeldeten Kundschaft",
    "Contracts without recommendations when these fail" to
        "Verträge ohne Empfehlungen, wenn diese ausfallen",
    "Contracts, certificates and payslips as files" to
        "Verträge, Zeugnisse und Gehaltsabrechnungen als Dateien",
    "Control center" to
        "Leitstelle",
    "Cooled by" to
        "Gekühlt mit",
    "Cooling" to
        "Kühlung",
    "Cooling (PUE)" to
        "Kühlung (PUE)",
    "Cooling is the biggest part of the facility's own power. Outside air cools for free when it is at least 6 °C cooler than the setpoint. When it is warmer, the chiller helps; from 1 °C below the setpoint it does all the work. The hotter it is outside, the more power it needs. Servers tolerate warmer air than most data centers give them – up to 27 °C – but above 25 °C their fans speed up. And the PUE, facility power divided by IT power, is not always a good guide." to
        "Die Kühlung ist der größte Teil des Eigenverbrauchs eines Rechenzentrums. Außenluft kühlt kostenlos, wenn sie mindestens 6 °C kühler ist als der Sollwert. Bei wärmerer Außenluft läuft die Kältemaschine mit. Ab 1 °C unter dem Sollwert kühlt nur noch die Kältemaschine. Je heißer es draußen ist, desto mehr Strom braucht sie. Server vertragen Zuluft bis 27 °C, also wärmere Luft als in den meisten Rechenzentren üblich. Über 25 °C drehen ihre Lüfter aber hoch. Und die PUE, die Leistung des Rechenzentrums geteilt durch die IT-Leistung, zeigt nicht immer in die richtige Richtung.",
    "Cooling: the setpoint and what is cooling at the moment. Below it: the capacity rule and the current situation." to
        "Kühlung: der Sollwert und womit gerade gekühlt wird. Darunter die Kapazitätsregel und die Lage gerade jetzt.",
    "Costs" to
        "Kosten",
    "Costs at least %@ lower" to
        "Kosten mindestens %@ niedriger",
    "Costs at least 20 % lower, customer data in Germany and a booking in the plant under one second" to
        "Kosten mindestens 20 % niedriger, Kundendaten in Deutschland und eine Buchung im Werk unter einer Sekunde",
    "Costs in three years" to
        "Kosten in drei Jahren",
    "Costs in three years: €%@" to
        "Kosten in drei Jahren: %@ €",
    "costs only %@ lower" to
        "Kosten nur %@ niedriger",
    "costs only %@ lower (at least %@)" to
        "Kosten nur %1\$@ niedriger (mindestens %2\$@)",
    "Count unique visitors with HyperLogLog" to
        "Eindeutige Besuchende mit HyperLogLog zählen",
    "Counted: data center, network and the visitors' devices" to
        "Gezählt: Rechenzentrum, Netz und die Geräte der Besuchenden",
    "Counted: three years, location-based" to
        "Gezählt: drei Jahre, standortbasiert",
    "Counted: three years, location-based, including server manufacturing" to
        "Gezählt: drei Jahre, standortbasiert mit der Herstellung der Server",
    "Counting an organization's greenhouse gas emissions and allocating them to their causes – here, to the applications. Every number has a source and a method: metered or allocated, location-based or market-based, from activity data or from spend. The quality of the data decides which decisions the numbers can carry." to
        "Die Treibhausgasemissionen einer Organisation erfassen und ihren Verursachern zuordnen, hier den Anwendungen. Jede Zahl hat eine Quelle und eine Methode: gemessen oder verteilt, standortbasiert oder marktbasiert, aus Aktivitätsdaten oder aus Ausgaben. Von der Qualität der Daten hängt ab, für welche Entscheidungen die Zahlen genau genug sind.",
    "counting on the server" to
        "Zählen auf dem Server",
    "Counting visitors" to
        "Besuchende zählen",
    "Courier on the map" to
        "Kurier auf der Karte",
    "CO₂ %@" to
        "CO₂ %@",
    "CO₂ %@ (needed %@)" to
        "CO₂ %@ (nötig %@)",
    "CO₂ %@ or better" to
        "CO₂ %@ oder besser",
    "CO₂ a year" to
        "CO₂ im Jahr",
    "CO₂ a year in each quarter, t – dashed: without measures" to
        "CO₂ im Jahr je Quartal, t (gestrichelt: ohne Maßnahmen)",
    "CO₂ a year, t" to
        "CO₂ im Jahr, t",
    "CO₂ a year, t – by storage tier; the live data (%@ TB) is always hot" to
        "CO₂ im Jahr in t, nach Speicherklasse; die Live-Daten (%@ TB) sind immer hot",
    "CO₂ a year, t – the rest of the app (browsing, ordering) stays as it is" to
        "CO₂ im Jahr, t; der Rest der App (Stöbern, Bestellen) bleibt, wie er ist",
    "CO₂ by storage tier, today and with your plan." to
        "CO₂ nach Speicherklasse, heute und mit deinem Plan.",
    "CO₂ data center (kg)" to
        "CO₂ Rechenzentrum (kg)",
    "CO₂ expected by the forecast: %@" to
        "CO₂ erwartet laut Prognose: %@",
    "CO₂ from %@" to
        "CO₂ ab %@",
    "CO₂ hourly matched (kg)" to
        "CO₂ in der Stunde abgeglichen (kg)",
    "CO₂ in three years" to
        "CO₂ in drei Jahren",
    "CO₂ in the report, market-based (kg)" to
        "CO₂ im Bericht, marktbasiert (kg)",
    "CO₂ location-based (kg)" to
        "CO₂ standortbasiert (kg)",
    "CO₂ network (kg)" to
        "CO₂ Netz (kg)",
    "CO₂ per percent of training: %@ kg (reference %@ kg)" to
        "CO₂ pro Prozent Training: %1\$@ kg (Referenz %2\$@ kg)",
    "CO₂ per percent of training: none trained yet" to
        "CO₂ pro Prozent Training: noch nichts trainiert",
    "CO₂ per quarter, t – dark: electricity, light: hardware; red: Warsaw, green: Paris; black line: reference" to
        "CO₂ je Quartal, t (dunkel: Strom, hell: Hardware; rot: Warschau, grün: Paris; schwarzer Strich: Referenz)",
    "CO₂ so far" to
        "CO₂ bisher",
    "CO₂ so far, counted three ways" to
        "CO₂ bisher, auf drei Arten gezählt",
    "CO₂ visitors' devices (kg)" to
        "CO₂ Geräte der Besuchenden (kg)",
    "CO₂ vs. reference" to
        "CO₂ ggü. Referenz",
    "CO₂ vs. reference: %@" to
        "CO₂ ggü. Referenz: %@",
    "CPU per tracking request" to
        "CPU pro Tracking-Anfrage",
    "CPU time and cloud recalculated" to
        "CPU-Zeit und Cloud nachgerechnet",
    "CPU time per request" to
        "CPU-Zeit pro Request",
    "CPU work of a day" to
        "CPU-Arbeit eines Tages",
    "CPU – blue: tracking, violet: route optimization, amber: communication, external calls, idle instances; line: servers ready" to
        "CPU (blau: Tracking, violett: Routenoptimierung, gelb: Kommunikation, externe Aufrufe, Instanzen im Leerlauf; Linie: bereitstehende Server)",
    "CQRS" to
        "CQRS",
    "current when opened" to
        "aktuell beim Öffnen",
    "Customer analytics" to
        "Kundenanalyse",
    "Customer and truck services as serverless functions" to
        "Kunden- und LKW-Service als Serverless-Funktionen",
    "Customer data archive" to
        "Kundendaten-Archiv",
    "Customer data moved abroad" to
        "Kundendaten ins Ausland verschoben",
    "customer data moved abroad" to
        "Kundendaten ins Ausland verschoben",
    "Customer data stays in Germany" to
        "Kundendaten bleiben in Deutschland",
    "Customer portal" to
        "Kundenportal",
    "Customers" to
        "Kunden",
    "Customers look up their contracts and download documents." to
        "Die Kundschaft sieht ihre Verträge ein und lädt Dokumente herunter.",
    "Customers see their orders of the last 2 years in their account at once" to
        "Die Kundschaft sieht ihre Bestellungen der letzten 2 Jahre sofort im Konto",
    "Daily report" to
        "Tagesbericht",
    "Dark doldrums" to
        "Dunkelflaute",
    "Data" to
        "Daten",
    "Data center" to
        "Rechenzentrum",
    "Data center power" to
        "Leistung Rechenzentrum",
    "Data diet" to
        "Datendiät",
    "Data import" to
        "Datenimport",
    "Data science works with the raw events of the last 2 years; a day to load them is fine" to
        "Data Science arbeitet mit den Roh-Events der letzten 2 Jahre; ein Tag zum Laden ist in Ordnung",
    "Data transfers (kWh)" to
        "Datenübertragungen (kWh)",
    "Data warehouse" to
        "Data Warehouse",
    "Data warehouse reload" to
        "Data Warehouse neu laden",
    "Data you have bought stays yours. It costs from the same budget as the measures." to
        "Gekaufte Daten bleiben gekauft. Sie kosten aus demselben Budget wie die Maßnahmen.",
    "Data younger than 90 days stays hot, as do the live databases." to
        "Daten, die jünger als 90 Tage sind, bleiben hot, ebenso die Live-Datenbanken.",
    "Data: %@ TB – to Oslo %@ h of transfer, %@ kWh in the German grid (about %@ kg CO₂)" to
        "Daten: %1\$@ TB; nach Oslo %2\$@ h Übertragung, %3\$@ kWh im deutschen Strommix (rund %4\$@ kg CO₂)",
    "Data: %@ × the start, growing %@ a month." to
        "Daten: %1\$@ × der Anfang, Wachstum %2\$@ pro Monat.",
    "Database" to
        "Datenbank",
    "Database replica" to
        "Datenbank-Replikat",
    "Database: N+1 queries in the product list" to
        "Datenbank: N+1-Abfragen in der Produktliste",
    "Day %lld" to
        "Tag %lld",
    "Day %lld, %@" to
        "Tag %1\$lld, %2\$@",
    "day %lld, %@" to
        "Tag %lld, %@",
    "day and night" to
        "Tag und Nacht",
    "Day complete" to
        "Tag geschafft",
    "Deadline safety" to
        "Fristsicherung",
    "Deciding for each kind of data where it is stored at which age and when it is deleted – from its creation through frequent and rare use to the archive and deletion." to
        "Für jede Datenart festlegen, wo sie in welchem Alter liegt und wann sie gelöscht wird, von der Entstehung über häufige und seltene Nutzung bis ins Archiv und zur Löschung.",
    "Decoupling" to
        "Entkopplung",
    "Delay" to
        "Verspätung",
    "Delay notifications" to
        "Verspätungsmeldungen",
    "delete at once" to
        "sofort löschen",
    "Delete duplicates and old files" to
        "Duplikate und Altbestände löschen",
    "Deletes the stars of all scenarios on this device. The scenarios are locked again." to
        "Löscht die Sterne aller Szenarien auf diesem Gerät. Die Szenarien sind danach wieder gesperrt.",
    "Delivery status" to
        "Lieferstatus",
    "Dependencies and build results in a shared store (for example S3) instead of on the agent's disk." to
        "Abhängigkeiten und Build-Ergebnisse in einem gemeinsamen Speicher (zum Beispiel S3) statt auf der Platte des Agents.",
    "Design tool" to
        "Design-Werkzeug",
    "Designing and building web pages so that they transfer and compute as little as possible: images in modern formats and the right size, no media that plays by itself, less third-party code. It takes the network and the users' devices into account, not only the servers – and it usually makes pages faster." to
        "Webseiten so gestalten und bauen, dass sie so wenig wie möglich übertragen und rechnen: Bilder in modernen Formaten und passender Größe, keine Medien, die von selbst abspielen, weniger Code von Dritten. Berücksichtigt werden neben den Servern auch das Netz und die Geräte der Nutzenden. Die Seiten werden dadurch meist schneller.",
    "did not plan again" to
        "nicht neu geplant",
    "Do not ask the supplier · +%@" to
        "Anbieter doch nicht fragen · +%@",
    "Documents" to
        "Dokumente",
    "Doing more when the electricity is clean and less when it is dirty – by Time Shifting, Location Shifting and Demand Shaping. Together with energy efficiency and hardware efficiency it is one of the three principles of the Green Software Foundation; during dark doldrums all three are needed." to
        "Bei sauberem Strom mehr tun und bei schmutzigem weniger, durch Time Shifting, Location Shifting und Demand Shaping. Zusammen mit Energieeffizienz und Hardware-Effizienz ist es eines der drei Prinzipien der Green Software Foundation; in einer Dunkelflaute braucht es alle drei.",
    "done %@" to
        "fertig %@",
    "done in sprint %lld" to
        "erledigt in Sprint %lld",
    "Each app subscribes to the lines it follows; a change goes as a push to those who follow that line. 3 servers; phones and network about 2 t." to
        "Jede App abonniert die Linien, denen sie folgt; eine Änderung geht als Push an alle, die dieser Linie folgen. 3 Server; Smartphones und Netz etwa 2 t.",
    "Each block for its own scenario, shared blocks warm" to
        "Jeder Baustein für sein eigenes Szenario, gemeinsame warm",
    "Each game day stands for a month, with one sprint at its start. The team has %lld story points per sprint for performance – the rest goes into features. Items bigger than a sprint carry over; started items are continued first, the others in the order you pick them – what you pick first is done first." to
        "Jeder Spieltag steht für einen Monat mit einem Sprint am Anfang. Das Team hat %lld Story Points pro Sprint für Performance, der Rest geht in Features. Größere Punkte laufen über mehrere Sprints; Begonnenes wird zuerst fortgesetzt, der Rest in der Reihenfolge, in der du ihn vormerkst: Was du zuerst vormerkst, ist zuerst fertig.",
    "Each game day stands for the week after a sprint. Your team has %lld story points per sprint. Pick items from the backlog and start the sprint – their effect counts from this day on. Items that do not fit carry over into the next sprint." to
        "Jeder Spieltag steht für die Woche nach einem Sprint. Dein Team hat %lld Story Points pro Sprint. Wähle Punkte aus dem Backlog und starte den Sprint. Ihre Wirkung zählt ab diesem Tag. Was nicht mehr passt, läuft in den nächsten Sprint weiter.",
    "Each GPU server draws %@ kW while training and works at %@ of full speed." to
        "Jeder GPU-Server zieht beim Training %1\$@ kW und arbeitet mit %2\$@ des vollen Tempos.",
    "Each host: %lld GB RAM, %lld load units." to
        "Jeder Host: %1\$lld GB RAM, %2\$lld Lasteinheiten.",
    "Each job needs servers for some hours and must be finished by its deadline. When it starts, its servers switch on and boot for 30 minutes first; servers without a job are off." to
        "Jeder Job braucht einige Stunden lang Server und muss bis zu seiner Frist fertig sein. Beim Start schalten sich seine Server ein und starten zuerst 30 Minuten lang; Server ohne Job sind aus.",
    "Each month-end state of the last 12 months can be restored within two days" to
        "Jeder Monatsendstand der letzten 12 Monate lässt sich innerhalb von zwei Tagen wiederherstellen",
    "Each morning the actuaries need yesterday's figures." to
        "Das Aktuariat braucht jeden Morgen die Zahlen vom Vortag.",
    "Each pattern where it fits" to
        "Jedes Muster dort, wo es passt",
    "Each pattern where it fits, but Event Sourcing for the bookings too" to
        "Jedes Muster dort, wo es passt, aber Event Sourcing auch für die Buchungen",
    "Each pattern where it fits, but the apps get every event" to
        "Jedes Muster dort, wo es passt, aber die Apps bekommen jedes Event",
    "Each pattern where it fits, but the Lambda architecture kept" to
        "Jedes Muster dort, wo es passt, aber die Lambda-Architektur behalten",
    "Each quadrant's decision, as early as possible, old systems switched off" to
        "Die Entscheidung jedes Quadranten, so früh wie möglich, Altsysteme abgeschaltet",
    "Each step – check, convert, merge, publish – runs as a service of its own and waits for files all day. 6 servers." to
        "Jeder Schritt (prüfen, umwandeln, zusammenführen, veröffentlichen) läuft als eigener Service und wartet den ganzen Tag auf Dateien. 6 Server.",
    "Each tab has its rules; Apply applies the changes of all tabs." to
        "Jeder Tab hat seine Regeln; „Übernehmen“ gilt für die Änderungen aller Tabs.",
    "Earn a star in scenario %@ first." to
        "Hol dir zuerst einen Stern in Szenario %@.",
    "eco above %lld" to
        "Eco über %lld",
    "Eco mode" to
        "Eco-Modus",
    "Eco mode while the grid is dirty" to
        "Eco-Modus bei schmutzigem Strom",
    "Eco quality" to
        "Eco-Qualität",
    "Electricity" to
        "Strom",
    "Electricity contract" to
        "Stromvertrag",
    "electricity cost %@ of the reference (at most %@)" to
        "Stromkosten %@ der Referenz (höchstens %@)",
    "Electricity cost (€)" to
        "Stromkosten (€)",
    "Electricity cost so far (reference)" to
        "Stromkosten bisher (Referenz)",
    "Electricity cost ≤ +%@" to
        "Stromkosten ≤ +%@",
    "Electricity: %@ cents/kWh, the budget may rise by %@" to
        "Strom: %1\$@ ct/kWh, das Budget darf um %2\$@ steigen",
    "Eliminating paid off first: the old test environments, the old reporting system and the old intranet took a quarter or two of the team and then emitted nothing at all. A migration runs the new system next to the old one – during the project the footprint grows, and the saving comes only once the old system is switched off; left running, it saves nothing. The new ERP takes six quarters and a seventh to switch off the old one: within three years it saves 24 t of CO₂ at most, because both systems run side by side for so long. Tuning the old ERP saves twice as much in that time; the migration pays off in the years after. The order counts as much as the decision: with three projects at a time, short projects with a large effect go first. And value is not the only reason to keep something: the mail archive and the time recording are of little value, but the law requires them." to
        "Eliminieren lohnte sich zuerst: Die alten Testumgebungen, das alte Reporting und das alte Intranet kosteten das Team ein oder zwei Quartale und verursachten danach gar nichts mehr. Eine Migration lässt das neue System neben dem alten laufen. Während des Projekts wächst der Fußabdruck. Die Einsparung kommt erst, wenn das alte System abgeschaltet ist; läuft es weiter, spart sie nichts. Das neue ERP braucht sechs Quartale und ein siebtes, um das alte abzuschalten: In drei Jahren spart es höchstens 24 t CO₂, weil beide Systeme so lange nebeneinander laufen. Das alte ERP zu tunen spart in dieser Zeit doppelt so viel. Die Migration lohnt sich erst in den Jahren danach. Die Reihenfolge zählt so viel wie die Entscheidung: Bei drei Projekten gleichzeitig kommen kurze Projekte mit großer Wirkung zuerst. Und der Wert ist nicht der einzige Grund, etwas zu behalten: Das Mail-Archiv und die Zeiterfassung haben wenig Wert, sind aber gesetzlich vorgeschrieben.",
    "Energy (kWh)" to
        "Energie (kWh)",
    "Energy (MWh)" to
        "Energie (MWh)",
    "environments %@" to
        "Umgebungen %@",
    "Environments only on weekdays 7:00–19:00" to
        "Umgebungen nur werktags 7–19",
    "Erasure coding" to
        "Erasure Coding",
    "ERP database" to
        "ERP-Datenbank",
    "ERP on new, more efficient servers" to
        "ERP auf neue, effizientere Server",
    "Evening peak about %lld load units" to
        "Abendspitze etwa %lld Lasteinheiten",
    "Event Sourcing" to
        "Event Sourcing",
    "Event Sourcing + CQRS" to
        "Event Sourcing + CQRS",
    "events" to
        "Events",
    "events and a local copy" to
        "Events und lokale Kopie",
    "Events as before, and read models for the queries in addition. 8 servers, 35 TB." to
        "Events wie zuvor, dazu Lesemodelle für die Abfragen. 8 Server, 35 TB.",
    "Events with a local copy of the master data saved two calls per request, gRPC with Protobuf halves the bytes of JSON [S33], and serverless functions saved idle instances – but only when they were no longer called on every request. Called synchronously, they cost more than they saved. The modular monolith needs no calls between its modules, but it scales as a whole: it had to keep the capacity for the route optimization ready all day, while the optimization as a service of its own grew for ten minutes and shrank again. That is what microservices are for: cutting along different needs for scaling [S34]. A monolith with only the optimization as a service of its own combines both. The cache made the tracking fast enough in the first place; after a minute almost every position comes from it – reused for longer, it saves nothing more and shows customers a truck that has long since moved on." to
        "Events mit einer lokalen Kopie der Stammdaten sparten zwei Aufrufe pro Anfrage, gRPC mit Protobuf halbiert die Bytes von JSON [S33]. Serverless-Funktionen sparten Instanzen im Leerlauf, aber erst, als niemand sie mehr bei jeder Anfrage aufrief; synchron aufgerufen kosteten sie mehr, als sie sparten. Der modulare Monolith braucht keine Aufrufe zwischen seinen Modulen, aber er skaliert als Ganzes: Er musste die Kapazität für die Routenoptimierung den ganzen Tag bereithalten, während die Optimierung als eigener Service für zehn Minuten wuchs und wieder schrumpfte. Dafür sind Microservices da: entlang unterschiedlicher Anforderungen an die Skalierung schneiden [S34]. Ein Monolith, aus dem nur die Optimierung als eigener Service herausgelöst ist, verbindet beides. Der Cache machte das Tracking überhaupt erst schnell genug; schon nach einer Minute kommt fast jede Position aus ihm. Länger wiederverwendet, spart er nichts mehr und zeigt der Kundschaft einen LKW, der längst weitergefahren ist.",
    "every %lld s" to
        "alle %lld s",
    "every 15 min" to
        "alle 15 min",
    "every 2 hours" to
        "alle 2 Stunden",
    "every 30 minutes" to
        "alle 30 Minuten",
    "Every app receives every event and filters it itself. 6 servers; phones and network about 15 t." to
        "Jede App bekommt jedes Event und filtert selbst. 6 Server; Smartphones und Netz etwa 15 t.",
    "Every building block fails now and then – here about six times a year. What a failure means depends on the tactic: a single instance is down for hours until it is repaired, a cold standby for about 45 minutes, a warm standby for ten, active-active for one. More redundancy means more servers that run. A quality scenario is available only while every building block it calls synchronously is available." to
        "Jeder Baustein fällt ab und zu aus, hier etwa sechsmal im Jahr. Was eine Störung bedeutet, hängt von der Taktik ab: Eine einzelne Instanz ist Stunden weg, bis sie repariert ist, ein Cold Standby etwa 45 Minuten, ein Warm Standby zehn, Active-Active eine. Mehr Redundanz heißt mehr laufende Server. Ein Qualitätsszenario ist nur verfügbar, solange jeder Baustein verfügbar ist, den es synchron aufruft.",
    "Every byte costs energy three times: in the data center, in the network and on the visitor's device. This scenario counts all three, and the data center is the smallest part. Make the pages lighter – and keep them fast. Speed is measured as LCP (Largest Contentful Paint): the time until the largest image or text block of the page is visible. Up to 2.5 s counts as good, measured at the 75th percentile – three of four visits must be at least that fast." to
        "Jedes Byte kostet dreimal Energie: im Rechenzentrum, im Netz und auf dem Endgerät. Dieses Szenario zählt alle drei. Das Rechenzentrum ist der kleinste Teil. Mach die Seiten leichter und halte sie schnell. Die Geschwindigkeit wird als LCP (Largest Contentful Paint) gemessen: die Zeit, bis das größte Bild oder der größte Textblock der Seite sichtbar ist. Bis 2,5 s gilt als gut, gemessen am 75. Perzentil: Drei von vier Besuchen müssen mindestens so schnell sein.",
    "Every byte of a visit travels through the network and is processed on the visitor's device – this scenario counts both, not only the data center. The page must stay fast: the largest image or text block must appear within %@ s (LCP)." to
        "Jedes Byte eines Besuchs geht durchs Netz und wird auf dem Endgerät verarbeitet. Dieses Szenario zählt beides, nicht nur das Rechenzentrum. Die Seite muss schnell bleiben: Das größte Bild oder der größte Textblock muss innerhalb von %@ s erscheinen (LCP).",
    "Every change is an event; the state at any moment can be replayed from them. 5 servers, 30 TB." to
        "Jede Änderung ist ein Event; der Stand zu jedem Zeitpunkt lässt sich daraus wieder abspielen. 5 Server, 30 TB.",
    "Every change is stored as an event, and the read model is built from the events. 13 servers, 8 TB of events." to
        "Jede Änderung wird als Event gespeichert. Das Lesemodell wird aus den Events aufgebaut. 13 Server, 8 TB Events.",
    "Every click in the shop, raw" to
        "Jeder Klick im Shop, roh",
    "every commit" to
        "jeder Commit",
    "Every job as soon as it arrives (reference)" to
        "Jeder Job sofort bei Ankunft (Referenz)",
    "Every job at 11:00" to
        "Jeder Job um 11:00",
    "Every job at night, at 01:00" to
        "Jeder Job nachts um 01:00",
    "Every job at night, at 03:00" to
        "Jeder Job nachts um 03:00",
    "Every job done by its deadline and less CO₂ than the reference" to
        "Jeder Job rechtzeitig und weniger CO₂ als die Referenz",
    "Every job done by its deadline, customer data in Germany and less CO₂ than the reference" to
        "Jeder Job bis zu seiner Frist, Kundendaten in Deutschland und weniger CO₂ als die Referenz",
    "Every job is planned into the hours with the lowest forecast before its deadline. The plan is made once, when you apply the rule." to
        "Jeder Job wird in die Stunden mit der niedrigsten Prognose vor seiner Frist geplant. Das geschieht einmal, wenn du die Regel übernimmst.",
    "Every job starts at the next %@ after it arrives." to
        "Jeder Job startet nach seiner Ankunft beim nächsten Mal um %@ Uhr.",
    "Every job starts when it arrives." to
        "Jeder Job startet, sobald er da ist.",
    "Every kind of update as fresh as required" to
        "Jede Art von Update so aktuell wie gefordert",
    "Every logged-in function needs it" to
        "Jede Funktion nach der Anmeldung braucht es",
    "Every night 12 transport companies send their timetable data" to
        "Jede Nacht schicken 12 Verkehrsunternehmen ihre Fahrplandaten",
    "every night, in the greenest hours" to
        "jede Nacht, in den grünsten Stunden",
    "Every order with its invoice" to
        "Jede Bestellung mit ihrer Rechnung",
    "Every quality scenario met" to
        "Jedes Qualitätsszenario erfüllt",
    "Every requirement met" to
        "Jede Anforderung erfüllt",
    "Every reservation, change and cancellation is an event, kept for good; read models are built from them. 9 servers, 60 TB." to
        "Jede Reservierung, Änderung und Stornierung ist ein Event und bleibt für immer; Lesemodelle werden daraus aufgebaut. 9 Server, 60 TB.",
    "Every server runs all the time – like the reference operator." to
        "Alle Server laufen ständig, wie beim Referenzbetreiber.",
    "Every source of data bought" to
        "Alle Datenquellen gekauft",
    "All other data bought, the cloud still market-based" to
        "Alle anderen Daten gekauft, die Cloud weiter marktbasiert",
    "Every technical term of the game, with what it means and where you meet it. The terms stay in English, as they are used in the field." to
        "Alle Fachbegriffe des Spiels: was sie bedeuten und wo sie vorkommen. Die Begriffe bleiben englisch, wie sie im Fach verwendet werden.",
    "Everything active-active, as the board asked" to
        "Alles Active-Active, wie vom Vorstand gewünscht",
    "Everything allowed, search too, 4 cache servers (the team's plan)" to
        "Alles wie erlaubt, auch die Suche, 4 Cache-Server (Plan des Teams)",
    "Everything shared" to
        "Alles gemeinsam",
    "Everything stays in the cloud in Frankfurt" to
        "Alles bleibt in der Cloud in Frankfurt",
    "Everything the applications write; 5 % of it is relevant for security" to
        "Alles, was die Anwendungen schreiben; 5 % davon sind sicherheitsrelevant",
    "Everything to the colocation" to
        "Alles in die Colocation",
    "Everything warm standby" to
        "Alles Warm Standby",
    "Everything you have learned, together. Waiting for clean hours within a day does not help now – every hour is dirty. What helps: use less (size the shop with autoscaling) and move what can wait for days into the windy days; the deadlines show which work can wait for days." to
        "Alles, was du gelernt hast, zusammen. Auf saubere Stunden innerhalb eines Tages zu warten hilft jetzt nicht, weil jede Stunde schmutzig ist. Was hilft: weniger verbrauchen (den Shop mit Autoscaling passend dimensionieren) und das, was Tage warten kann, in den Wind verschieben; welche Arbeit Tage warten kann, zeigen die Fristen.",
    "Exchange rates" to
        "Wechselkurse",
    "Expected" to
        "Erwartet",
    "Expected load: %lld load units" to
        "Erwartete Last: %lld Lasteinheiten",
    "Expected load in 1 h" to
        "Erwartete Last in 1 h",
    "Expected rating for the whole run with these settings, by the forecast: %@ (at least %@)" to
        "Erwartete Bewertung über den ganzen Lauf mit diesen Einstellungen, laut Prognose: %@ (mindestens %@)",
    "Expected saving by your data" to
        "Erwartet nach deinen Daten",
    "expected −%@ t" to
        "erwartet −%@ t",
    "External providers" to
        "Externe Anbieter",
    "Facility energy divided by IT energy: 1.0 would mean that all power goes to the servers. The worldwide average is about 1.5, hyperscalers reach 1.1. A warmer setpoint and cooling with outside air (free cooling) lower it." to
        "Energie des Rechenzentrums geteilt durch die Energie der IT: 1,0 hieße, aller Strom geht an die Server. Weltweit liegt der Schnitt bei etwa 1,5, Hyperscaler erreichen 1,1. Ein wärmerer Sollwert und Kühlen mit Außenluft (Free Cooling) senken sie.",
    "faster by a constant factor" to
        "schneller um einen konstanten Faktor",
    "Faster string handling in the templates" to
        "Schnellere String-Verarbeitung in den Templates",
    "Faulty file" to
        "Fehlerhafte Datei",
    "Fax as a cloud service" to
        "Fax als Cloud-Dienst",
    "Fax server" to
        "Fax-Server",
    "Feedback" to
        "Rückmeldung",
    "feedback %@ min (at most %lld min)" to
        "Rückmeldung %@ min (höchstens %lld min)",
    "Feedback (min)" to
        "Rückmeldung (min)",
    "Feedback and ideas: github.com/Diavolezza/LoadShift/issues" to
        "Rückmeldungen und Ideen: github.com/Diavolezza/LoadShift/issues",
    "Feedback within 20 minutes, UI tests before the release and less CO₂ than the reference" to
        "Rückmeldung innerhalb von 20 Minuten, UI-Tests vor dem Release und weniger CO₂ als die Referenz",
    "Feedback (up to the unit tests, if an agent is free)" to
        "Rückmeldung (bis zu den Unit-Tests, wenn ein Agent frei ist)",
    "Feedback ≤ %lld min" to
        "Rückmeldung ≤ %lld min",
    "Fewer hosts, less idle power: pack the VMs tighter. Two things decide whether a VM fits: its RAM and its CPU over the day. By RAM alone five hosts would do – but then the peaks collide." to
        "Weniger Hosts, weniger Leerlaufstrom: Packe die VMs dichter. Ob eine VM passt, hängt von ihrem RAM und ihrer CPU-Last über den Tag ab. Nach RAM allein würden fünf Hosts reichen, aber dann kollidieren die Spitzen.",
    "File server" to
        "Dateiserver",
    "Find out where the IT emissions of a whole organization come from and decide what to change first." to
        "Finde heraus, woher die IT-Emissionen eines ganzen Unternehmens kommen. Entscheide dann, was zuerst geändert wird.",
    "Finds employees and documents" to
        "Findet Beschäftigte und Dokumente",
    "First Fit Decreasing, by the sum of the VM peaks" to
        "First Fit Decreasing, Summe der Spitzen",
    "First Fit Decreasing, daily profiles up to 100 %" to
        "First Fit Decreasing, Tagesprofile bis 100 %",
    "First Fit Decreasing, daily profiles up to 85 %" to
        "First Fit Decreasing, Tagesprofile bis 85 %",
    "First Fit Decreasing, RAM only" to
        "First Fit Decreasing, nur RAM",
    "Fix the N+1 queries in the product list" to
        "N+1-Abfragen in der Produktliste beheben",
    "Fixed" to
        "Fest",
    "fixed %lld servers" to
        "fest %lld Server",
    "Fixed number" to
        "Feste Anzahl",
    "Fixed: %lld servers all day" to
        "Fest: %lld Server den ganzen Tag",
    "Font: Inter, SIL Open Font License 1.1" to
        "Schrift: Inter, SIL Open Font License 1.1",
    "Footprint: about %@ t CO₂ a year" to
        "Fußabdruck: rund %@ t CO₂ im Jahr",
    "For 10 years the state of every payment at any past moment can be reconstructed – for disputes and audits." to
        "10 Jahre lang lässt sich der Stand jeder Zahlung zu jedem früheren Zeitpunkt rekonstruieren, für Streitfälle und Prüfungen.",
    "For all kinds" to
        "Für alle Arten",
    "for good" to
        "für immer",
    "For these measures the consultant's list gives %@ t over three years – %@ of the %@ t the company emits in that time." to
        "Für diese Maßnahmen stehen in der Liste des Beratungshauses %@ t in drei Jahren, das sind %@ der %@ t, die das Unternehmen in dieser Zeit verursacht.",
    "Forecast update: the wind drops about 12 hours earlier than forecast." to
        "Neue Prognose: Der Wind lässt etwa 12 Stunden früher nach als vorhergesagt.",
    "Forecast while it runs: %lld g/kWh · start by %@" to
        "Prognose während der Laufzeit: %1\$lld g/kWh · spätestens %2\$@",
    "Forecast: %lld g/kWh, ±%lld %%" to
        "Prognose: %1\$lld g/kWh, ±%2\$lld %%",
    "Four places, each with its own facts: the cloud in Frankfurt and in Stockholm with a PUE of 1.15, the colocation with 1.35, the server room with 1.7 (the PUE is what the whole site draws for every watt the servers draw). The grid in Germany has about 380 g CO₂ per kWh, in Sweden about 30. In the cloud the company pays for the server equivalents an application is given; on own hardware an application needs enough servers for its peak, and they run whether busy or not. Making a new server emits about 1.5 t CO₂." to
        "Vier Orte, jeder mit eigenen Zahlen: die Cloud in Frankfurt und in Stockholm mit einer PUE von 1,15, die Colocation mit 1,35, der Serverraum mit 1,7 (die PUE ist, was der ganze Standort für jedes Watt der Server zieht). Das Netz in Deutschland hat etwa 380 g CO₂ pro kWh, in Schweden etwa 30. In der Cloud zahlt das Unternehmen für die Server-Äquivalente, die einer Anwendung zugeteilt sind; auf eigener Hardware braucht eine Anwendung genug Server für ihre Spitze. Diese laufen immer, ob ausgelastet oder nicht. Die Herstellung eines neuen Servers verursacht etwa 1,5 t CO₂.",
    "Four places: two cloud regions, a colocation, the company's own server room" to
        "Vier Orte: zwei Cloud-Regionen, eine Colocation, der eigene Serverraum",
    "Framework and the rest" to
        "Framework und der Rest",
    "France" to
        "Frankreich",
    "Frankfurt" to
        "Frankfurt",
    "Fresh enough" to
        "Aktuell genug",
    "Fresh only when opened." to
        "Aktuell erst beim Öffnen.",
    "Fresh within" to
        "Aktuell binnen",
    "Fresh within %@." to
        "Aktuell binnen %@.",
    "Friday" to
        "Fr",
    "from %@" to
        "ab %@",
    "From %@ – %@: %@" to
        "Ab %@ – %@: %@",
    "From 03:00 to 07:00 it computes all catalog pages in all variants (language, currency, sort order) in advance, so that nothing is missing in the morning." to
        "Berechnet von 03:00 bis 07:00 alle Katalogseiten in allen Varianten (Sprache, Währung, Sortierung) vorab, damit morgens nichts fehlt.",
    "from year %lld, quarter %lld: %lld new servers" to
        "ab Jahr %lld, Quartal %lld: %lld neue Server",
    "First full backup" to
        "Erstes Vollbackup",
    "Second full backup" to
        "Zweites Vollbackup",
    "Full backup" to
        "Vollbackup",
    "Full: entries are pushed out before their TTL ends." to
        "Voll: Einträge werden verdrängt, bevor ihre TTL abläuft.",
    "Gartner's TIME model gives each quadrant a decision: tolerate what is in good condition but of little value, invest in what is good and valuable, migrate what is valuable but in poor condition, eliminate what is neither. Counted over three years, two things matter as much as the decision: when a project starts – the team can only run three – and when the old system is really off." to
        "Das TIME-Modell von Gartner gibt jedem Quadranten eine Entscheidung: Tolerate, was in gutem Zustand, aber von geringem Wert ist; Invest in das, was gut und wertvoll ist; Migrate, was wertvoll, aber in schlechtem Zustand ist; Eliminate, was beides nicht ist. Über drei Jahre sind zwei Zeitpunkte so wichtig wie die Entscheidung: wann ein Projekt beginnt (das Team schafft nur drei gleichzeitig) und wann das alte System abgeschaltet ist.",
    "Germany" to
        "Deutschland",
    "Get recommendations" to
        "Empfehlungen sehen",
    "Glossary" to
        "Lexikon",
    "Goal not reached" to
        "Nicht geschafft",
    "Goals" to
        "Ziele",
    "Going deeper" to
        "Vertiefung",
    "good" to
        "gut",
    "good data" to
        "gute Daten",
    "GPS positions reused for" to
        "GPS-Positionen wiederverwendet für",
    "GPU server for the models" to
        "GPU-Server für die Modelle",
    "GPU servers" to
        "GPU-Server",
    "GPU servers (average)" to
        "GPU-Server (Mittel)",
    "GPU servers running now" to
        "GPU-Server, die jetzt laufen",
    "Great Britain" to
        "Großbritannien",
    "Green certificates" to
        "Grüne Zertifikate",
    "green certificates (guarantees of origin)" to
        "grüne Zertifikate (Herkunftsnachweise)",
    "Green certificates made the report zero and changed nothing in the grid: the hydro plants behind them run anyway. In the report the plain grid contract even looked worse than the grid's average – the residual mix is what is left after others have claimed the green part [S36]. The wind farm adds clean energy, but only while the wind blows: moving the batch jobs into the windy hours let the data center use more of it. 24/7 carbon-free energy covers every hour – and it was affordable only once the data center needed less energy. For 2025 Google reports 65 % carbon-free energy in the hour across its data centers [S38]. A proposal for the GHG Protocol's new Scope 2 rules recommends matching in the hour at first and would require it later [S37]." to
        "Grüne Zertifikate machten den Bericht zu null und änderten nichts im Netz: Die Wasserkraftwerke dahinter laufen ohnehin. Im Bericht sah der Graustrom sogar schlechter aus als der Durchschnitt des Netzes: Der Residualmix ist das, was übrig bleibt, nachdem andere den grünen Teil für sich beansprucht haben [S36]. Der Windpark bringt sauberen Strom dazu, aber nur, solange der Wind weht: Die Batch-Jobs in die windigen Stunden zu legen, ließ das Rechenzentrum mehr davon nutzen. 24/7 CO₂-freier Strom deckt jede Stunde, war aber erst bezahlbar, als das Rechenzentrum weniger Energie brauchte. Für 2025 meldet Google 65 % CO₂-freien Strom in der Stunde über seine Rechenzentren [S38]. Ein Vorschlag für die neuen Scope-2-Regeln des GHG Protocol empfiehlt den Abgleich in der Stunde zunächst nur und soll ihn später verlangen [S37].",
    "Green IT – from code to portfolio" to
        "Green IT vom Code bis zum Portfolio",
    "Green on paper" to
        "Grün auf dem Papier",
    "Green pipeline" to
        "Grüne Pipeline",
    "greenest hours" to
        "grünste Stunden",
    "Greenest hours" to
        "Grünste Stunden",
    "Greenest hours (forecast)" to
        "Sauberste Stunden (Prognose)",
    "Greenest hours, planned again after the forecast update" to
        "Sauberste Stunden, nach der neuen Prognose neu geplant",
    "Greenest hours, planned once" to
        "Sauberste Stunden, einmal geplant",
    "Greenhouse gases counted together: each gas weighted by how much it warms the climate compared with CO₂." to
        "Treibhausgase zusammengezählt: jedes Gas danach gewichtet, wie stark es das Klima im Vergleich zu CO₂ erwärmt.",
    "Greetings and thanks" to
        "Grüße und Dank",
    "Grid" to
        "Netz",
    "grid %lld g/kWh" to
        "Netz %lld g/kWh",
    "Grid data: Electricity Maps, Grid Review 2025 (life-cycle, imports included)" to
        "Netzdaten: Electricity Maps, Grid Review 2025 (Lebenszyklus, Importe eingerechnet)",
    "Grid mix, autoscaling at 50 %, jobs at once (reference)" to
        "Netzstrom, Autoscaling bei 50 %, Jobs sofort (Referenz)",
    "grid mix, no contract" to
        "Netzstrom, kein Vertrag",
    "Grid now" to
        "Netz jetzt",
    "grid on average %lld g/kWh" to
        "Strommix im Mittel %lld g/kWh",
    "Grid: %lld g/kWh" to
        "Strom: %lld g/kWh",
    "Growing data" to
        "Wachsende Daten",
    "gRPC with Protobuf" to
        "gRPC mit Protobuf",
    "Guarantees of origin for the company's own data center" to
        "Herkunftsnachweise für das eigene Rechenzentrum",
    "Guarantees of origin from hydro plants that have run for decades, +%@ cents/kWh." to
        "Herkunftsnachweise von Wasserkraftwerken, die seit Jahrzehnten laufen, +%@ ct/kWh.",
    "Half of the weight was a video that only one visit in twenty watches. Then the images: a modern format, in the size the screen needs, and only when someone scrolls to them. Two changes seemed to save energy but made the page slow: converting the images on every request instead of once, and lazy loading the first image as well – the LCP measures exactly that image [S30]. Light pages are fast pages; here the two goals point the same way. The energy per gigabyte used here is a model value: it spreads the energy of networks and devices over the data they move [S28], and it is disputed – a network does not need much more energy for one more gigabyte. It shows what heavy pages cause on average, not what a single byte costs. Not counted here: phones replaced early because the web has become too heavy for them." to
        "Die Hälfte des Gewichts war ein Video, das nur bei jedem zwanzigsten Besuch angeschaut wird. Dann die Bilder: ein modernes Format, in der Größe, die der Bildschirm braucht. Geladen werden sie erst, wenn jemand zu ihnen scrollt. Zwei Änderungen sahen grün aus und machten die Seite langsam: die Bilder bei jedem Request umzuwandeln statt einmal und auch das erste Bild lazy zu laden. Der LCP misst genau dieses Bild [S30]. Leichte Seiten sind schnelle Seiten; hier zeigen beide Ziele in dieselbe Richtung. Die Energie pro GB ist ein Modellwert: Sie verteilt die Energie von Netzen und Geräten auf die Daten, die sie bewegen [S28]. Der Wert ist umstritten, denn ein Netz braucht für ein Gigabyte mehr kaum mehr Energie. Sie zeigt, was schwere Seiten im Mittel verursachen, nicht, was ein einzelnes Byte kostet. Nicht gezählt: Smartphones, die früher ersetzt werden, weil das Web für sie zu schwer geworden ist.",
    "Hardly used since the new wiki" to
        "Seit dem neuen Wiki kaum genutzt",
    "Hardware renewal" to
        "Hardware-Erneuerung",
    "Hardware renewal: the year's budget, the generation on offer, and per site its servers, capacity against the peak load, CO₂ so far, and how many new servers it gets." to
        "Hardware-Erneuerung: das Budget des Jahres, die angebotene Generation und je Standort die Server, die Kapazität gegen die Spitzenlast, das CO₂ bisher und wie viele neue Server er bekommt.",
    "HD everywhere" to
        "Überall HD",
    "HD on phones and laptops, 4K on TVs" to
        "HD auf Smartphones und Laptops, 4K auf Fernsehern",
    "HDD storage with erasure coding (1.5 times the data): read within a second. About %@ kg CO₂ per TB and year." to
        "HDD-Speicher mit Erasure Coding (die Daten plus die Hälfte): innerhalb einer Sekunde lesbar. Etwa %@ kg CO₂ je TB und Jahr.",
    "Head count, absences, costs – mostly at the start of the month" to
        "Personalstand, Fehlzeiten, Kosten; meist am Monatsanfang",
    "Headroom is insurance: it costs energy every hour, whether the peak comes or not. When a peak is known in advance, scheduled scaling is cheaper – cloud platforms offer it next to the autoscaler. Predictive autoscaling goes one step further and learns such peaks from the past. Part of the 30 minutes is the software itself: a Java service often needs a while to start and warm up. GraalVM Native Image or CRaC (Coordinated Restore at Checkpoint) start it in a fraction of the time – the faster a server is ready, the less headroom the autoscaler needs." to
        "Reserve ist eine Versicherung: Sie kostet jede Stunde Energie, ob die Spitze kommt oder nicht. Ist eine Spitze vorher bekannt, ist Scheduled Scaling günstiger. Cloud-Plattformen bieten das neben dem Autoscaling an. Predictive Autoscaling geht einen Schritt weiter und lernt solche Spitzen aus der Vergangenheit. Ein Teil der 30 Minuten ist die Software selbst: Ein Java-Dienst braucht oft eine Weile, bis er gestartet und warmgelaufen ist. GraalVM Native Image oder CRaC (Coordinated Restore at Checkpoint) starten ihn in einem Bruchteil der Zeit. Je schneller ein Server bereit ist, desto weniger Reserve braucht das Autoscaling.",
    "Heat wave" to
        "Hitzewelle",
    "Here, moving work to another place saves more than moving it to another time: no hour in the German grid comes close to Norway's hydropower. Look at the energy: it rose – the transfers need energy too – and still the CO₂ fell. Location Shifting saves carbon, not energy. The two training jobs were the best candidates – hours of computing for little data. The search index was a close call: moving its 3 terabytes costs about as much CO₂ as Oslo saves. The videos were the worst: 30 terabytes through the network cost more CO₂ than Oslo saved, and the transfer took most of a working day. The price calculation needs its database in Frankfurt and misses its deadline far from it; customer data may not leave the country by contract. Moving data has a cost. And clean electricity is not unlimited: if everyone moves to Norway, it runs short there. Location Shifting works best with capacity that is there anyway." to
        "Der Ort spart hier mehr als die Zeit: Keine Stunde im deutschen Netz kommt an Norwegens Wasserkraft heran. Schau auf die Energie: Sie stieg, weil auch die Übertragungen Energie brauchen. Trotzdem sank das CO₂. Location Shifting spart CO₂, nicht Energie. Die Trainings waren die besten Kandidaten: Sie rechnen viele Stunden und brauchen wenig Daten. Der Suchindex war ein Grenzfall: Seine 3 Terabyte zu übertragen kostet etwa so viel CO₂, wie Oslo spart. Die Videos waren die schlechtesten: 30 Terabyte durchs Netz kosten mehr CO₂, als Oslo spart. Außerdem dauert die Übertragung fast einen Arbeitstag. Die Preisberechnung braucht ihre Datenbank in Frankfurt und verpasst fern von ihr die Frist; Kundendaten dürfen laut Vertrag das Land nicht verlassen. Große Datenmengen zu übertragen kostet Zeit und Energie. Auch sauberer Strom ist nicht unbegrenzt: Ziehen alle nach Norwegen, wird er dort knapp. Location Shifting wirkt am besten mit Kapazität, die ohnehin da ist.",
    "high" to
        "hoch",
    "Hit or miss" to
        "Treffer oder nicht",
    "hits now: %@ · %lld GB" to
        "Treffer jetzt: %1\$@ · %2\$lld GB",
    "Host %lld: expected peak %@ of %lld load units – above %@ requests get slow." to
        "Host %1\$lld: erwartete Spitze %2\$@ von %3\$lld Lasteinheiten. Über %4\$@ werden Requests langsam.",
    "Host %lld: expected peak %@ of %lld load units – more than the host can serve." to
        "Host %1\$lld: erwartete Spitze %2\$@ von %3\$lld Lasteinheiten, mehr als der Host schafft.",
    "Hosts in use" to
        "Hosts in Benutzung",
    "Hosts in use, RAM, warnings for hosts that will be too busy, the VM kinds with their daily profiles." to
        "Hosts in Benutzung, RAM, Warnungen für Hosts, die zu voll werden, die VM-Arten mit ihren Tagesprofilen.",
    "hot" to
        "hot",
    "Hot, TB" to
        "Hot, TB",
    "Hourly matched (what the stars count)" to
        "In der Stunde abgeglichen (zählt für die Sterne)",
    "Hours with data too old" to
        "Stunden mit zu alten Daten",
    "How many nines?" to
        "Wie viele Neunen?",
    "How much CO₂e the generation of one kilowatt-hour of electricity emits, in g CO₂e/kWh. It changes from hour to hour with the share of wind, sun, water, coal and gas in the grid." to
        "Wie viel CO₂e die Erzeugung einer Kilowattstunde Strom verursacht, in g CO₂e/kWh. Sie ändert sich von Stunde zu Stunde mit dem Anteil von Wind, Sonne, Wasser, Kohle und Gas im Netz.",
    "How one software product serves several customers (tenants): each with an instance of its own (silo), with shared servers but a database of its own (bridge), or with everything shared and the customers told apart by a tenant ID (pool)." to
        "Wie eine Software mehrere Kundenfirmen (Tenants) bedient: jede mit eigener Instanz (Silo), mit gemeinsamen Servern, aber eigener Datenbank (Bridge), oder mit allem gemeinsam und den Firmen an einer Tenant-ID unterschieden (Pool).",
    "How the system is split" to
        "Schnitt",
    "How the work of an algorithm grows with the amount of data n, written in Big O notation: O(1) stays the same, O(n) grows in step with the data, O(n²) with its square. For small data the difference hardly shows; for growing data it is what matters." to
        "Wie die Arbeit eines Algorithmus mit der Datenmenge n wächst, geschrieben in O-Notation: O(1) bleibt gleich, O(n) wächst im Gleichschritt mit den Daten, O(n²) mit ihrem Quadrat. Bei kleinen Daten fällt der Unterschied kaum auf; bei wachsenden Daten bestimmt er den Aufwand.",
    "HR software for %lld customer companies" to
        "Eine HR-Software für %lld Kundenunternehmen",
    "HR system" to
        "Personalsystem",
    "HTML, CSS and scripts" to
        "HTML, CSS und Skripte",
    "Image conversion" to
        "Bildkonvertierung",
    "Image recognition training" to
        "Training Bilderkennung",
    "Image resizing on every request" to
        "Bildskalierung bei jedem Request",
    "Image sizes for the screen" to
        "Bildgrößen passend zum Bildschirm",
    "Images" to
        "Bilder",
    "Images of old products" to
        "Bilder alter Produkte",
    "In a distributed system, communication is work: every call is serialized, sent, received and deserialized, and every instance runs its runtime even without a request. Fewer and leaner calls, data that is already there and a split that fits save energy – as long as the customers still see where their parcel really is." to
        "In einem verteilten System ist Kommunikation Arbeit: Jeder Aufruf wird serialisiert, gesendet, empfangen und deserialisiert. Jede Instanz betreibt ihre Laufzeitumgebung auch ohne Anfrage. Weniger und schlankere Aufrufe, schon vorhandene Daten und ein passender Schnitt sparen Energie. Die Kundschaft muss aber weiterhin sehen, wo ihr LKW gerade ist.",
    "in progress: %lld of %lld story points left" to
        "in Arbeit: noch %1\$lld von %2\$lld Story Points",
    "In the cloud it already runs only when needed." to
        "In der Cloud läuft sie ohnehin nur, wenn sie gebraucht wird.",
    "In the cloud today: %lld server equivalents, on average %@ busy, €%@ a year." to
        "Heute in der Cloud: %lld Server-Äquivalente, im Mittel zu %@ ausgelastet, %@ € im Jahr.",
    "In the report" to
        "Im Bericht",
    "In the report (market-based)" to
        "Im Bericht (marktbasiert)",
    "In the report (market-based), t CO₂" to
        "Im Bericht (marktbasiert), t CO₂",
    "In the report every move out of the cloud looked worse: there the cloud showed zero emissions, because the provider's certificates count market-based. Location-based accounting depends on the physics. Steady load such as the ERP database could leave: own servers sized for it are well used, the CO₂ stays about the same and the costs fall to less than half – but the team for the company's own hardware adds €165,000 over three years. The web shop could not: for its campaigns it would need 22 servers that idle most of the year – in the cloud it uses only what it needs. The largest saving came neither from leaving nor from staying, but from Stockholm: the same servers on a grid with less than a tenth of the CO₂. For the plant's ERP that is too far: 200 queries one after the other make a booking take almost three seconds. And switching off pays everywhere: test environments that are off at night cost less and emit less, in the cloud as on own servers." to
        "Im Bericht sah jeder Umzug aus der Cloud schlechter aus: Dort stand die Cloud bei null, weil marktbasiert die Zertifikate des Anbieters zählen. Standortbasiert zählt der Strom, der am Standort aus dem Netz kommt. Gleichmäßige Last wie die ERP-Datenbank konnte umziehen: Passend bemessene eigene Server sind gut ausgelastet, das CO₂ bleibt etwa gleich. Die Kosten sinken auf weniger als die Hälfte; dazu kommt aber das Team für die eigene Hardware mit 165.000 € in drei Jahren. Der Webshop nicht: Für seine Kampagnen bräuchte er 22 Server, die fast das ganze Jahr leer laufen. In der Cloud belegt er nur, was er braucht. Am meisten sparte weder Gehen noch Bleiben, sondern Stockholm: dieselben Server an einem Netz mit weniger als einem Zehntel des CO₂. Für das ERP des Werks ist das zu weit: 200 Abfragen nacheinander machen aus einer Buchung fast drei Sekunden. Und Abschalten lohnt sich überall: Testumgebungen, die nachts aus sind, kosten weniger und verursachen weniger CO₂, in der Cloud wie auf eigenen Servern.",
    "In time" to
        "In der Zeit",
    "In time: %@" to
        "Rechtzeitig: %@",
    "In Warsaw a new server saves many times its embodied emissions; in Paris it saves little, because the electricity is almost free of CO₂ – there it only has to carry the growth and replace the failed servers, and later generations do that better. The question is not “new or old?” but “where does new hardware replace dirty electricity?”. The earlier the budget goes to the dirty grid, the more it saves – as long as the clean site keeps enough capacity." to
        "In Warschau spart ein neuer Server ein Vielfaches seiner Herstellungsemissionen; in Paris spart er wenig, weil der Strom fast frei von CO₂ ist. Dort werden neue Server nur für das Wachstum und als Ersatz für ausgefallene gebraucht. Das können spätere Generationen besser. Die Frage ist nicht „neu oder alt?“, sondern „wo ersetzt neue Hardware schmutzigen Strom?“. Je früher das Budget in den schmutzigen Strommix geht, desto mehr spart es, solange der saubere Standort genug Kapazität behält.",
    "Inactive customer accounts" to
        "Inaktive Kundenkonten",
    "Input: the orders of the last year with the customers' names and addresses." to
        "Eingabe: die Bestellungen des letzten Jahres mit Namen und Adressen der Kundschaft.",
    "Instances always running" to
        "Instanzen, die immer laufen",
    "Intranet and wiki" to
        "Intranet und Wiki",
    "Invalidate the catalog pages when the prices change" to
        "Katalogseiten bei Preisänderung invalidieren",
    "invalidation" to
        "Invalidierung",
    "Inventory" to
        "Inventur",
    "inventory %@ from the real footprint (at most ±%@)" to
        "Inventur %@ vom wahren Fußabdruck entfernt (höchstens ±%@)",
    "Inventory and plan" to
        "Inventur und Plan",
    "Inventory within ±%@ of the real footprint" to
        "Inventur höchstens ±%@ vom wahren Fußabdruck entfernt",
    "Inventory within ±15 % of the real footprint, within the budget, and less CO₂ next year" to
        "Inventur höchstens 15 % vom wahren Fußabdruck entfernt, Budget eingehalten und weniger CO₂ im nächsten Jahr",
    "Invoices kept for 8 years (law)" to
        "Rechnungen 8 Jahre aufbewahrt (Gesetz)",
    "ISO/IEC 21031: the CO₂e of software per functional unit – energy times carbon intensity plus embodied emissions, per request, per user or per job. It falls only with less energy, cleaner energy or less hardware, not with offsets." to
        "ISO/IEC 21031: das CO₂e einer Software je funktionaler Einheit (Energie mal CO₂-Intensität plus Herstellungsemissionen), je Request, je Person oder je Job. Sie sinkt nur mit weniger Energie, saubererer Energie oder weniger Hardware, nicht mit Kompensation.",
    "IT power" to
        "IT-Leistung",
    "Its functions are being rebuilt on the web shop's platform" to
        "Seine Funktionen entstehen gerade neu auf der Plattform des Webshops",
    "Its pages would fit into the office suite's own wiki" to
        "Seine Seiten passen ins Wiki der Office-Suite",
    "Jobs done" to
        "Jobs fertig",
    "Jobs on time" to
        "Jobs rechtzeitig",
    "JSON for the product catalog, built on every request" to
        "JSON für den Produktkatalog, bei jedem Request neu gebaut",
    "Kappa" to
        "Kappa",
    "Keep everything?" to
        "Alles aufheben?",
    "Keeping results for a while so that they need not be computed or fetched again. The time to live (TTL) sets how long an entry counts, the hit rate how often a request finds its answer in the cache. A cache trades memory and freshness for computation." to
        "Ergebnisse eine Zeit lang aufbewahren, damit sie nicht erneut berechnet oder geholt werden müssen. Die Time to Live (TTL) gibt an, wie lange ein Eintrag gilt, die Trefferquote, wie oft eine Anfrage ihre Antwort im Cache findet. Ein Cache tauscht Speicher und Aktualität gegen Rechenarbeit.",
    "Keeps enough servers on for the expected load of the next hour – or the measured load, if it is higher – at %@ utilization. The rest is headroom." to
        "Hält genug Server für die erwartete Last der nächsten Stunde (oder die gemessene, falls sie höher ist) bei %@ Auslastung. Der Rest ist Reserve.",
    "Kept" to
        "Aufbewahrt",
    "Kept for six to eight years by law" to
        "Laut Gesetz sechs bis acht Jahre aufzubewahren",
    "Kept only as long as required, each kind as cold as its requirements allow" to
        "Nur so lange aufbewahrt wie verlangt, jede Art so kalt, wie ihre Anforderungen erlauben",
    "Kept only as long as required, everything warm" to
        "Nur so lange aufbewahrt wie verlangt, alles warm",
    "Kinds that refresh in the background share one wake-up every 15 minutes and one combined answer, instead of each waking the phone on its own." to
        "Arten, die im Hintergrund aktualisieren, teilen sich ein Wecken alle 15 Minuten und eine gemeinsame Antwort, statt das Smartphone jede für sich zu wecken.",
    "Known: the invoices. Spend-based: %@ kg CO₂e per €1,000." to
        "Bekannt: die Rechnungen. Ausgabenbasiert: %@ kg CO₂e je 1.000 €.",
    "Lambda" to
        "Lambda",
    "Lambda and Kappa architecture" to
        "Lambda and Kappa architecture",
    "large" to
        "groß",
    "large + reasoning" to
        "groß + Reasoning",
    "Large customer" to
        "Große Firma",
    "Large images, video plays by itself, 100 products, six tags (reference)" to
        "Große Bilder, Video spielt von selbst, 100 Produkte, sechs Tags (Referenz)",
    "Large model" to
        "Großes Modell",
    "Large model for everything, batching 1 s" to
        "Großes Modell für alles, Batching 1 s",
    "Large model for everything, one question at a time (reference)" to
        "Großes Modell für alles, eine Frage nach der anderen (Referenz)",
    "Large model with reasoning" to
        "Großes Modell mit Reasoning",
    "Last run: really %@ t in three years" to
        "Letzter Lauf: wirklich %@ t in drei Jahren",
    "late, %@" to
        "zu spät, %@",
    "Layers" to
        "Layers",
    "Layers, current state" to
        "Layers, aktueller Stand",
    "Lazily loaded images load only when the visitor scrolls to them." to
        "Lazy geladene Bilder laden erst, wenn jemand zu ihnen scrollt.",
    "Lazy loading" to
        "Lazy Loading",
    "Lazy-load the product images" to
        "Produktbilder erst beim Scrollen laden",
    "LCP %@ s (at most %@ s)" to
        "LCP %@ s (höchstens %@ s)",
    "LCP (75 % of the visits faster)" to
        "LCP (75 % der Besuche schneller)",
    "LCP at most 2.5 s and less CO₂ than the reference" to
        "LCP höchstens 2,5 s und weniger CO₂ als die Referenz",
    "Leave it as it is." to
        "Lassen, wie es ist.",
    "Leave the cloud?" to
        "Raus aus der Cloud?",
    "Left" to
        "Übrig",
    "Limit storage quotas" to
        "Speicherkontingente begrenzen",
    "List" to
        "Liste",
    "Load %lld, capacity %lld (%lld servers on)" to
        "Last %1\$lld, Kapazität %2\$lld (%3\$lld Server an)",
    "Load (line) and capacity of the running servers (area) – red: slow requests" to
        "Last (Linie) und Kapazität der laufenden Server (Fläche); rot: langsame Requests",
    "Load / capacity" to
        "Last / Kapazität",
    "Load over a week" to
        "Last über eine Woche",
    "Location" to
        "Standort",
    "Location Shifting: let the work run where the electricity is clean. But work does not travel alone – its data must go along. Moving terabytes takes hours and energy in the network; a job that talks to a database all the time becomes slow far away from it; and some data may not leave the country at all. Move what needs much computing and little data." to
        "Location Shifting: Lass die Arbeit dort laufen, wo der Strom sauber ist. Mit dem Job müssen aber auch seine Daten an den anderen Ort. Terabytes zu verschieben dauert Stunden und kostet Energie im Netz; ein Job, der ständig eine Datenbank abfragt, wird fern von ihr langsam; und manche Daten dürfen das Land gar nicht verlassen. Verschiebe, was viel rechnet und wenig Daten hat.",
    "Location-based (the grid's average)" to
        "Standortbasiert (Durchschnitt des Netzes)",
    "Location-based incl. manufacturing" to
        "Standortbasiert mit Herstellung",
    "Location-based incl. manufacturing – counts for the stars" to
        "Standortbasiert mit Herstellung (zählt für die Sterne)",
    "Location-based incl. manufacturing, t CO₂" to
        "Standortbasiert mit Herstellung, t CO₂",
    "Location: for every job its servers, duration, time window and data – and where it runs. You decide this before the start. Above it: the batch rule for both sites." to
        "Standort: für jeden Job seine Server, Dauer, Zeitfenster und Daten sowie der Ort, an dem er läuft. Entscheide vor dem Start; darüber die Batch-Regel für beide Standorte.",
    "Log at INFO instead of DEBUG in production" to
        "In Produktion auf INFO statt DEBUG loggen",
    "Logged-in customers see offers that fit their contracts." to
        "Angemeldete Kundschaft sieht Angebote, die zu ihren Verträgen passen.",
    "Logging at DEBUG level" to
        "Logging auf DEBUG-Level",
    "Login" to
        "Login",
    "Logs" to
        "Logs",
    "long polling" to
        "Long Polling",
    "Longer than allowed: some answers will be stale." to
        "Länger als erlaubt: Manche Antworten werden veraltet sein.",
    "low" to
        "niedrig",
    "Mail archive" to
        "Mail-Archiv",
    "Business mails must be kept for six years by law, accounting records for eight" to
        "Geschäftliche Mails müssen laut Gesetz sechs Jahre aufbewahrt werden, Buchungsbelege acht",
    "Making servers" to
        "Herstellung der Server",
    "Manufacturing the 8 new servers emits about 10 t CO₂; three quarters" to
        "Die Herstellung der 8 neuen Server verursacht rund 10 t CO₂e; drei Quartale",
    "Marketing has stored its videos there for years" to
        "Das Marketing legt dort seit Jahren seine Videos ab",
    "Marketing needs the visitor counts; all three options deliver them." to
        "Das Marketing braucht die Besucherzahlen; jeder Weg liefert sie.",
    "Master data (customers, trucks)" to
        "Stammdaten (Kunden, LKWs)",
    "Matching electricity consumption with carbon-free generation in the same hour and the same grid, instead of buying certificates for the year. Under the GHG Protocol there are two ways to report Scope 2: location-based (the grid's average) and market-based (contracts and certificates); only matching in the hour shows what the electricity really was." to
        "Den Stromverbrauch mit CO₂-freier Erzeugung in derselben Stunde und im selben Netz abgleichen, statt Zertifikate für das Jahr zu kaufen. Nach dem GHG Protocol gibt es zwei Arten, Scope 2 zu berichten: standortbasiert (der Durchschnitt des Netzes) und marktbasiert (Verträge und Zertifikate); nur der Abgleich in der Stunde zeigt, wie sauber der verbrauchte Strom war.",
    "materialized view" to
        "materialisierte Sicht",
    "Materialized view for the sales dashboard" to
        "Materialisierte Sicht für das Umsatz-Dashboard",
    "May be down" to
        "Darf ausfallen",
    "May be up to %@ old." to
        "Darf bis zu %@ alt sein.",
    "May be up to a day old." to
        "Darf bis zu einem Tag alt sein.",
    "Measure before you optimize: the big items on the team's list hardly mattered, while a one-line change of the log level saved a tenth of the CPU. The checkout is Amdahl's law at work: however much faster a part gets, the whole gains at most its share. Less work per request lowers the energy and – with autoscaling – the number of servers; a data center that needs fewer servers also buys less hardware later. In these few days the servers are already there, so their manufacturing counts the same for you and the reference. The SCI (Software Carbon Intensity, CO₂ per functional unit – here per 1,000 requests) shows the effect independent of the load." to
        "Erst messen, dann optimieren: Die großen Punkte auf der Liste des Teams brachten kaum etwas, eine einzige Zeile beim Log-Level dagegen ein Zehntel der CPU. Der Checkout zeigt Amdahls Gesetz: Wie viel schneller ein Teil auch wird, das Ganze gewinnt höchstens seinen Anteil. Weniger Arbeit pro Request senkt die Energie und mit Autoscaling auch die Zahl der Server; ein Rechenzentrum, das weniger Server braucht, kauft später auch weniger Hardware. In diesen paar Tagen stehen die Server schon da; ihre Herstellung zählt für dich und die Referenz gleich. Die SCI (Software Carbon Intensity, CO₂ pro Funktionseinheit, hier pro 1.000 Requests) zeigt den Effekt unabhängig von der Last.",
    "Measure first" to
        "Erst messen",
    "Measured now, with the settings running" to
        "Jetzt gemessen, mit den laufenden Einstellungen",
    "measured power" to
        "gemessener Strom",
    "Measured power and cloud recalculated" to
        "Strom gemessen und Cloud nachgerechnet",
    "Measured power per server (metered PDUs)" to
        "Strom je Server messen (Messsteckdosenleisten)",
    "Measures" to
        "Maßnahmen",
    "Measures sorted by what it costs to avoid a tonne of CO₂: each bar's width is the amount a measure avoids, its height the cost per tonne; the cheapest are on the left, some even save money. McKinsey made such curves widely known from 2007 onwards. They compare measures one at a time, as if they did not affect each other." to
        "Maßnahmen, sortiert nach dem, was eine vermiedene Tonne CO₂ kostet: Die Breite eines Balkens ist die Menge, die eine Maßnahme vermeidet, seine Höhe die Kosten je Tonne; die günstigsten stehen links, manche sparen sogar Geld. McKinsey hat solche Kurven ab 2007 bekannt gemacht. Sie vergleichen Maßnahmen einzeln, als beeinflussten sie einander nicht.",
    "measures where the time goes" to
        "misst, wohin die Zeit geht",
    "Measuring where a program spends its time and memory, function by function. A profiler shows the hot spots – often not where the team expects them. Without measuring, optimization is guesswork. Donald Knuth warned against premature optimization: optimizing before you know where it pays off." to
        "Messen, wo ein Programm seine Zeit und seinen Speicher verbraucht, Funktion für Funktion. Ein Profiler zeigt die Hotspots. Oft liegen sie nicht dort, wo das Team sie vermutet. Ohne Messung ist Optimieren Raten. Donald Knuth warnte vor Premature Optimization: optimieren, bevor man weiß, wo es sich lohnt.",
    "Memory now: %lld of %lld GB used" to
        "Speicher jetzt: %1\$lld von %2\$lld GB belegt",
    "Metered power strips in the racks, a month long. %@." to
        "Messende Steckdosenleisten in den Racks, einen Monat lang. %@.",
    "microservices" to
        "Microservices",
    "Microservices, REST, synchronous calls, no cache (reference)" to
        "Microservices, REST, synchrone Aufrufe, kein Cache (Referenz)",
    "Microservices: four deployments with two instances each, deployed and scaled on their own. Modular monolith: the same modules in one deployment, calls between them are method calls." to
        "Microservices: vier Deployments mit je zwei Instanzen, einzeln deployt und skaliert. Modularer Monolith: dieselben Module in einem Deployment, Aufrufe zwischen ihnen sind Methodenaufrufe.",
    "Minimum in a time window" to
        "Minimum in einem Zeitfenster",
    "Missed" to
        "Verpasst",
    "Missing for more stars: %@" to
        "Für mehr Sterne fehlt: %@",
    "MIT License" to
        "MIT-Lizenz",
    "Modern, nightly loads" to
        "Modern, nächtliche Ladeläufe",
    "Modern, well maintained" to
        "Modern, gut gepflegt",
    "modular monolith" to
        "modularer Monolith",
    "Modular monolith" to
        "Modularer Monolith",
    "Modular monolith with cache" to
        "Modularer Monolith mit Cache",
    "Modular monolith without cache" to
        "Modularer Monolith ohne Cache",
    "Monday" to
        "Mo",
    "Month end" to
        "Monatsende",
    "Monthly backups" to
        "Monatliche Backups",
    "More measures" to
        "Weitere Maßnahmen",
    "Morning" to
        "Morgen",
    "Most at a time" to
        "Höchstens gleichzeitig",
    "Most of its reports also exist in the data warehouse" to
        "Die meisten seiner Berichte gibt es auch im Data Warehouse",
    "Most of the CO₂ was in data nobody reads: logs, backups and click events kept for good, the first year of them on SSDs. Deleting helps most – what is not stored costs nothing – but only down to what the law, the security team and the departments need; for the customer accounts privacy even sets a maximum. Then the tier: the archive costs a fraction of the HDD storage, but reading takes hours – fine for a tax audit, not for a customer's order history. Two kinds need a closer look: after a month only 5 % of the logs matter, and the yearly report needs the monthly figures, not every click. Storage systems and cloud storage classes can move and delete data by age with lifecycle rules, so the plan does not depend on someone remembering it." to
        "Das meiste CO₂ steckte in Daten, die niemand liest: Logs, Backups und Klick-Events, für immer aufbewahrt, das erste Jahr davon auf SSDs. Löschen hilft am meisten (was nicht gespeichert ist, kostet nichts), aber nur bis zu dem, was Gesetz, Security-Team und Fachbereiche brauchen; bei den Kundenkonten setzt der Datenschutz sogar ein Maximum. Dann die Speicherklasse: Das Archiv kostet einen Bruchteil des HDD-Speichers, aber Lesen dauert Stunden. Das ist gut für eine Betriebsprüfung, nicht für die Bestellhistorie im Kundenkonto. Zwei Datenarten lohnen einen zweiten Blick: Nach einem Monat zählen nur 5 % der Logs. Der Jahresbericht braucht die Monatszahlen, nicht jeden Klick. Speichersysteme und Cloud-Speicherklassen verschieben und löschen Daten mit Lifecycle-Regeln nach ihrem Alter. So hängt der Plan nicht davon ab, dass jemand daran denkt.",
    "Most of the CO₂ was not on the servers but on the phones and in the network: every background refresh woke 400,000 phones 96 times a day, and the offers came along each time with 60 KB, changed or not. Conditional requests turn an unchanged answer into a short \"304 Not Modified\". What nobody needs while the app is closed – the offers – needs no refresh at all; they are loaded when the app is opened. Rare changes are a case for push: the delivery status and the number of unread messages reach the phone only when something happens, and \"The courier is at the door\" arrives in seconds. Frequent changes are a case for a stream: the courier on the map and the chat. A connection kept open in the background, on the other hand, wakes the phone every few minutes for a heartbeat message – real time everywhere is the most expensive plan." to
        "Das meiste CO₂ entstand nicht auf den Servern, sondern auf den Smartphones und im Netz: Jede Aktualisierung im Hintergrund weckte 400.000 Smartphones 96-mal am Tag. Die Angebote kamen jedes Mal mit 60 KB mit, ob geändert oder nicht. Bedingte Anfragen machen aus einer unveränderten Antwort ein kurzes „304 Not Modified“. Die Angebote braucht bei geschlossener App niemand. Sie brauchen keine Aktualisierung im Hintergrund, sondern werden beim Öffnen geladen. Seltene Änderungen sind ein Fall für Push: Lieferstatus und die Zahl der ungelesenen Nachrichten erreichen das Smartphone nur, wenn etwas passiert. „Der Kurier steht vor der Tür“ kommt in Sekunden. Häufige Änderungen sind ein Fall für einen Stream: der Kurier auf der Karte und der Chat. Eine im Hintergrund offen gehaltene Verbindung dagegen weckt das Smartphone alle paar Minuten für ein Lebenszeichen. Echtzeit überall ist der teuerste Plan.",
    "Most of the energy went into waiting: environments at night and at the weekend – they are used on weekdays from 8:00 to 18:00, a third of the week – and agents without a job. Agents on demand save the most with a remote cache: without it an agent starts empty, downloads and compiles everything again, and the feedback takes 18.5 minutes instead of 7.5. Test impact analysis cuts the tests to those a change can break [S31]; the slow UI tests do their job at night, in the greenest hours, as long as they have run before the release. Collecting commits saves runs but makes the team wait – fast feedback is a quality too. Tools such as Eco CI measure what a pipeline uses [S32]." to
        "Der größte Teil der Energie ging ins Warten: Umgebungen nachts und am Wochenende (genutzt werden sie werktags von 8 bis 18, ein Drittel der Woche) und Agents ohne Job. Agents auf Abruf sparen am meisten mit einem Remote-Cache: Ohne ihn startet ein Agent leer, lädt und kompiliert alles neu. Die Rückmeldung dauert dann 18,5 statt 7,5 Minuten. Test Impact Analysis beschränkt die Tests auf die, die eine Änderung brechen kann [S31]; die langsamen UI-Tests erfüllen ihren Zweck auch nachts in den grünsten Stunden, solange sie vor dem Release gelaufen sind. Commits zu sammeln spart Läufe, lässt das Team aber warten. Schnelle Rückmeldung ist auch eine Qualität. Werkzeuge wie Eco CI messen, was eine Pipeline verbraucht [S32].",
    "Most of the saving needed no compromise: 4K on a phone is work nobody sees. The eco mode adds the rest – in the dirty evening hours, where it saves most and where it is noticed most. SD goes too far: the viewers' rating falls below the target. In reality most of the energy of streaming goes into networks and devices, not into the data center [S8]; a lower bitrate saves there as well." to
        "Der größte Teil der Einsparung kostete nichts: 4K auf einem Smartphone ist Arbeit, die niemand sieht. Den Rest bringt der Eco-Modus in den schmutzigen Abendstunden, wo er am meisten spart und am meisten auffällt. SD geht zu weit: Damit fällt die Bewertung des Publikums unter das Ziel. In Wirklichkeit geht der größte Teil der Energie beim Streaming in Netze und Geräte, nicht ins Rechenzentrum [S8]; eine niedrigere Bitrate spart auch dort.",
    "Most of the servers were minimums and overhead: 40 customers, each with seven instances of one or two servers at least, plus load balancer and monitoring. Pooling the small customers saves the most, because their peaks spread out. The quality scenarios decide where not to pool – and only there: the contract asks for the bank's and the insurer's data on their own servers, not their whole stack; the large customer's month-end run hits the payroll run and the database, not the web front end. One database for everyone looks cheapest, but then a single customer can no longer be restored on its own; a database per customer on shared servers keeps that. SaaS providers often mix the models in this way: a silo where a contract or a heavy customer needs it, a pool for the many." to
        "Die meisten Server waren Minimum und Overhead: 40 Firmen mit je sieben Instanzen aus mindestens ein oder zwei Servern, dazu Load Balancer und Monitoring. Am meisten spart es, die kleinen Firmen zu poolen, weil sich ihre Spitzen verteilen. Eigene Instanzen bleiben nur dort, wo ein Qualitätsszenario sie verlangt: Der Vertrag verlangt die Daten von Bank und Krankenkasse auf eigenen Servern, nicht ihren ganzen Stack; der Monatsendlauf der großen Firma trifft Gehaltslauf und Datenbank, nicht das Web-Frontend. Eine Datenbank für alle sieht am billigsten aus, aber dann lässt sich eine einzelne Firma nicht mehr für sich zurücksetzen; eine Datenbank je Firma auf gemeinsamen Servern erhält das. SaaS-Anbieter mischen die Modelle oft so: ein Silo, wo ein Vertrag oder eine schwere Firma es verlangt, ein Pool für die vielen.",
    "Move onto the web shop's platform" to
        "Auf die Plattform des Webshops umziehen",
    "Move the analytics platform to Stockholm" to
        "Analyseplattform nach Stockholm umziehen",
    "Move the pages to the wiki" to
        "Die Seiten ins Wiki umziehen",
    "Move the test environments to the cloud, on demand" to
        "Testumgebungen in die Cloud, auf Abruf",
    "Move the users and data elsewhere, then switch it off – %@." to
        "Nutzende und Daten woandershin umziehen, dann abschalten: %@.",
    "Move to %@: %@." to
        "Nach %@ verlegen: %@.",
    "Move to a region with clean power (Stockholm)" to
        "In eine Region mit sauberem Strom umziehen (Stockholm)",
    "Move to new, more efficient servers" to
        "Auf neue, effizientere Server umziehen",
    "Move to the cloud, on demand" to
        "In die Cloud, auf Abruf",
    "Move to the office suite" to
        "In die Office-Suite umziehen",
    "Moved" to
        "Verlegt",
    "Moving applications from a public cloud back onto own hardware or into a colocation – mostly for costs, sometimes for control over data and hardware. The opposite way, into the cloud, is called cloud migration." to
        "Anwendungen aus einer Public Cloud zurück auf eigene Hardware oder in eine Colocation holen, meist wegen der Kosten, manchmal für die Kontrolle über Daten und Hardware. Der umgekehrte Weg, in die Cloud, heißt Cloud-Migration.",
    "Moving flexible work into the hours when the grid is cleanest. Together with Location Shifting – moving the work to a place with cleaner power – it is called Demand Shifting, part of the Green Software Foundation principle Carbon Awareness." to
        "Flexible Arbeit in die Stunden verschieben, in denen der Strom am saubersten ist. Zusammen mit Location Shifting (die Arbeit an einen Ort mit saubererem Strom verlegen) heißt das Demand Shifting, ein Teil des Prinzips Carbon Awareness der Green Software Foundation.",
    "Moving flexible work to the place where the electricity is cleanest. Together with Time Shifting it is called Demand Shifting – part of the Green Software Foundation principle Carbon Awareness. Its limits: moving the data, the latency to users and other systems, and where data may be stored." to
        "Flexible Arbeit an den Ort verschieben, an dem der Strom am saubersten ist. Zusammen mit Time Shifting heißt das Demand Shifting, ein Teil des Prinzips Carbon Awareness der Green Software Foundation. Seine Grenzen: das Verschieben der Daten, die Latenz zu den Nutzenden und anderen Systemen und wo Daten gespeichert werden dürfen.",
    "Must be current." to
        "Muss aktuell sein.",
    "Needs the order, the return rules and a friendly tone." to
        "Braucht die Bestellung, die Rückgaberegeln und einen freundlichen Ton.",
    "Network" to
        "Netz",
    "Network, t CO₂" to
        "Netz, t CO₂",
    "never" to
        "nie",
    "New forecast since %@" to
        "Neue Prognose seit %@",
    "New forecast since %@: the wind returns about a day later than forecast." to
        "Neue Prognose seit %@: Der Wind kommt etwa einen Tag später zurück als vorhergesagt.",
    "New hardware does more work per kilowatt-hour – a new server does the work of two old ones. But making a server emits CO₂ too, about 550 kg. Whether a new server pays off depends on the grid: where electricity is dirty, the energy it saves outweighs its making within weeks; where it is clean, hardly ever." to
        "Neue Hardware schafft mehr Arbeit pro Kilowattstunde: Ein neuer Server leistet so viel wie zwei alte. Aber auch die Herstellung eines Servers verursacht CO₂, etwa 550 kg. Ob sich ein neuer Server lohnt, hängt am Strommix: Wo der Strom schmutzig ist, wiegt die gesparte Energie seine Herstellung in Wochen auf; wo er sauber ist, kaum je.",
    "New offers twice a day; they must be there when the app is opened" to
        "Zweimal am Tag neue Angebote; sie müssen da sein, wenn die App geöffnet wird",
    "New rule" to
        "Neue Regel",
    "New servers arrive at the start of the next quarter. A new server does the work of two old ones; making it emits about 550 kg CO₂, booked over its six years. Old servers past six years begin to fail. The shop grows by 15 % a year." to
        "Neue Server kommen zu Beginn des nächsten Quartals. Ein neuer Server leistet so viel wie zwei alte; seine Herstellung verursacht etwa 550 kg CO₂, verteilt über seine sechs Jahre. Alte Server über sechs Jahre fallen nach und nach aus. Der Shop wächst um 15 % pro Jahr.",
    "new servers at €%@ each, %@ t CO₂ each to make" to
        "neue Server zu je %@ €, Herstellung je %@ t CO₂",
    "New servers in %@" to
        "Neue Server in %@",
    "New timetable data is online by 6:00 the next morning." to
        "Neue Fahrplandaten sind am nächsten Morgen um 6:00 online.",
    "Next year, with your measures" to
        "Nächstes Jahr, mit deinen Maßnahmen",
    "Night shift" to
        "Nachtschicht",
    "Nightly figures for the actuaries" to
        "Nächtliche Zahlen für die Aktuariate",
    "Nightly runs" to
        "Nachtläufe",
    "no" to
        "nein",
    "no AI" to
        "ohne KI",
    "no cache" to
        "kein Cache",
    "No cache (reference)" to
        "Kein Cache (Referenz)",
    "no cap" to
        "kein Cap",
    "no data from the supplier – spend-based" to
        "keine Daten vom Anbieter, daher ausgabenbasiert",
    "No deadline missed" to
        "Keine Frist verpasst",
    "No instance runs while nobody calls them; a call starts one (the first after a pause takes seconds)." to
        "Keine Instanz läuft, solange niemand sie aufruft; ein Aufruf startet eine (der erste nach einer Pause dauert Sekunden).",
    "No job" to
        "Kein Job",
    "No project yet: everything stays as it is." to
        "Noch kein Projekt: Alles bleibt, wie es ist.",
    "no remote cache" to
        "kein Remote-Cache",
    "No star because: %@" to
        "Kein Stern, weil: %@",
    "no test impact analysis" to
        "keine Test Impact Analysis",
    "No updates until the app is opened." to
        "Keine Updates, bis die App geöffnet wird.",
    "none" to
        "keiner",
    "Norway" to
        "Norwegen",
    "Not all green electricity is equally green. Certificates change the report, not the electricity. A wind farm delivers clean energy only while the wind blows – the work done in those hours is clean. 24/7 carbon-free energy covers every hour, but it costs more. Count in the hour, not on paper." to
        "Nicht jedes Grün ist gleich grün. Zertifikate ändern den Bericht, nicht den Strom. Ein Windpark liefert sauberen Strom nur, solange der Wind weht. Die Arbeit in diesen Stunden ist sauber. 24/7 CO₂-freier Strom deckt jede Stunde, aber er kostet. Für die Sterne zählt der Strom, der in derselben Stunde sauber erzeugt wird.",
    "Not applied yet – active: %@" to
        "Noch nicht übernommen; aktiv: %@",
    "not done" to
        "nicht fertig",
    "not enough free servers" to
        "nicht genug freie Server",
    "Not every question needs the largest model – some need no model at all. Choose for each kind of question who answers it, and keep the quality of the answers up. A GPU answers several questions almost as fast as one: batching shares the work, but every answer waits a little." to
        "Nicht jede Frage braucht das größte Modell, manche gar keins. Wähle für jede Art von Frage, wer sie beantwortet. Halte dabei die Qualität der Antworten hoch. Eine GPU beantwortet mehrere Fragen fast so schnell wie eine: Batching teilt die Arbeit, aber jede Antwort wartet ein wenig.",
    "not fresh enough: %@" to
        "nicht aktuell genug: %@",
    "not less CO₂ next year" to
        "nächstes Jahr nicht weniger CO₂",
    "not less CO₂ over three years" to
        "in drei Jahren nicht weniger CO₂",
    "not less CO₂ than the reference" to
        "nicht weniger CO₂ als die Referenz",
    "Not met in: %@" to
        "Nicht erfüllt bei: %@",
    "Not met: %@" to
        "Nicht erfüllt: %@",
    "not planned" to
        "nicht geplant",
    "nothing" to
        "nichts",
    "Nothing reaches the closed app." to
        "Nichts erreicht die geschlossene App.",
    "Nothing valuable or required by law eliminated" to
        "Nichts Wertvolles oder gesetzlich Nötiges eliminiert",
    "Now %@ of the original." to
        "Jetzt %@ des ursprünglichen Werts.",
    "O%@" to
        "B%@",
    "Occupancy for the control center and the monthly reports" to
        "Auslastung für die Leitstelle und die Monatsberichte",
    "of %lld servers on" to
        "von %lld Servern an",
    "of which embodied (kg)" to
        "davon Herstellung (kg)",
    "of which embodied (t)" to
        "davon Herstellung (t)",
    "Of which on phones" to
        "Davon Smartphones",
    "Off" to
        "Aus",
    "off" to
        "aus",
    "Off outside its hours of use" to
        "Außerhalb der Nutzungszeit aus",
    "Off outside its hours of use (on %@ of the time)" to
        "Außerhalb der Nutzungszeit aus (dann %@ der Zeit an)",
    "Offers" to
        "Angebote",
    "Offers that fit the customer's contracts" to
        "Angebote passend zu den Verträgen",
    "Office and collaboration" to
        "Office und Zusammenarbeit",
    "Old customer portal" to
        "Altes Kundenportal",
    "Old hardware" to
        "Altes Eisen",
    "Old intranet" to
        "Altes Intranet",
    "Old reporting system" to
        "Altes Reporting",
    "Old server" to
        "Alter Server",
    "Old servers failed" to
        "Ausgefallene alte Server",
    "Old systems still running after their migration: %@" to
        "Altsysteme, die nach der Migration weiterlaufen: %@",
    "Old test environments" to
        "Alte Testumgebungen",
    "Older than 90 days" to
        "Älter als 90 Tage",
    "on" to
        "an",
    "On average it uses %@ of its peak. An instance runs at most %@ busy, needs at least %lld servers for availability, and one more for its load balancer, monitoring and backups." to
        "Im Mittel braucht der Baustein %@ seiner Spitze. Eine Instanz läuft höchstens zu %@ ausgelastet, braucht für die Verfügbarkeit mindestens %lld Server und einen weiteren für Load Balancer, Monitoring und Backups.",
    "on click" to
        "auf Klick",
    "on demand (scale to zero)" to
        "auf Abruf (Scale to Zero)",
    "on demand per acceptance test" to
        "auf Abruf pro Abnahmetest",
    "On each card one measure: what it costs once and how much of the application's footprint it removes. Tick it to put it into the plan." to
        "Auf jeder Karte eine Maßnahme: was sie einmalig kostet und wie viel Prozent vom Fußabdruck der Anwendung sie wegnimmt. Mit einem Haken kommt sie in den Plan.",
    "on opening" to
        "beim Öffnen",
    "On own hardware it needs %lld servers for its peak; on average they are %@ busy." to
        "Auf eigener Hardware braucht sie %lld Server für ihre Spitze; im Mittel sind diese zu %@ ausgelastet.",
    "On the consultant's curve the certificates came first: 1,200 t for €40,000 – in the market-based report. In the grid they changed nothing. Two measures on the same servers do not add up: switching the test environments off at night and moving them to the cloud on demand work on the same 88 t a year, and the second saves only what the first leaves – and only after four quarters of migration. The same holds for moving the analytics platform and rightsizing it. Replacing 600 desktop PCs by laptops saves electricity every year, but manufacturing the laptops emits more CO₂ than they save in three years. A curve of single measures is a good start: it shows where a tonne is cheap. It needs a second look for overlaps, lead times and the CO₂ of new hardware." to
        "Auf der Kurve des Beratungshauses standen die Zertifikate ganz vorn: 1.200 t für 40.000 €, allerdings nur im marktbasierten Bericht. Im Netz änderten sie nichts. Zwei Maßnahmen an denselben Servern addieren sich nicht: Testumgebungen nachts abschalten und sie auf Abruf in die Cloud bringen wirken auf dieselben 88 t im Jahr. Die zweite spart nur, was die erste übrig lässt. Außerdem wirkt sie erst nach vier Quartalen Migration. Dasselbe gilt für den Umzug der Analyseplattform und ihr Rightsizing. 600 Desktop-PCs durch Laptops zu ersetzen spart jedes Jahr Strom, aber die Herstellung der Laptops verursacht mehr, als das in drei Jahren spart. Eine Kurve aus Einzelmaßnahmen ist ein guter Anfang: Sie zeigt, wo eine Tonne billig ist. Sie braucht einen zweiten Blick auf Überschneidungen, Laufzeiten und das CO₂ neuer Hardware.",
    "On the screen" to
        "Auf dem Bildschirm",
    "one analytics tag" to
        "ein Analytics-Tag",
    "One background refresh for all" to
        "Eine Hintergrundaktualisierung für alle",
    "One import script" to
        "Ein Importskript",
    "One model and one database for writing and reading. 4 servers, 3 TB." to
        "Ein Modell und eine Datenbank für Schreiben und Lesen. 4 Server, 3 TB.",
    "One model and one database; a change overwrites the old state. 3 servers, 2 TB." to
        "Ein Modell und eine Datenbank; eine Änderung überschreibt den alten Stand. 3 Server, 2 TB.",
    "One pattern for everything?" to
        "Ein Muster für alles?",
    "One per customer?" to
        "Für jede Firma eine Instanz?",
    "One pipeline run with these settings" to
        "Ein Pipeline-Lauf mit diesen Einstellungen",
    "One provider; it buys green certificates for all its regions." to
        "Ein Anbieter; er kauft für alle seine Regionen grüne Zertifikate.",
    "One quarter" to
        "Ein Quartal",
    "One replica per service: enough for testing functions, not for testing resilience." to
        "Eine Replika pro Service: genug, um Funktionen zu testen, nicht aber die Ausfallsicherheit.",
    "One server handles %lld load units (%lld,000 requests per 15 minutes). Above 85 %% utilization, requests get slow." to
        "Ein Server schafft %1\$lld Lasteinheiten (%2\$lld.000 Requests pro 15 Minuten). Über 85 %% Auslastung werden Requests langsam.",
    "One set of servers; after a failure it is repaired and restarted." to
        "Ein Satz Server; nach einer Störung wird er repariert und neu gestartet.",
    "One star unlocks %@." to
        "Ein Stern öffnet %@.",
    "One stream computes everything; for a correction it replays the stored log. 6 servers, 30 TB." to
        "Ein Stream berechnet alles; für eine Korrektur spielt er das gespeicherte Log erneut ab. 6 Server, 30 TB.",
    "Only autoscaling at 80 %" to
        "Nur Autoscaling bei 80 %",
    "Only the batch jobs in the greenest hours" to
        "Nur die Batch-Jobs in den grünsten Stunden",
    "Only the free data" to
        "Nur die kostenlosen Daten",
    "Only the other customers share; their databases on shared servers" to
        "Nur die übrigen Firmen teilen; ihre Datenbanken auf gemeinsamen Servern",
    "Only the training in the wind (cap 60 %)" to
        "Nur das Training im Wind (Cap 60 %)",
    "open %@" to
        "offen %@",
    "Operations" to
        "Betrieb",
    "Optimizing by gut feeling is a gamble: the team expects the most from the image resizing and from rewriting the checkout. Only a measurement can show whether that is true. Profiling costs a few story points and shows where the CPU time really goes – then you fix the hot spots first." to
        "Optimieren nach Bauchgefühl ist ein Glücksspiel: Das Team erwartet am meisten vom Bildskalieren und vom Neuschreiben des Checkouts. Ob das stimmt, zeigt nur eine Messung. Profiling kostet ein paar Story Points und zeigt, wofür die CPU-Zeit verbraucht wird. Dann behebst du zuerst die Hotspots.",
    "Order history" to
        "Bestellhistorie",
    "Order status and greetings without AI" to
        "Bestellstatus und Grüße ohne KI",
    "Order status and greetings without AI, batching 1 s" to
        "Status und Grüße ohne KI, Batching 1 s",
    "Order status without AI" to
        "Bestellstatus ohne KI",
    "Orders and invoices" to
        "Bestellungen und Rechnungen",
    "Other customers" to
        "Übrige Firmen",
    "Outfit advice" to
        "Stilberatung",
    "Outside" to
        "Außen",
    "Outside %@ °C, setpoint %lld °C" to
        "Außen %1\$@ °C, Sollwert %2\$lld °C",
    "outside air" to
        "Außenluft",
    "Outside temperature with the forecast and the setpoint; green: hours in which the outside air cools. Below it the load and capacity." to
        "Außentemperatur mit Vorhersage und Sollwert; grün: Stunden, in denen die Außenluft kühlt. Darunter Last und Kapazität.",
    "Outside temperature, °C – dashed: forecast; black: setpoint; green: the outside air cools" to
        "Außentemperatur, °C (gestrichelt: Vorhersage; schwarz: Sollwert; grün: die Außenluft kühlt)",
    "over budget" to
        "Budget überschritten",
    "own" to
        "eigen",
    "Own data center" to
        "Eigenes Rechenzentrum",
    "Own data center: how the meter's energy is split" to
        "Eigenes Rechenzentrum: wie die Energie des Zählers verteilt wird",
    "own DB" to
        "eigene DB",
    "Own server room" to
        "Eigener Serverraum",
    "Page" to
        "Seite",
    "Page weight per visit (MB)" to
        "Seitengewicht pro Besuch (MB)",
    "Pages" to
        "Seiten",
    "Pages of about 400 KB; most searches are typed only once." to
        "Seiten mit je etwa 400 KB; die meisten Suchen gibt es nur einmal.",
    "Pale: switching off the old system. Red line: old and new system both keep running." to
        "Blass: das Abschalten des Altsystems. Rote Linie: altes und neues System laufen beide weiter.",
    "Paris first" to
        "Erst Paris",
    "Payment" to
        "Zahlung",
    "Payments, refunds and chargebacks" to
        "Zahlungen, Erstattungen und Rückbuchungen",
    "Payroll" to
        "Gehaltsabrechnung",
    "Payroll run" to
        "Gehaltslauf",
    "peak %@" to
        "Spitze %@",
    "Peak load per customer, in fully busy servers:" to
        "Spitzenlast je Firma, in voll ausgelasteten Servern:",
    "Per answer, one question at a time" to
        "Pro Antwort, eine Frage nach der anderen",
    "Personnel files, leave, time sheets" to
        "Personalakten, Urlaub, Zeiterfassung",
    "Phones" to
        "Smartphones",
    "Phones, t CO₂" to
        "Smartphones, t CO₂",
    "Photos and all their sizes, of products no longer sold" to
        "Fotos in allen Größen von Produkten, die nicht mehr verkauft werden",
    "Picked up: %@ (%lld GB). Now click a host." to
        "Aufgenommen: %1\$@ (%2\$lld GB). Jetzt einen Host anklicken.",
    "Pipeline" to
        "Pipeline",
    "Pipes and Filters" to
        "Pipes and Filters",
    "Pipes and Filters as a batch" to
        "Pipes and Filters als Batch",
    "Pipes and Filters as services" to
        "Pipes and Filters als Services",
    "Placement" to
        "Platzierung",
    "Plan" to
        "Planen",
    "plan" to
        "Plan",
    "Plan again with the latest forecast" to
        "Mit neuester Prognose neu planen",
    "Plan carried out" to
        "Plan umgesetzt",
    "planned" to
        "geplant",
    "planned %@" to
        "geplant %@",
    "planned again with the latest forecast" to
        "mit der neuesten Prognose neu geplant",
    "Planned by the forecast (from scenario O3)" to
        "Nach Prognose geplant (ab Szenario B3)",
    "Planned with the forecast of %@." to
        "Geplant mit der Prognose von %@.",
    "Planned: %@" to
        "Geplant: %@",
    "Planning every job by hand does not scale. A rule does it for you: at a fixed hour, below a threshold, or into the greenest hours of the forecast. But the forecast is uncertain – ±25 % a day ahead in a wind grid – and a rule that waits for clean power may wait in vain. With a fixed hour or a threshold, the deadline safety makes sure that no job misses its deadline." to
        "Jeden Job von Hand zu planen, skaliert nicht. Eine Regel übernimmt das: zu einer festen Uhrzeit, unter einem Schwellwert oder in die saubersten Stunden der Prognose. Doch die Prognose ist unsicher (in einem Windnetz ±25 % einen Tag im Voraus). Eine Regel, die auf sauberen Strom wartet, wartet vielleicht vergeblich. Die Fristsicherung (bei fester Uhrzeit und Schwellwert) sorgt dafür, dass kein Job seine Frist verpasst.",
    "Plans made with the old forecast may now fall into dirty hours." to
        "Pläne nach der alten Prognose liegen jetzt vielleicht in schmutzigen Stunden.",
    "Plans with more stars than you have reached stay hidden until you find them." to
        "Pläne mit mehr Sternen, als du bisher erreicht hast, bleiben verborgen, bis du sie findest.",
    "Play again" to
        "Noch einmal",
    "plays by itself" to
        "spielt von selbst",
    "Plus and minus for the servers, and the current situation." to
        "Plus und Minus für die Server und die Lage gerade jetzt.",
    "Poland" to
        "Polen",
    "Policy database" to
        "Bestandsdatenbank",
    "Polling, Push, Streaming" to
        "Polling, Push, Streaming",
    "Pool: one database for all customers that share; each row carries the customer's tenant ID." to
        "Pool: eine Datenbank für alle Firmen, die sich teilen; jede Zeile enthält die Tenant-ID ihrer Firma.",
    "Pool: one instance for all customers that share; each request carries the customer's tenant ID." to
        "Pool: eine Instanz für alle Firmen, die sich teilen; jede Anfrage enthält die Tenant-ID ihrer Firma.",
    "poor" to
        "schlecht",
    "Portfolio" to
        "Portfolio",
    "positions %@" to
        "Positionen %@",
    "Positions and traffic up to date" to
        "Positionen und Verkehr aktuell",
    "Positions or traffic too old" to
        "Positionen oder Verkehr zu alt",
    "positions or traffic too old" to
        "Positionen oder Verkehr zu alt",
    "Power" to
        "Leistung",
    "Power cap" to
        "Power Cap",
    "Power of the data center (line) and clean energy from the contract in the same hour (green), kW" to
        "Leistung des Rechenzentrums (Linie) und sauberer Strom aus dem Vertrag in derselben Stunde (grün), kW",
    "Power, kW – blue: data center, amber: network, violet: visitors' devices" to
        "Leistung, kW (blau: Rechenzentrum, gelb: Netz, violett: Geräte der Besuchenden)",
    "Precompute the shipping costs" to
        "Versandkosten vorab berechnen",
    "Presentation, logic and one normalized database; each query computes its connections from the timetable tables. To answer within a second at the peak it needs 30 servers." to
        "Präsentation, Logik und eine normalisierte Datenbank; jede Anfrage berechnet ihre Verbindungen aus den Fahrplantabellen. Um in der Spitze innerhalb einer Sekunde zu antworten, braucht das 30 Server.",
    "Price calculation" to
        "Preisberechnung",
    "Prices change" to
        "Preise ändern sich",
    "Prices for new customers, without logging in" to
        "Preise für neue Kundschaft, ohne Anmeldung",
    "Privacy: accounts without a login for 3 years are deleted" to
        "Datenschutz: Konten ohne Anmeldung seit 3 Jahren werden gelöscht",
    "Product images" to
        "Produktbilder",
    "Product lists" to
        "Produktlisten",
    "Product lookup" to
        "Produktsuche",
    "Product video" to
        "Produktvideo",
    "Product video encoding" to
        "Encoding Produktvideos",
    "Profile the shop" to
        "Den Shop profilen",
    "Profiling first, then by the measurements" to
        "Erst Profiling, dann nach den Messwerten",
    "Progress: %@ · resumed %lld times" to
        "Fortschritt: %1\$@ · %2\$lld-mal fortgesetzt",
    "Projects" to
        "Projekte",
    "Projects – the team runs at most %lld at a time" to
        "Projekte (das Team schafft höchstens %lld gleichzeitig)",
    "Prospective customers calculate a price, without logging in." to
        "Interessierte berechnen einen Preis, ohne Anmeldung.",
    "provider's tool, market-based" to
        "Werkzeug des Anbieters, marktbasiert",
    "Publish/Subscribe" to
        "Publish/Subscribe",
    "Publish/Subscribe by line" to
        "Publish/Subscribe je Linie",
    "Publish/Subscribe to all" to
        "Publish/Subscribe an alle",
    "PUE %@" to
        "PUE %@",
    "PUE now" to
        "PUE jetzt",
    "push" to
        "Push",
    "Push where changes are rare, a stream where they are many, nothing in the background that nobody needs" to
        "Push bei seltenen Änderungen, ein Stream bei vielen, nichts im Hintergrund, was niemand braucht",
    "Put the architecture in place" to
        "Architektur umsetzen",
    "Put the solution into the task" to
        "Lösung in die Aufgabe übernehmen",
    "Q%lld/%lld" to
        "Q%1\$lld/%2\$lld",
    "Quality" to
        "Qualität",
    "Quality of the answers" to
        "Qualität der Antworten",
    "quality of the answers %@ (at least %@)" to
        "Qualität der Antworten %@ (mindestens %@)",
    "Quality of the answers at least 92 %, 95 % of the answers within 3 s and less CO₂ than the reference" to
        "Qualität der Antworten mindestens 92 %, 95 % der Antworten innerhalb von 3 s und weniger CO₂ als die Referenz",
    "Quality of the answers ≥ %@" to
        "Qualität der Antworten ≥ %@",
    "Quality scenario" to
        "Qualitätsszenario",
    "Quality scenarios" to
        "Qualitätsszenarien",
    "Quality scenarios met" to
        "Qualitätsszenarien erfüllt",
    "Quarter %lld, year %lld" to
        "Quartal %lld, Jahr %lld",
    "Queries during the day" to
        "Abfragen tagsüber",
    "Questions about a product" to
        "Fragen zu einem Produkt",
    "queue" to
        "Queue",
    "Quick wins first, the ERP tuned instead of migrated" to
        "Schnelle Erfolge zuerst, das ERP getunt statt migriert",
    "RAM in use" to
        "RAM belegt",
    "Rating" to
        "Bewertung",
    "Rating now" to
        "Bewertung jetzt",
    "Read from the core banking system." to
        "Aus dem Kernbankensystem gelesen.",
    "Reads prices and stock from the live database in Frankfurt while it runs – many thousands of small queries." to
        "Liest während des Laufs Preise und Bestände aus der Live-Datenbank in Frankfurt, viele tausend kleine Abfragen.",
    "Real footprint, location-based" to
        "Wahrer Fußabdruck, standortbasiert",
    "Really" to
        "Wirklich",
    "really %@ t" to
        "wirklich %@ t",
    "Really %@ t in three years" to
        "Wirklich %@ t in drei Jahren",
    "Really delete all stars?" to
        "Wirklich alle Sterne löschen?",
    "Really saved, location-based" to
        "Wirklich eingespart, standortbasiert",
    "Really start over?" to
        "Wirklich von vorn?",
    "Rebuild as a new shop" to
        "Als neuen Shop neu bauen",
    "Rebuild the remaining reports" to
        "Die übrigen Berichte neu bauen",
    "Recalculate from the usage data · %@" to
        "Aus den Nutzungsdaten nachrechnen · %@",
    "recalculated, location-based" to
        "nachgerechnet, standortbasiert",
    "Recommendation model" to
        "Empfehlungsmodell",
    "Recommendation model training" to
        "Training Empfehlungsmodell",
    "Recommendations" to
        "Empfehlungen",
    "Reference" to
        "Referenz",
    "Regulated customers" to
        "Regulierte Firmen",
    "Release on Friday at 14:00" to
        "Release am Freitag um 14:00",
    "Release on Friday with tested UI" to
        "Release am Freitag mit getesteter UI",
    "Release with tested UI" to
        "Release mit getesteter UI",
    "Released without UI tests" to
        "Release ohne UI-Tests",
    "released without UI tests" to
        "ohne UI-Tests freigegeben",
    "Remote build cache" to
        "Remote-Build-Cache",
    "remote cache" to
        "Remote-Cache",
    "Remove the plan" to
        "Plan entfernen",
    "Removes them from the cache at once (day 2, 18:00); the cache fills again. Without it, cached pages show the old prices until they expire." to
        "Entfernt sie sofort aus dem Cache (Tag 2, 18:00); der Cache füllt sich neu. Ohne das zeigen gecachte Seiten die alten Preise, bis sie ablaufen.",
    "Replace the 600 oldest desktop PCs by laptops" to
        "Die 600 ältesten Desktop-PCs durch Laptops ersetzen",
    "Report a claim" to
        "Schaden melden",
    "Reporting" to
        "Reporting",
    "Reports" to
        "Berichte",
    "Reports for actuaries" to
        "Berichte fürs Aktuariat",
    "Request/Reply" to
        "Request/Reply",
    "Required: while open %@, while closed %@." to
        "Gefordert: offen %@, geschlossen %@.",
    "Requirements" to
        "Anforderungen",
    "Requirements met" to
        "Erfüllte Anforderungen",
    "Reset progress" to
        "Fortschritt zurücksetzen",
    "Response" to
        "Antwort",
    "Response time" to
        "Antwortzeit",
    "Response time of the tracking" to
        "Antwortzeit des Trackings",
    "Response time of the tracking (ms)" to
        "Antwortzeit des Trackings (ms)",
    "Rest of the app" to
        "Rest der App",
    "Rest of the app, t CO₂" to
        "Rest der App, t CO₂",
    "REST with JSON" to
        "REST mit JSON",
    "Restore" to
        "Wiederherstellung",
    "Resumed after a pause" to
        "Nach Pause fortgesetzt",
    "Retention rule for the old videos" to
        "Aufbewahrungsregel für die alten Videos",
    "Retention rule: delete old videos" to
        "Aufbewahrungsregel: alte Videos löschen",
    "Returns and complaints" to
        "Rücksendungen und Reklamationen",
    "Reuse TLS sessions" to
        "TLS-Sessions wiederverwenden",
    "Rewrite the checkout in a compiled language" to
        "Checkout in einer kompilierten Sprache neu schreiben",
    "Rewrite the image service in a compiled language" to
        "Bild-Service in einer kompilierten Sprache neu schreiben",
    "Right now" to
        "Gerade jetzt",
    "Right-sized AI" to
        "KI nach Maß",
    "Rightsize the analytics cluster from 120 to 60 VMs" to
        "Rightsizing des Analyse-Clusters von 120 auf 60 VMs",
    "Rightsize the instances" to
        "Rightsizing der Instanzen",
    "Rightsizing and caching" to
        "Rightsizing und Caching",
    "rough" to
        "grob",
    "round trip from the plant %@ ms" to
        "Hin und zurück vom Werk %@ ms",
    "Route optimization" to
        "Routenoptimierung",
    "Route optimization as a service of its own" to
        "Routenoptimierung als eigener Service",
    "route optimization on its own" to
        "Routenoptimierung eigenständig",
    "Routes" to
        "Routen",
    "Rule" to
        "Regel",
    "rules broken: %lld" to
        "Regeln verletzt: %lld",
    "Run" to
        "Start",
    "Run a data center so that it serves its users reliably and emits as little CO₂ as possible – switch servers, shift work in time, cool wisely." to
        "Betreibe ein Rechenzentrum so, dass es alle, die es nutzen, zuverlässig bedient und möglichst wenig CO₂ ausstößt: Server schalten, Arbeit in der Zeit verschieben, klug kühlen.",
    "Run around the clock, used on workdays 9–17" to
        "Laufen rund um die Uhr, genutzt werktags 9–17 Uhr",
    "Running build and test infrastructure only when and as much as it is needed: build agents on demand with a shared cache, test impact analysis, expensive tests at clean times, test environments off when nobody uses them, fewer replicas outside production." to
        "Build- und Testinfrastruktur nur dann und nur so viel betreiben, wie gebraucht wird: Build-Agents auf Abruf mit gemeinsamem Cache, Test Impact Analysis, teure Tests zu sauberen Zeiten, Testumgebungen aus, wenn niemand sie nutzt, weniger Replikas außerhalb der Produktion.",
    "Running now" to
        "Läuft gerade",
    "Running now: %lld °C – “Apply” switches to the new setpoint." to
        "Läuft gerade: %lld °C. „Übernehmen“ stellt den neuen Sollwert ein.",
    "Running only as much capacity as the load needs. An idle server still draws power, so servers that are not needed are switched off. Green Software Foundation principle: energy efficiency." to
        "Nur so viel Kapazität betreiben, wie die Last braucht. Ein Server im Leerlauf zieht trotzdem Strom, deshalb werden nicht benötigte Server abgeschaltet. Prinzip der Green Software Foundation: Energy Efficiency.",
    "Running the work on as few machines as it needs, so the others can be switched off. Placing items of different sizes into as few bins as possible is called bin packing." to
        "Die Arbeit auf so wenigen Maschinen laufen lassen, wie sie braucht, damit die anderen abgeschaltet werden können. Dinge verschiedener Größe in möglichst wenige Behälter zu legen, heißt Bin Packing.",
    "Running: %@" to
        "Läuft: %@",
    "Runs around the clock; the plant books on it" to
        "Läuft rund um die Uhr; das Werk bucht darauf",
    "Runs only the unit and system tests a change can affect." to
        "Führt nur die Unit- und Systemtests aus, die eine Änderung betreffen kann.",
    "Records working hours, as the law requires" to
        "Erfasst die Arbeitszeiten, wie es das Gesetz verlangt",
    "Required by law" to
        "Gesetzlich vorgeschrieben",
    "runs until %@" to
        "läuft bis %@",
    "Saturday" to
        "Sa",
    "Scenario %@" to
        "Szenario %@",
    "Scenario %@: %@" to
        "Szenario %1\$@: %2\$@",
    "Scenario complete" to
        "Szenario geschafft",
    "SCI – Software Carbon Intensity (g CO₂ per 1,000 requests)" to
        "SCI (g CO₂ pro 1.000 Requests)",
    "Search" to
        "Suche",
    "Search index" to
        "Suchindex",
    "Search index, rebuilt every night" to
        "Suchindex, jede Nacht neu gebaut",
    "Search results" to
        "Suchergebnisse",
    "Seats and tickets – about as many changes as queries" to
        "Plätze und Tickets; etwa so viele Änderungen wie Abfragen",
    "security entries 1 year, the rest 30 days" to
        "Sicherheitseinträge 1 Jahr, der Rest 30 Tage",
    "See contracts" to
        "Verträge ansehen",
    "Senders publish messages to topics; receivers subscribe to the topics they need and get only those messages." to
        "Sender veröffentlichen Nachrichten zu Themen (Topics); Empfänger abonnieren nur die Themen, die sie brauchen. Andere Nachrichten bekommen sie nicht.",
    "server manufacturing is in the price" to
        "die Herstellung der Server steckt im Preis",
    "Server room" to
        "Serverraum",
    "serverless functions" to
        "Serverless-Funktionen",
    "Servers" to
        "Server",
    "Servers and load" to
        "Server und Auslastung",
    "Servers in use: %lld of %lld" to
        "Server in Benutzung: %1\$lld von %2\$lld",
    "Servers on" to
        "Laufende Server",
    "Servers on (average)" to
        "Server an (Mittel)",
    "Servers on – blue: build agents, light blue: test environments; violet: UI tests at night" to
        "Laufende Server (blau: Build-Agents, hellblau: Testumgebungen; violett: UI-Tests in der Nacht)",
    "Servers working" to
        "Server in Betrieb",
    "Servers, t CO₂" to
        "Server, t CO₂",
    "Services" to
        "Services",
    "Services at work" to
        "Services arbeiten",
    "Sessions and encryption" to
        "Sessions und Verschlüsselung",
    "Setpoint" to
        "Sollwert",
    "Settings with more stars than you have reached stay hidden until you find them." to
        "Einstellungen mit mehr Sternen, als du bisher erreicht hast, bleiben verborgen, bis du sie findest.",
    "share by CPU time" to
        "Anteil nach CPU-Zeit",
    "share by number of servers" to
        "Anteil nach Serverzahl",
    "shared" to
        "gemeinsam",
    "Shared blocks warm, the database cold behind a queue, circuit breaker" to
        "Gemeinsame Bausteine warm, die Datenbank kalt hinter einer Queue, Circuit Breaker",
    "Shared wherever no quality scenario forbids it; the others' databases on shared servers" to
        "Gemeinsam, wo kein Qualitätsszenario dagegen spricht; die Datenbanken der übrigen Firmen auf gemeinsamen Servern",
    "Shop assistant" to
        "Shop-Assistent",
    "Shop assistant, kW – colors: the kinds of question as in the panel; grey: GPU servers idle; dashed: expected with the rules now" to
        "Shop-Assistent, kW (Farben: die Arten von Fragen wie im Panel; grau: GPU-Server im Leerlauf; gestrichelt: erwartet mit den aktuellen Regeln)",
    "Shop front end" to
        "Shop-Frontend",
    "Shorter retention, cold storage class" to
        "Kürzere Aufbewahrung, kalte Speicherklasse",
    "Show the solution" to
        "Lösung zeigen",
    "Silo: each customer of the group has an instance of its own, with its own servers." to
        "Silo: Jede Firma der Gruppe hat eine eigene Instanz mit eigenen Servern.",
    "Single, restarted" to
        "Einzeln, mit Neustart",
    "Situation" to
        "Ausgangslage",
    "Six applications run with a cloud provider in Frankfurt. The CFO wants the IT costs at least a fifth lower over the next three years and asks whether some of them should leave the cloud – for a colocation in Stuttgart or the company's own server room, which still has six free servers, three years old. The board asks: and the CO₂? In the sustainability report the cloud stands at zero: it is counted market-based, with the provider's green-power certificates. Counted for the stars is location-based, with the making of the servers." to
        "Sechs Anwendungen laufen bei einem Cloud-Anbieter in Frankfurt. Die Finanzleitung will die IT-Kosten in den nächsten drei Jahren um mindestens ein Fünftel senken und fragt, ob einige davon aus der Cloud sollen, etwa in eine Colocation in Stuttgart oder in den eigenen Serverraum, in dem noch sechs freie Server stehen, drei Jahre alt. Der Vorstand fragt: Und das CO₂? Im Nachhaltigkeitsbericht steht die Cloud bei null: Gezählt wird dort marktbasiert, mit den Grünstromzertifikaten des Anbieters. Für die Sterne zählt standortbasiert, mit der Herstellung der Server.",
    "Six changes an order; \"The courier is at the door\" must reach the closed app too" to
        "Sechs Änderungen je Bestellung; „Der Kurier steht vor der Tür“ muss auch die geschlossene App erreichen",
    "six tracking tags" to
        "sechs Tracking-Tags",
    "Size, material, care – the answer is in the product data." to
        "Größe, Material, Pflege: Die Antwort steht in den Produktdaten.",
    "sizes for the screen" to
        "Größen passend zum Bildschirm",
    "SLA %@ (at least %@)" to
        "SLA %@ (mindestens %@)",
    "SLA (lowest site)" to
        "SLA (schwächster Standort)",
    "SLA at least %@ and less CO₂ than the reference" to
        "SLA mindestens %@ und weniger CO₂ als die Referenz",
    "SLA at least %@ and less CO₂ than the reference operator, who leaves every server on" to
        "SLA mindestens %@ und weniger CO₂ als der Referenzbetreiber, der alle Server laufen lässt",
    "SLA at least 99 % and less CO₂ than the reference" to
        "SLA mindestens 99 % und weniger CO₂ als die Referenz",
    "SLA at least 99 % at each site and less CO₂ than the reference" to
        "SLA mindestens 99 % an jedem Standort und weniger CO₂ als die Referenz",
    "SLA at least 99 %, at most 0.5 ‰ stale answers and less CO₂ than the reference" to
        "SLA mindestens 99 %, höchstens 0,5 ‰ veraltete Antworten und weniger CO₂ als die Referenz",
    "SLA at least 99 %, every job by its deadline, electricity cost at most 10 % above the reference and less CO₂ than the reference, counted in the hour" to
        "SLA mindestens 99 %, jeder Job bis zu seiner Frist, Stromkosten höchstens 10 % über der Referenz und weniger CO₂ als die Referenz, in der Stunde gezählt",
    "SLA at least 99 %, every job by its deadline, the training done and less CO₂ than the reference" to
        "SLA mindestens 99 %, jeder Job bis zu seiner Frist, das Training fertig und weniger CO₂ als die Referenz",
    "SLA at least 99 %, viewers' rating at least 93 % and less CO₂ than the reference" to
        "SLA mindestens 99 %, Bewertung des Publikums mindestens 93 % und weniger CO₂ als die Referenz",
    "SLA ≥ %@ at each site" to
        "SLA ≥ %@ an jedem Standort",
    "small" to
        "klein",
    "Small model" to
        "Kleines Modell",
    "Small model for everything" to
        "Kleines Modell für alles",
    "Smaller model, trained once a week" to
        "Kleineres Modell, einmal pro Woche trainiert",
    "Smaller recommendation model, trained once a week" to
        "Kleineres Empfehlungsmodell, einmal pro Woche trainiert",
    "Smaller servers" to
        "Kleinere Server",
    "So far %@ t CO₂" to
        "Bisher %@ t CO₂",
    "Software for many customers can give each customer its own instance, share the database servers but not the databases, or share everything and tell the customers apart by a tenant ID. Shared instances need fewer servers: each instance has a minimum and some overhead, and the peaks of many customers rarely come together. The architecture team has written down three quality scenarios with the customers." to
        "Software für viele Firmen kann jeder Firma eine eigene Instanz geben, die Datenbankserver teilen, aber nicht die Datenbanken, oder alles teilen und die Firmen an einer Tenant-ID unterscheiden. Gemeinsame Instanzen brauchen weniger Server: Jede Instanz hat ein Minimum und etwas Overhead. Außerdem kommen die Spitzen vieler Firmen selten zusammen. Das Architekturteam hat mit der Kundschaft drei Qualitätsszenarien aufgeschrieben.",
    "Solar panels on the data center's roof" to
        "Photovoltaik auf dem Dach des Rechenzentrums",
    "Solution: %@" to
        "Lösung: %@",
    "Sources" to
        "Quellen",
    "Sources of data" to
        "Datenquellen",
    "Spain" to
        "Spanien",
    "spend-based" to
        "ausgabenbasiert",
    "Spent (€)" to
        "Ausgegeben (€)",
    "Spent on data (€)" to
        "Ausgegeben für Daten (€)",
    "Spent on measures (€)" to
        "Ausgegeben für Maßnahmen (€)",
    "Spread over all hosts (reference)" to
        "Auf alle Hosts verteilt (Referenz)",
    "Spring" to
        "Frühling",
    "Sprint %lld" to
        "Sprint %lld",
    "Sprint %lld is running." to
        "Sprint %lld läuft.",
    "Sprint %lld of %lld" to
        "Sprint %1\$lld von %2\$lld",
    "Sprint %lld: %@" to
        "Sprint %lld: %@",
    "Sprint %lld: plan it now – the game is paused." to
        "Sprint %lld: Jetzt planen, das Spiel ist pausiert.",
    "Sprint planning: the CPU work of a day by part with its complexity, the backlog with what each item saves today, your story points. Below it: the current situation." to
        "Sprint-Planung: die CPU-Arbeit eines Tages nach Teilen mit ihrer Komplexität, der Backlog mit dem, was jeder Punkt heute spart, deine Story Points. Darunter die Lage gerade jetzt.",
    "Sprint planning: where the CPU time per request goes (once measured), the backlog with the team's estimates, your story points. Below it: the current situation." to
        "Sprint-Planung: wohin die CPU-Zeit pro Request geht (sobald gemessen), der Backlog mit den Schätzungen des Teams, deine Story Points. Darunter die Lage gerade jetzt.",
    "SSD storage, three copies: read at once. About %@ kg CO₂ per TB and year – the power and the manufacturing of the SSDs." to
        "SSD-Speicher, drei Kopien: sofort lesbar. Etwa %@ kg CO₂ je TB und Jahr für Strom und Herstellung der SSDs.",
    "stale answers %@ (at most %@)" to
        "veraltete Antworten %@ (höchstens %@)",
    "Stale answers (‰)" to
        "Veraltete Antworten (‰)",
    "Stale answers: %@" to
        "Veraltete Antworten: %@",
    "Stale answers: %@ (at most %@)" to
        "Veraltete Antworten: %1\$@ (höchstens %2\$@)",
    "Standard software, kept up to date" to
        "Standardsoftware, aktuell gehalten",
    "start by %@" to
        "spätestens %@",
    "Start now" to
        "Jetzt starten",
    "Start over" to
        "Von vorn",
    "Start sprint" to
        "Sprint starten",
    "Start where a tonne is cheapest – that is what the curve is for. But the curve was made one measure at a time, from each measure's saving in a year once it works. Check what that leaves out before you follow it." to
        "Fang dort an, wo eine Tonne am billigsten ist. Dafür ist die Kurve da. Aber die Kurve entstand Maßnahme für Maßnahme, aus der Einsparung eines Jahres, sobald die Maßnahme wirkt. Prüf, was dabei fehlt, bevor du ihr folgst.",
    "Steady load to the colocation, the rest to Stockholm, tests off at night" to
        "Gleichmäßige Last in die Colocation, der Rest nach Stockholm, Tests nachts aus",
    "Stockholm" to
        "Stockholm",
    "Storage tiers" to
        "Speicherklassen",
    "Storage, grows steadily" to
        "Speicher, wächst stetig",
    "Storage, TB" to
        "Speicher, TB",
    "Stored" to
        "Gespeichert",
    "Stored data costs CO₂ every year it is kept: the power of the storage with its copies and the manufacturing of the media. In the three storage tiers, a terabyte costs very different amounts and can be read at very different speeds. Each kind of data has its own requirements – from the law, from privacy, from the departments; some set a minimum, one sets a maximum." to
        "Gespeicherte Daten kosten in jedem Jahr CO₂, in dem sie liegen: den Strom des Speichers mit seinen Kopien und die Herstellung der Medien. Die drei Speicherklassen unterscheiden sich um ein Mehrfaches darin, was ein Terabyte kostet und wie schnell es sich lesen lässt. Jede Datenart hat eigene Anforderungen (aus dem Gesetz, vom Datenschutz, aus den Fachbereichen); manche setzen ein Minimum, eine setzt ein Maximum.",
    "Stores the result instead of recomputing it every 15 minutes; costs storage." to
        "Speichert das Ergebnis, statt es alle 15 Minuten neu zu berechnen; kostet Speicher.",
    "Storing every change as an event instead of overwriting the state; the state at any moment is replayed from the events." to
        "Jede Änderung als Event speichern, statt den Stand zu überschreiben; der Stand zu jedem Zeitpunkt wird aus den Events wieder abgespielt.",
    "stream" to
        "Stream",
    "Stuttgart: the meter shows %@ MWh a year, cooling included; the grid's average %lld g/kWh." to
        "Stuttgart: Der Zähler zeigt %@ MWh im Jahr, Kühlung eingeschlossen; das Netz im Mittel %lld g/kWh.",
    "Subsystem" to
        "Teilsystem",
    "Summer" to
        "Sommer",
    "Sunday" to
        "So",
    "supplier's data" to
        "Daten des Anbieters",
    "Support chat" to
        "Support-Chat",
    "Switch off at night" to
        "Nachts abschalten",
    "Switch off at night and at weekends" to
        "Nachts und am Wochenende abschalten",
    "Switch the test environments off at night and at weekends" to
        "Testumgebungen nachts und am Wochenende abschalten",
    "Switch to %lld servers at the start." to
        "Schalte zu Beginn auf %lld Server.",
    "Switching servers off saves energy, not hardware: the embodied emissions stay the same." to
        "Abschalten spart Strom, aber keine Hardware: Die Herstellungsemissionen bleiben gleich.",
    "synchronous calls" to
        "synchrone Aufrufe",
    "System tests" to
        "Systemtests",
    "t CO₂" to
        "t CO₂",
    "Takes effect at once. Switched-off servers stop immediately; switched-on servers boot for 30 minutes." to
        "Wirkt sofort. Abgeschaltete Server stoppen sofort, eingeschaltete starten 30 Minuten lang.",
    "Takes the reports of damage" to
        "Nimmt die Schadenmeldungen an",
    "Target utilization" to
        "Zielauslastung",
    "Target utilization: %@" to
        "Zielauslastung: %@",
    "Tariff calculator" to
        "Tarifrechner",
    "team: −%@" to
        "Team: −%@",
    "technical condition: poor → good" to
        "technischer Zustand: schlecht → gut",
    "Technical term" to
        "Fachbegriff",
    "Templates, framework and the rest" to
        "Templates, Framework und der Rest",
    "Tenancy models" to
        "Mandantenmodelle",
    "Tenant" to
        "Tenant",
    "Test environments" to
        "Testumgebungen",
    "Test impact analysis" to
        "Test Impact Analysis",
    "test impact analysis" to
        "Test Impact Analysis",
    "Testers and business analysts work on weekdays from 8:00 to 18:00." to
        "Test und Fachbereich arbeiten werktags von 8 bis 18 Uhr.",
    "The app asks every %lld seconds whether anything has changed – also when nothing has." to
        "Die App fragt alle %lld Sekunden, ob sich etwas geändert hat, auch wenn es nichts Neues gibt.",
    "The app asks, and the server holds back the answer until something changes or a minute is over; then the app asks again." to
        "Die App stellt eine Anfrage. Der Server hält die Antwort zurück, bis sich etwas ändert oder eine Minute vorbei ist; dann fragt die App neu.",
    "The app loads the data once, when it is opened." to
        "Die App lädt die Daten einmal, wenn sie geöffnet wird.",
    "The app sends the version it has (ETag); if nothing has changed, the answer is a short \"304 Not Modified\" instead of the full data." to
        "Die App schickt die Version mit, die sie hat (ETag); hat sich nichts geändert, ist die Antwort ein kurzes „304 Not Modified“ statt der ganzen Daten.",
    "The applications by business value and technical condition – the size of a bubble is its CO₂ a year; click one to decide" to
        "Die Anwendungen nach Geschäftswert und technischem Zustand; die Größe einer Blase ist ihr CO₂ im Jahr; klick eine an, um zu entscheiden",
    "The apps ask every 10 seconds whether something has changed. 12 servers; the phones and the network about 30 t CO₂ a year." to
        "Die Apps fragen alle 10 Sekunden, ob sich etwas geändert hat. 12 Server; Smartphones und Netz etwa 30 t CO₂ im Jahr.",
    "The architecture" to
        "Die Architektur",
    "The architecture: a diagram of the services and their calls as your settings would build them, how the system is split, the communication between the services and how long the providers' answers are reused. Below it the values measured with the settings running now." to
        "Die Architektur: ein Diagramm der Services und ihrer Aufrufe, wie deine Einstellungen sie bauen würden, der Schnitt, die Kommunikation zwischen den Services und wie lange die Antworten der Anbieter wiederverwendet werden. Darunter die Messwerte mit den laufenden Einstellungen.",
    "The bank and the health insurer: their personnel data – the database and the documents – on servers of their own." to
        "Bank und Krankenkasse: ihre Personaldaten (Datenbank und Dokumente) auf eigenen Servern.",
    "The batch rule: choose one, set it and apply it. Below it the jobs with their deadlines and what the rule has planned for them." to
        "Die Batch-Regel: wählen, einstellen, übernehmen. Darunter die Jobs mit ihren Fristen und was die Regel für sie geplant hat.",
    "The best plan within the budget" to
        "Der beste Plan im Budget",
    "The biggest saving today first" to
        "Die größte Einsparung von heute zuerst",
    "The board wants a green data center. In the report, contracted green energy counts as zero; for the stars, only clean energy that is there in the same hour counts. The cost of electricity may rise by at most %@." to
        "Der Vorstand will ein grünes Rechenzentrum. Im Bericht zählt vertraglich grüner Strom als null; für die Sterne zählt nur sauberer Strom, der in derselben Stunde da ist. Die Stromkosten dürfen um höchstens %@ steigen.",
    "The building blocks and who calls whom, coloured by their tactic. Click a block to select it." to
        "Die Bausteine und wer wen aufruft, eingefärbt nach ihrer Taktik. Klick auf einen Baustein, um ihn auszuwählen.",
    "The capacity rule: all on, a fixed number, or autoscaling with a target utilization and, if you want, a minimum for a time window. Choose, set, apply. Below it: the current situation." to
        "Die Kapazitätsregel: alle an, eine feste Anzahl oder Autoscaling mit Zielauslastung und auf Wunsch einem Minimum für ein Zeitfenster. Wählen, einstellen, übernehmen. Darunter die Lage gerade jetzt.",
    "The carbon intensity with the forecast, and below it one row per job – light: the time between arrival and deadline, outlined: planned, filled: running or done." to
        "Die CO₂-Intensität mit Prognose und darunter eine Zeile pro Job (hell: die Zeit zwischen Ankunft und Frist, umrandet: geplant, gefüllt: läuft oder fertig).",
    "The CIO wants to know where the IT's CO₂ comes from – and to cut it by a quarter next year. Eighteen applications: six in the company's own data center in Stuttgart, six with a cloud provider in Frankfurt, six as SaaS. These are free: the data center's meter, the servers in the CMDB, the cloud provider's carbon tool and the invoices. Better data costs money – from the same budget of €150,000 that must also pay for the measures. Counted is location-based: with the average of the grid where the electricity is used. Market-based would count the contracts and certificates bought instead." to
        "Die IT-Leitung will wissen, woher das CO₂ der IT kommt. Im nächsten Jahr will sie es um ein Viertel senken. Achtzehn Anwendungen: sechs im eigenen Rechenzentrum in Stuttgart, sechs bei einem Cloud-Anbieter in Frankfurt, sechs als SaaS. Kostenlos sind der Zähler des Rechenzentrums und die Server in der CMDB, das CO₂-Werkzeug des Cloud-Anbieters und die Rechnungen. Bessere Daten kosten Geld aus demselben Budget von 150.000 €, aus dem auch die Maßnahmen bezahlt werden. Gezählt wird standortbasiert: mit dem Mittel des Netzes, in dem der Strom verbraucht wird. Marktbasiert würden stattdessen die gekauften Verträge und Zertifikate zählen.",
    "The cleanest energy is the energy not used. 4K needs four times the work of HD – and on a phone screen nobody sees the difference. Demand shaping goes one step further: while the grid is dirty, the service lowers the quality a little, as far as the viewers accept it. Their rating is the limit." to
        "Die sauberste Energie ist die, die nicht verbraucht wird. 4K braucht viermal so viel Arbeit wie HD. Auf einem Smartphone sieht niemand den Unterschied. Demand Shaping geht einen Schritt weiter: Solange der Strom schmutzig ist, senkt der Dienst die Qualität ein wenig, so weit das Publikum es akzeptiert. Ihre Bewertung ist die Grenze.",
    "The company runs two data centers, in Warsaw and in Paris, with the same hardware: 24 servers each, bought four years ago. The web shop grows by 15 % a year, at both sites alike. Every year finance approves four new servers for both sites together, and every year the manufacturers bring out a generation that needs less power. From year 3 the old servers are past their six-year life and begin to fail." to
        "Das Unternehmen betreibt zwei Rechenzentren, in Warschau und in Paris, mit derselben Hardware: je 24 Server, vor vier Jahren gekauft. Der Webshop wächst um 15 % pro Jahr, an beiden Standorten gleich. Jedes Jahr gibt die Finanzabteilung vier neue Server für beide Standorte zusammen frei. Jedes Jahr bringen die Hersteller eine Generation, die weniger Strom braucht. Ab dem dritten Jahr sind die alten Server über ihre sechs Jahre hinaus und fallen aus.",
    "The consultant's curve: cost per tonne avoided (height) and tonnes over three years (width), from each measure's saving a year" to
        "Die Kurve des Beratungshauses: Kosten je vermiedener Tonne (Höhe) und Tonnen über drei Jahre (Breite), aus der Einsparung jeder Maßnahme pro Jahr",
    "The consultant's curve: each bar a measure – its width the CO₂ it saves in three years, its height the cost of a tonne. Click a bar to put the measure into the plan." to
        "Die Kurve des Beratungshauses: jeder Balken eine Maßnahme (seine Breite das CO₂, das sie in drei Jahren spart, seine Höhe die Kosten einer Tonne). Ein Klick auf einen Balken nimmt die Maßnahme in den Plan.",
    "The control center sees the occupancy of the lines within a minute." to
        "Die Leitstelle sieht die Auslastung der Linien innerhalb einer Minute.",
    "The cooling keeps the air at the server inlets at the setpoint. Outside air cools for free when it is at least 6 °C cooler than the setpoint. When it is warmer, the chiller helps; from 1 °C below the setpoint it does all the work. The hotter it is outside, the more power it needs. A warmer setpoint saves chiller power, but above 25 °C the server fans speed up." to
        "Die Kühlung hält die Luft am Servereinlass auf dem Sollwert. Außenluft kühlt kostenlos, wenn sie mindestens 6 °C kühler ist als der Sollwert. Bei wärmerer Außenluft läuft die Kältemaschine mit. Ab 1 °C unter dem Sollwert kühlt nur noch die Kältemaschine. Je heißer es draußen ist, desto mehr Strom braucht sie. Ein wärmerer Sollwert spart Strom für die Kältemaschine, aber über 25 °C drehen die Lüfter der Server hoch.",
    "The core of the company, on an old platform" to
        "Der Kern des Unternehmens, auf einer alten Plattform",
    "The CPU hours each application used, from the monitoring. %@." to
        "Die CPU-Stunden jeder Anwendung, aus dem Monitoring. %@.",
    "The data center: 40 CPU servers for the shop and the batch jobs (at most 16 for batch), 4 GPU servers for the training – blue: web requests, amber: batch jobs, violet: training." to
        "Die Halle: 40 CPU-Server für den Shop und die Batch-Jobs (höchstens 16 für Batch), 4 GPU-Server für das Training. Blau sind Web-Requests, gelb Batch-Jobs, violett das Training.",
    "The data center: the first racks hold the build agents, the others the test environments; the blue bar shows how busy an agent is." to
        "Die Halle: In den ersten Racks stehen die Build-Agents, in den anderen die Testumgebungen; der blaue Balken zeigt, wie beschäftigt ein Agent ist.",
    "The data center: the servers the services run on; the blue bar shows how busy they are." to
        "Die Halle: die Server, auf denen die Services laufen; der blaue Balken zeigt, wie ausgelastet sie sind.",
    "The data center: the shop's servers and, in the extra rack, the GPU servers for the models (violet: running)." to
        "Die Halle: die Server des Shops und im zusätzlichen Rack die GPU-Server für die Modelle (violett: laufen).",
    "The data center: the shop's servers; the blue bar shows how busy a server is." to
        "Die Halle: die Server des Shops; der blaue Balken zeigt, wie ausgelastet ein Server ist.",
    "The day is running: the placement is fixed." to
        "Der Tag läuft: Die Verteilung steht fest.",
    "The debriefs cite these sources with marks in square brackets, for example [S27]. The numbers follow the full list in the project's concept, so not every number appears here." to
        "Die Auflösungen zitieren diese Quellen mit Marken in eckigen Klammern, zum Beispiel [S27]. Die Nummern folgen der vollständigen Liste im Konzept des Projekts, deshalb fehlen hier manche.",
    "The emissions of making, shipping and disposing of hardware, as opposed to those of the electricity it uses. In the SCI they are spread over the hardware's life; in a clean grid they can be the larger part. Hardware efficiency means using hardware long and well – and replacing it where the energy saved outweighs them." to
        "Die Emissionen von Herstellung, Transport und Entsorgung der Hardware, im Gegensatz zu denen des Stroms, den sie verbraucht. In der SCI werden sie über die Lebensdauer der Hardware verteilt; in einem sauberen Strommix können sie der größere Teil sein. Hardware-Effizienz heißt: Hardware lange und gut nutzen und sie dort ersetzen, wo die gesparte Energie sie aufwiegt.",
    "The figures are computed every night. 3 servers." to
        "Die Zahlen werden jede Nacht berechnet. 3 Server.",
    "The five kinds of update: how each reaches the app while it is open and while it is closed, and how fresh it is then. Click a way to choose it." to
        "Die fünf Arten von Updates: wie jede die App bei offener und bei geschlossener App erreicht und wie aktuell sie dann ist. Klick auf einen Weg, um ihn zu wählen.",
    "The five quality scenarios: the downtime each may have in a year and the downtime to expect with your architecture." to
        "Die fünf Qualitätsszenarien: die erlaubte Ausfallzeit im Jahr und die mit deiner Architektur zu erwartende Ausfallzeit.",
    "The free data got the footprint wrong in three ways. The cloud provider's tool counted its certificates: the cloud looked almost clean, and the analytics platform – the largest single emitter – looked like nothing; moving it to a clean region removed more CO₂ than any other measure. Splitting the data center's energy by servers made the 24 small intranet servers look big; splitting it by CPU time made the test environments look tiny – but idle servers draw power too, and switching them off at night saved a lot. The invoices made the CRM look large because it is expensive; video conferencing and the old videos in the file sharing are cheap and large. Better data paid off where it changed a decision, and not where it did not. Real portfolios have the same three paths; the GHG Protocol asks for Scope 2 both location-based and market-based." to
        "Die kostenlosen Daten lagen auf drei Arten daneben. Das Werkzeug des Cloud-Anbieters rechnete seine Zertifikate ein: Die Cloud sah fast sauber aus. Die Analyseplattform, der größte einzelne Verursacher, fiel gar nicht auf; der Umzug in eine saubere Region nahm mehr CO₂ weg als jede andere Maßnahme. Die Energie des Rechenzentrums nach Servern verteilt ließ die 24 kleinen Intranet-Server groß aussehen; nach CPU-Zeit verteilt sahen die Testumgebungen winzig aus. Aber auch Server im Leerlauf ziehen Strom. Sie nachts abzuschalten sparte viel. Die Rechnungen ließen das CRM groß aussehen, weil es teuer ist; Videokonferenzen und die alten Videos in der Dateiablage sind billig und groß. Bessere Daten lohnten sich nur dort, wo sie eine Entscheidung änderten. Echte Portfolios haben dieselben drei Pfade; das GHG Protocol verlangt Scope 2 sowohl standortbasiert als auch marktbasiert.",
    "The game needs the width: the hall, the controls and the timeline sit side by side. Hold your phone sideways." to
        "Das Spiel braucht die Breite: Halle, Steuerung und Zeitleiste stehen nebeneinander. Halte dein Telefon quer.",
    "The game pauses at the start of every year. You can pause any time and buy; the servers arrive at the start of the next quarter." to
        "Das Spiel hält zu Beginn jedes Jahres an. Du kannst jederzeit anhalten und kaufen; die Server kommen zu Beginn des nächsten Quartals.",
    "The game starts paused and pauses at the start of every sprint. Clock and speed – pause, 1×, 4×, 16× – and below it your goals." to
        "Das Spiel beginnt pausiert und hält zu Beginn jedes Sprints an. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele.",
    "The game starts paused and pauses at the start of every sprint. Clock and speed – pause, 1×, 4×, 16×, 64× – and below it your goals." to
        "Das Spiel beginnt pausiert und hält zu Beginn jedes Sprints an. Uhr und Tempo (Pause, 1×, 4×, 16×, 64×), darunter deine Ziele.",
    "The game starts paused and pauses at the start of every year. Pause and run – a quarter takes two seconds. Below them your goals: the SLA counts at each site." to
        "Das Spiel beginnt pausiert und hält zu Beginn jedes Jahres an. Pause und Start; ein Quartal dauert zwei Sekunden. Darunter deine Ziele: Die SLA zählt an jedem Standort.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16× – and below it your goals." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16× – and below it your goals. On the right: the current PUE." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele. Rechts die PUE gerade jetzt.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16× – and below it your goals. The game also pauses when a job must start within the hour." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele. Das Spiel hält auch an, wenn ein Job innerhalb der nächsten Stunde starten muss.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16× – and below it your goals: every job on time, customer data in Germany and less CO₂." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele: jeder Job pünktlich, Kundendaten in Deutschland und weniger CO₂.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16× – and below it your goals: LCP at most 2.5 s and less CO₂." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele: LCP höchstens 2,5 s und weniger CO₂.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16× – and below it your goals: the quality of the answers, answers in time and less CO₂." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele: die Qualität der Antworten, Antworten in der Zeit und weniger CO₂.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16× – and below it your goals: the tracking within 250 ms on average, data up to date and less CO₂." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele: das Tracking im Mittel innerhalb von 250 ms, aktuelle Daten und weniger CO₂.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16× – and below it your goals: the training done by the deadline, and less CO₂." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele: das Training bis zur Frist fertig und weniger CO₂.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16× – and below it your goals: the viewers' rating and less CO₂." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×), darunter deine Ziele: die Bewertung des Publikums und weniger CO₂.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16×, 64× – and below it your goals: feedback within 20 minutes, a tested release and less CO₂." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×, 64×), darunter deine Ziele: Rückmeldung innerhalb von 20 Minuten, ein getestetes Release und weniger CO₂.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16×, 64× – and below it your goals: SLA, deadlines, electricity cost and less CO₂, counted in the hour." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×, 64×), darunter deine Ziele: SLA, Fristen, Stromkosten und weniger CO₂, in der Stunde gezählt.",
    "The game starts paused. Clock and speed – pause, 1×, 4×, 16×, 64× – and below it your goals: SLA, every deadline, the training done and less CO₂." to
        "Das Spiel beginnt pausiert. Uhr und Tempo (Pause, 1×, 4×, 16×, 64×), darunter deine Ziele: SLA, jede Frist, das Training fertig und weniger CO₂.",
    "The GPU servers wait up to this long to answer several questions together: the model's weights are read once for all of them, so a fuller batch needs less energy per answer – but every answer waits that long." to
        "Die GPU-Server warten bis zu dieser Zeit, um mehrere Fragen zusammen zu beantworten: Die Gewichte des Modells werden für alle einmal gelesen, ein vollerer Batch braucht also weniger Energie pro Antwort. Dafür wartet jede Antwort so lange.",
    "The GPU servers: dark ones train, the violet bar shows their power." to
        "Die GPU-Server: dunkle trainieren, der violette Balken zeigt ihre Leistung.",
    "The grid as it is, %@ cents/kWh." to
        "Das Netz, wie es ist, %@ ct/kWh.",
    "The hosts as columns: the height is the RAM, the VMs are stacked in it. Below each host its CPU over the day – dotted the expected work, the area what has happened, red dashed the line above which requests get slow. Drag a VM onto a host." to
        "Die Hosts als Säulen: Die Höhe ist der RAM, die VMs sind darin gestapelt. Unter jedem Host seine CPU über den Tag: gepunktet die erwartete Arbeit, als Fläche die bisherige, rot gestrichelt die Linie, ab der Requests langsam werden. Zieh eine VM auf einen Host.",
    "The HR system's module" to
        "Das Modul des Personalsystems",
    "The idea" to
        "Die Idee",
    "The inventory is done: about 955 t CO₂ a year, the employees' PCs included. A consultancy has listed sixteen measures and drawn them as a curve: each bar a measure, its width the CO₂ it saves in three years, its height the cost of avoiding one tonne. The board has €200,000 and wants to know where to start." to
        "Die Inventur ist gemacht: rund 955 t CO₂ im Jahr, die PCs der Beschäftigten eingeschlossen. Ein Beratungshaus hat sechzehn Maßnahmen aufgelistet und als Kurve gezeichnet: jeder Balken eine Maßnahme, seine Breite das CO₂, das sie in drei Jahren spart, seine Höhe, was eine vermiedene Tonne kostet. Der Vorstand hat 200.000 € und will wissen, wo er anfangen soll.",
    "The jobs are under way – where they run can only be changed before the start (play again)." to
        "Die Jobs laufen schon. Wo sie laufen, lässt sich nur vor dem Start ändern (nochmal spielen).",
    "The jobs with their size and deadline. Plan a start time for each job with plus and minus, or start it now; a planned job starts by itself." to
        "Die Jobs mit Größe und Frist. Plane für jeden Job mit Plus und Minus eine Startzeit oder starte ihn sofort; ein geplanter Job startet von selbst.",
    "The large customer entirely on its own, everything else shared where allowed" to
        "Die große Firma ganz für sich, alles andere gemeinsam, wo erlaubt",
    "The largest saving needed no AI: a status lookup answers \"Where is my order?\" better than any model, for a five-hundredth of the energy. A small model is good enough where the answer is in the product data; the large one pays off where it adds quality – complaints and advice. Batching is the second lever: the GPU reads the model's weights once per step for the whole batch, and serving systems cut the energy per answer several times over this way [S27] – as long as the wait stays below what the customers accept. Reasoning added three percentage points of quality for complaints, at two and a half times the energy and nine seconds of waiting. The numbers are game values in the range of published measurements [S25, S26]; they differ a lot between models, hardware and the way the models are served – measure your own." to
        "Die größte Einsparung brauchte keine KI: Eine Statusabfrage beantwortet „Wo ist meine Bestellung?“ besser als jedes Modell, für ein Fünfhundertstel der Energie. Ein kleines Modell reicht, wo die Antwort in den Produktdaten steht; das große lohnt sich, wo es Qualität bringt, also bei Reklamationen und Beratung. Auch Batching spart viel: Die GPU liest die Gewichte des Modells pro Schritt einmal für den ganzen Batch. Serving-Systeme senken so die Energie pro Antwort um ein Vielfaches [S27], solange die Wartezeit unter dem bleibt, was die Kundschaft akzeptiert. Reasoning brachte bei Reklamationen drei Punkte Qualität, für das Zweieinhalbfache an Energie und neun Sekunden Warten. Die Zahlen sind Spielwerte im Bereich veröffentlichter Messungen [S25, S26]; sie unterscheiden sich stark zwischen Modellen, Hardware und der Art, wie die Modelle betrieben werden. Miss deine eigenen.",
    "The measures take effect next year. The stars go by what really changes." to
        "Die Maßnahmen wirken ab dem nächsten Jahr. Für die Sterne zählt die Änderung am wahren Fußabdruck.",
    "The model needs a fixed amount of GPU work by the end of day %lld. You decide how many GPU servers train together, how much power each may draw, and when they train. The training can pause at a checkpoint; resuming takes 15 minutes to load it." to
        "Das Modell braucht eine feste Menge GPU-Arbeit bis Ende von Tag %lld. Du entscheidest, wie viele GPU-Server zusammen trainieren, wie viel Leistung jeder ziehen darf und wann sie trainieren. Pausieren geht an einem Checkpoint; das Fortsetzen kostet 15 Minuten zum Laden.",
    "The night is not clean everywhere: in a solar grid the midday hours are the cleanest. Part of the CO₂ is the hardware's manufacturing – it stays the same whenever the jobs run." to
        "Die Nacht ist nicht überall sauber: Im Solarnetz sind die Mittagsstunden am saubersten. Ein Teil des CO₂ stammt aus der Herstellung der Hardware. Er bleibt gleich, egal wann die Jobs laufen.",
    "The number on the app icon: up to date within 15 minutes, within a minute while the app is open" to
        "Die Zahl am App-Symbol: aktuell binnen 15 Minuten, bei offener App binnen einer Minute",
    "The operating system wakes the app every 15 minutes to ask." to
        "Das Betriebssystem weckt die App alle 15 Minuten zum Nachfragen.",
    "The pages the employees and HR staff work with" to
        "Die Seiten, mit denen Beschäftigte und Personalabteilung arbeiten",
    "The pages: images, product video, product lists and how visitors are counted. Below it: one visit to the current pages – its size by part, and the LCP." to
        "Die Seiten: Bilder, Produktvideo, Produktlisten und wie Besuchende gezählt werden. Darunter ein Besuch der Seiten, die gerade online sind: sein Gewicht nach Teilen und der LCP.",
    "The peaks of many customers rarely come at the same time: %lld customers together need about %@ of the sum of their peaks." to
        "Die Spitzen vieler Firmen kommen selten gleichzeitig: %lld Firmen zusammen brauchen etwa %@ der Summe ihrer Spitzen.",
    "The percentages: how the viewers on that device rate the quality." to
        "Die Prozente: wie das Publikum auf diesem Gerät die Qualität bewertet.",
    "The percentages: the quality of the answers to that kind of question." to
        "Die Prozente: die Qualität der Antworten auf diese Art von Frage.",
    "The personnel data" to
        "Die Personaldaten",
    "The pipeline: build agents and cache, tests, when the pipeline starts, and the test environments. Below it one run with your settings." to
        "Die Pipeline: Build-Agents und Cache, Tests, Startzeitpunkt der Pipeline und Testumgebungen. Darunter ein Lauf mit deinen Einstellungen.",
    "The plan" to
        "Der Plan",
    "The previous team spread the 24 VMs over all ten hosts. Pack them onto fewer hosts – a host without a VM is switched off. Drag a VM onto another host, or click it and then the host. Once the day runs, the placement is fixed." to
        "Das vorige Team hat die 24 VMs auf alle zehn Hosts verteilt. Packe sie auf weniger Hosts. Ein Host ohne VM wird abgeschaltet. Zieh eine VM auf einen anderen Host oder klick sie an und dann den Host. Sobald der Tag läuft, steht die Verteilung fest.",
    "The project plan: each project over twelve quarters, and how many run at a time." to
        "Der Projektplan: jedes Projekt über zwölf Quartale und wie viele gleichzeitig laufen.",
    "The PUE is a ratio, not a goal. Fewer servers saved the most energy – and on their own raised the PUE, because lighting, UPS and pumps draw the same power for fewer servers. A setpoint of 27 °C gives a better PUE than 25 °C, because the faster fans count as IT power – but it uses more energy. All servers on would have had the best PUE of all. Measure CO₂ or energy per request: the PUE only shows how well the building serves the IT, not whether the IT does useful work." to
        "Die PUE ist ein Verhältnis: Sie steigt auch dann, wenn weniger Server laufen und der Gesamtverbrauch sinkt. Weniger Server sparten am meisten Energie, erhöhten für sich genommen aber die PUE, weil Licht, USV und Pumpen für weniger Server gleich viel Strom ziehen. Ein Sollwert von 27 °C ergibt eine bessere PUE als 25 °C, weil die schnelleren Lüfter als IT-Leistung zählen, verbraucht aber mehr Energie. Alle Server an hätte die beste PUE von allen gehabt. Miss CO₂ oder Energie pro Request: Die PUE zeigt nur, wie gut das Gebäude der IT dient, nicht, ob die IT nützliche Arbeit tut.",
    "The push service wakes the phone only when something has changed." to
        "Der Push-Dienst weckt das Smartphone nur, wenn sich etwas geändert hat.",
    "The regulated customers entirely on their own, everything else shared where allowed" to
        "Die regulierten Firmen ganz für sich, alles andere gemeinsam, wo erlaubt",
    "The rest stays one deployment." to
        "Der Rest bleibt ein Deployment.",
    "The same 8 servers; the migration takes four quarters" to
        "Dieselben 8 Server; die Migration dauert vier Quartale",
    "The same app, other ways to learn about changes:" to
        "Dieselbe App, andere Wege, von Änderungen zu erfahren:",
    "The same applications, other places:" to
        "Dieselben Anwendungen, andere Orte:",
    "The same budget with other data, each time the measures with the most expected saving per euro:" to
        "Dasselbe Budget mit anderen Daten, jedes Mal die Maßnahmen mit der größten erwarteten Einsparung pro Euro:",
    "The same budget, other plans:" to
        "Dasselbe Budget, andere Pläne:",
    "The same cluster" to
        "Derselbe Cluster",
    "The same data is computed twice: in a nightly batch for the reports and in a stream for the live figures. 9 servers, 40 TB." to
        "Dieselben Daten werden zweimal berechnet: in einem nächtlichen Batch für die Berichte und in einem Stream für die Live-Zahlen. 9 Server, 40 TB.",
    "The same data, other plans:" to
        "Dieselben Daten, andere Pläne:",
    "The same devices, plus eco mode HD above 550 g/kWh" to
        "Dasselbe, Eco-Modus HD über 550 g/kWh",
    "The same devices, plus eco mode HD above 650 g/kWh" to
        "Dasselbe, Eco-Modus HD über 650 g/kWh",
    "The same devices, plus eco mode SD above 650 g/kWh" to
        "Dasselbe, Eco-Modus SD über 650 g/kWh",
    "The same job emits less CO₂ when the grid is clean. In Spain's solar grid the cleanest hours are around midday, not at night. Plan every job into clean hours before its deadline – and keep in mind that only ten servers are there." to
        "Derselbe Job stößt weniger CO₂ aus, wenn der Strom sauber ist. Im spanischen Solarnetz sind die saubersten Stunden um die Mittagszeit, nicht nachts. Plane jeden Job vor seiner Frist in saubere Stunden. Denk daran, dass nur zehn Server da sind.",
    "The same platform, other patterns:" to
        "Dieselbe Plattform, andere Muster:",
    "The same plus the product videos" to
        "Dasselbe plus die Produktvideos",
    "The same plus the search index" to
        "Dasselbe plus der Suchindex",
    "The same portal, other architectures:" to
        "Dasselbe Portal, andere Architekturen:",
    "The same portfolio, other plans:" to
        "Dasselbe Portfolio, andere Pläne:",
    "The same run with exactly the same load and grid mix – only the rules differ:" to
        "Derselbe Ablauf mit genau derselben Last und demselben Strommix, nur mit anderen Regeln:",
    "The same software, other tenancy models:" to
        "Dieselbe Software, andere Mandantenmodelle:",
    "The same steps run as a job once the files are in, in the hours before 6:00 with the most wind power – about 40 % less CO₂ per kWh. 1 server on average." to
        "Dieselben Schritte laufen als Job, sobald die Dateien da sind, in den Stunden vor 6:00 mit dem meisten Windstrom (etwa 40 % weniger CO₂ pro kWh). Im Mittel 1 Server.",
    "The same with 1 s, reasoning for complaints" to
        "Dasselbe mit 1 s, Reasoning für Reklamationen",
    "The same with conditional requests and one background refresh" to
        "Dasselbe mit bedingten Anfragen und einer Hintergrundaktualisierung",
    "The same with every commit, UI tests never" to
        "Dasselbe mit jedem Commit, UI-Tests nie",
    "The same with the circuit breaker" to
        "Dasselbe mit dem Circuit Breaker",
    "The same with the nightly warm-up" to
        "Dasselbe mit nächtlichem Vorwärmen",
    "The same without invalidation" to
        "Dasselbe ohne Invalidierung",
    "The same, 24 products per list" to
        "Dasselbe, 24 Produkte pro Liste",
    "The same, agents on demand with a remote cache" to
        "Dasselbe, Agents auf Abruf mit Remote-Cache",
    "The same, agents on demand without a remote cache" to
        "Dasselbe, Agents auf Abruf ohne Remote-Cache",
    "The same, autoscaling at 80 %" to
        "Dasselbe, Autoscaling bei 80 %",
    "The same, AVIF in the right size, lazy loading below the fold" to
        "Dasselbe, AVIF in passender Größe, Lazy Loading unterhalb des ersten Bildschirms",
    "The same, batching 2 s" to
        "Dasselbe, Batching 2 s",
    "The same, but AVIF converted on every request" to
        "Dasselbe, aber AVIF bei jedem Request umgewandelt",
    "The same, but lazy loading for all images" to
        "Dasselbe, aber Lazy Loading für alle Bilder",
    "The same, catalog pages for 1 min instead of invalidation" to
        "Dasselbe, Katalogseiten 1 min statt Invalidierung",
    "The same, counting on the server" to
        "Dasselbe, Zählen auf dem Server",
    "The same, greenest hours" to
        "Dasselbe, grünste Stunden",
    "The same, old systems left running" to
        "Dasselbe, Altsysteme laufen weiter",
    "The same, pipeline every 30 minutes" to
        "Dasselbe, Builds alle 30 Minuten",
    "The same, positions 5 min, traffic 1 h" to
        "Dasselbe, Positionen 5 min, Verkehr 1 h",
    "The same, route optimization as a service of its own" to
        "Dasselbe, Routenoptimierung als eigener Service",
    "The same, small model for product questions" to
        "Dasselbe, kleines Modell für Produktfragen",
    "The security team searches the security entries of the last 12 months within an hour" to
        "Das Security-Team durchsucht die Sicherheitseinträge der letzten 12 Monate innerhalb einer Stunde",
    "The selected application: its facts, the four decisions with what they take and bring, the start quarter – and the button that carries out the plan." to
        "Die gewählte Anwendung: ihre Fakten, die vier Entscheidungen mit dem, was sie kosten und bringen, das Startquartal und der Button, der den Plan umsetzt.",
    "The selected application: its facts, the four places with theirs, and the button that carries out the plan." to
        "Die ausgewählte Anwendung: ihre Daten, die vier Orte mit ihren Daten und der Button, der den Plan umsetzt.",
    "The selected building block: the four tactics with what they mean, two ways to decouple, and the button that puts the architecture in place." to
        "Der ausgewählte Baustein: die vier Taktiken mit dem, was sie bedeuten, zwei Wege zur Entkopplung und der Button, der die Architektur umsetzt.",
    "The selected building block: the load of each group, the tenancy models explained, and the button that carries out the plan." to
        "Der gewählte Baustein: die Last jeder Gruppe, die Mandantenmodelle erklärt und der Button, der den Plan umsetzt.",
    "The selected kind with its facts and requirements, the ways explained, two switches for all kinds, and the button that carries out the plan." to
        "Die ausgewählte Art mit ihren Daten und Anforderungen, die Wege erklärt, zwei Schalter für alle Arten und der Button, der den Plan umsetzt.",
    "The selected kind with its requirements, the three storage tiers explained, and the button that carries out the plan." to
        "Die gewählte Datenart mit ihren Anforderungen, die drei Speicherklassen erklärt und der Button, der den Plan umsetzt.",
    "The selected subsystem: its patterns explained with their servers, storage and CO₂, and the button that carries out the plan." to
        "Das gewählte Teilsystem: seine Muster erklärt mit Servern, Speicher und CO₂; darunter der Button, der den Plan umsetzt.",
    "The server hands each change to the phone platform's push service, which delivers it – usually within seconds, without a guarantee, and throttled when messages come often." to
        "Der Server gibt jede Änderung an den Push-Dienst der Smartphone-Plattform, der sie zustellt. Das dauert meist nur Sekunden, ist aber nicht garantiert und wird bei häufigen Nachrichten gedrosselt.",
    "The servers each application has in the CMDB. Free." to
        "Die Server jeder Anwendung laut CMDB. Kostenlos.",
    "The servers needed for the expected load of the next hour run. A low target leaves headroom for peaks but more servers idle; a high target is efficient but gets slow at peaks." to
        "Es laufen die Server, die für die erwartete Last der nächsten Stunde nötig sind. Ein niedriges Ziel lässt Reserve für Spitzen, aber mehr Server stehen im Leerlauf; ein hohes Ziel ist effizient, wird aber bei Spitzen langsam.",
    "The servers start at %@ and are ready 30 minutes later." to
        "Die Server starten um %@ und sind 30 Minuten später bereit.",
    "The seven building blocks and the three groups of customers: the tenancy model of each, and the servers each building block needs. Click a model to choose it, a row to see its facts." to
        "Die sieben Bausteine und die drei Gruppen von Firmen: das Mandantenmodell für jede und die Server für jeden Baustein. Klick auf ein Modell, um es zu wählen, auf eine Zeile, um ihre Zahlen zu sehen.",
    "The shop assistant: who answers each kind of question, with the quality of the answers, and the batching window. Below it the quality and the answers in time with your settings." to
        "Der Shop-Assistent: wer welche Art von Frage in welcher Qualität beantwortet und das Batching-Fenster. Darunter Qualität und Antworten in der Zeit mit deinen Einstellungen.",
    "The shop wants a language model for its search, trained by the end of day 3. Eight GPU servers are ready, each up to 10 kW. It is spring in Germany: sunny middays, a calm first day, a windy second day, a calm third. The data science team would start at once, with all servers and without limits." to
        "Der Shop will ein Sprachmodell für seine Suche, trainiert bis Ende von Tag 3. Acht GPU-Server stehen bereit, jeder bis zu 10 kW. Es ist Frühling in Deutschland: sonnige Mittage, ein windstiller erster Tag, ein windiger zweiter, ein windstiller dritter. Das Data-Science-Team würde sofort starten, mit allen Servern und ohne Grenzen.",
    "The shop's product pages have grown heavy: 2,000-pixel-wide photos for every screen, a product video that starts by itself, 100 products per list and six tracking tags from marketing. A visit transfers about 12 MB – more than four times the median web page [S29]. And the page is slow: its largest image appears only after 3.2 s." to
        "Die Produktseiten des Shops sind schwer geworden: Fotos mit 2.000 Pixeln für jeden Bildschirm, ein Produktvideo, das von selbst startet, 100 Produkte pro Liste und sechs Tracking-Tags vom Marketing. Ein Besuch überträgt rund 12 MB, mehr als das Vierfache der mittleren Webseite [S29]. Und die Seite ist langsam: Ihr größtes Bild erscheint erst nach 3,2 s.",
    "The pattern with the least CO₂ everywhere" to
        "Überall das Muster mit dem wenigsten CO₂",
    "The six applications with their load over a week and where each runs. Click a place to move it there, or a row to see its facts." to
        "Die sechs Anwendungen mit ihrer Last über eine Woche und wo jede läuft. Klick auf einen Ort, um sie dorthin zu verlegen, oder auf eine Zeile, um ihre Daten zu sehen.",
    "The six kinds of data: where data older than 90 days lives, how long it is kept, and what is stored then. Click an option to choose it, a row to see its facts." to
        "Die sechs Datenarten: wo Daten liegen, die älter als 90 Tage sind, wie lange sie aufbewahrt werden und was dann gespeichert ist. Klick auf eine Option, um sie zu wählen, auf eine Zeile, um ihre Zahlen zu sehen.",
    "The six quality scenarios and whether your plan meets them." to
        "Die sechs Qualitätsszenarien und ob dein Plan sie erfüllt.",
    "The six subsystems with the architecture pattern of each and its CO₂ a year. Click a pattern to choose it, a row to see its facts." to
        "Die sechs Teilsysteme mit ihrem Architekturmuster und dessen CO₂ im Jahr. Klick auf ein Muster, um es zu wählen, auf eine Zeile, um ihre Zahlen zu sehen.",
    "The sixteen measures with their facts, numbered like the bars. A click on a card puts it into the plan too." to
        "Die sechzehn Maßnahmen mit ihren Fakten, nummeriert wie die Balken. Auch ein Klick auf eine Karte nimmt sie in den Plan.",
    "The solution" to
        "Die Lösung",
    "The solution goes into the screen; look at it and carry it out." to
        "Die Lösung kommt in den Bildschirm; sieh sie dir an und setz sie um.",
    "The debrief appears with your first star or after \"Show the solution\"." to
        "Die Auflösung erscheint ab dem ersten Stern oder über „Lösung zeigen“.",
    "The saving today can be smaller than the part's share: with little data the better algorithm does almost the same work. The gap grows with the data." to
        "Die Ersparnis heute kann kleiner sein als der Anteil: Bei wenig Daten macht der bessere Algorithmus fast genauso viel Arbeit. Der Unterschied wächst mit den Daten.",
    "The scenarios make different assumptions about the manufacturing of servers and about the grid. Compare figures only within one scenario." to
        "Die Szenarien rechnen mit unterschiedlichen Annahmen zur Herstellung der Server und zum Strommix. Vergleiche Zahlen nur innerhalb eines Szenarios.",
    "The sources marked [S…] are listed at the end of the glossary." to
        "Die Quellen [S…] stehen am Ende des Lexikons.",
    "The sources of data, and your plan: the budget, what you have spent and the button that carries the plan out." to
        "Die Datenquellen und dein Plan: das Budget, deine Ausgaben und der Button, der den Plan umsetzt.",
    "The status of one order, from the order database." to
        "Der Status einer Bestellung, aus der Bestelldatenbank.",
    "ERP database, customer data archive and data warehouse to the colocation, the rest stays" to
        "ERP-Datenbank, Kundendatenarchiv und Data Warehouse in die Colocation, der Rest bleibt",
    "The team changes nothing (reference)" to
        "Das Team ändert nichts (Referenz)",
    "The term for it is %@: %@" to
        "Der Fachbegriff dazu ist %1\$@. %2\$@",
    "The three quality scenarios and whether your plan meets them." to
        "Die drei Qualitätsszenarien und ob dein Plan sie erfüllt.",
    "The three scopes of the GHG Protocol: the company's own combustion (1), bought energy (2) and everything else in the value chain (3) – for IT for example the making of hardware and the services bought." to
        "Die drei Scopes des GHG Protocol: die eigene Verbrennung (1), gekaufte Energie (2) und alles Übrige in der Wertschöpfungskette (3), in der IT etwa die Herstellung der Hardware und eingekaufte Dienste.",
    "The TIME matrix: technical condition to the right, business value up; each bubble an application, its size the CO₂ a year, its colour your decision. Click a bubble to decide." to
        "Die TIME-Matrix: technischer Zustand nach rechts, Geschäftswert nach oben; jede Blase eine Anwendung, ihre Größe das CO₂ im Jahr, ihre Farbe deine Entscheidung. Ein Klick auf eine Blase wählt sie aus.",
    "The tracking must answer within %lld ms on average; positions may be at most %lld s old, traffic information at most %lld min old. From 6:00 to 20:00 the dispatchers' route optimization runs once an hour." to
        "Das Tracking muss im Mittel innerhalb von %1\$lld ms antworten; Positionen dürfen höchstens %2\$lld s alt sein, Verkehrsinformationen %3\$lld min. Von 6 bis 20 Uhr läuft einmal pro Stunde die Routenoptimierung der Disposition.",
    "The two ways the GHG Protocol reports the emissions of bought electricity (Scope 2): location-based with the average of the grid where the electricity is used, market-based with the contracts and certificates bought." to
        "Die zwei Arten, wie das GHG Protocol die Emissionen von gekauftem Strom berichtet (Scope 2): standortbasiert mit dem Mittel des Netzes, in dem der Strom verbraucht wird, marktbasiert mit den gekauften Verträgen und Zertifikaten.",
    "The VMs" to
        "Die VMs",
    "The web shop again, now in winter and with 30 servers. Autoscaling is on: at 80 % target utilization it keeps just enough servers running. On day 2 marketing sends a newsletter at 19:00 – for three hours twice as many people will shop as usual." to
        "Wieder der Webshop, jetzt im Winter und mit 30 Servern. Autoscaling ist eingeschaltet: Mit 80 % Zielauslastung hält es gerade genug Server am Laufen. An Tag 2 verschickt das Marketing um 19:00 einen Newsletter. Drei Stunden lang kaufen doppelt so viele Leute ein wie sonst.",
    "The web shop has a new assistant in its chat window. The team's prototype sends every question to a large language model, one question at a time – it was the quickest way to get it working. Today, three in ten questions are \"Where is my order?\", and the assistant runs on GPU servers day and night." to
        "Der Webshop hat einen neuen Assistenten im Chatfenster. Der Prototyp des Teams schickt jede Frage an ein großes Sprachmodell, eine Frage nach der anderen, weil er so am schnellsten lief. Seitdem lauten drei von zehn Fragen „Wo ist meine Bestellung?“. Der Assistent läuft Tag und Nacht auf GPU-Servern.",
    "The web shop in a German summer, with 40 servers. A heat wave is coming: 28 °C today, 35 °C tomorrow, 37 °C the day after. Autoscaling runs at 50 % target utilization, the cooling keeps 20 °C at the server inlets – the way the last shift left it. Management watches the PUE: under the amended Energy Efficiency Act, existing data centers may have a PUE of at most 1.6 from July 2027 and at most 1.4 from July 2030." to
        "Der Webshop im deutschen Sommer, mit 40 Servern. Eine Hitzewelle kommt: heute 28 °C, morgen 35 °C, übermorgen 37 °C. Das Autoscaling läuft mit 50 % Zielauslastung, die Kühlung hält 20 °C am Lufteinlass der Server. So hat es die letzte Schicht hinterlassen. Die Geschäftsleitung achtet auf die PUE: Nach der Novelle des Energieeffizienzgesetzes dürfen bestehende Rechenzentren ab Juli 2027 höchstens 1,6 erreichen, ab Juli 2030 höchstens 1,4.",
    "The web shop is growing: every month 15 % more products, customers and orders – after a year almost five times as much data. Each game day stands for a month. The team spends most of its time on features; for performance it has 2 story points per sprint." to
        "Der Webshop wächst: Jeden Monat 15 % mehr Produkte, Kundenkonten und Bestellungen. Nach einem Jahr sind es fast fünfmal so viele Daten. Jeder Spieltag steht für einen Monat. Das Team arbeitet vor allem an Features; für Performance hat es 2 Story Points pro Sprint.",
    "The web shop serves five kinds of data: product images, catalog pages, exchange rates, search results and, before a transfer, account balances. Today every request computes or fetches its answer anew. The team has ordered four cache servers with 64 GB each, to be on the safe side; nothing is cached yet. On day 2 at 18:00 a sale starts with new prices in the whole catalog – from then on a page with an old price is a stale answer. Autoscaling keeps the web servers in line with the work." to
        "Der Webshop liefert fünf Arten von Daten: Produktbilder, Katalogseiten, Wechselkurse, Suchergebnisse und vor einer Überweisung den Kontostand. Heute berechnet oder holt jede Anfrage ihre Antwort neu. Das Team hat sicherheitshalber vier Cache-Server mit je 64 GB bestellt; noch liegt nichts im Cache. An Tag 2 um 18:00 beginnt eine Aktion mit neuen Preisen im ganzen Katalog. Ab dann ist eine Seite mit altem Preis eine veraltete Antwort. Das Autoscaling hält die Web-Server passend zur Arbeit.",
    "The web shop's 24 virtual machines – front ends, batch workers, reporting, two database replicas and caches – run on ten hosts. The previous team spread them evenly: every host runs, none is busy. A host draws about a quarter of its maximum power even when idle." to
        "Die 24 virtuellen Maschinen des Webshops (Frontends, Batch-Worker, Reporting, zwei Datenbank-Replikate und Caches) laufen auf zehn Hosts. Das vorige Team hat sie gleichmäßig verteilt: Jeder Host läuft, keiner ist ausgelastet. Ein Host zieht auch im Leerlauf etwa ein Viertel seiner Maximalleistung.",
    "The web shop's analytics cluster in Great Britain: twelve servers, nine jobs in three days. It is winter, and the British grid depends on the wind. Today is an ordinary winter day; tomorrow a storm front brings plenty of wind power, the day after the wind drops and gas power plants take over." to
        "Der Analyse-Cluster des Webshops in Großbritannien: zwölf Server, neun Jobs in drei Tagen. Es ist Winter. Das britische Netz hängt am Wind. Heute ist ein gewöhnlicher Wintertag; morgen bringt eine Sturmfront viel Windstrom, übermorgen lässt der Wind nach; dann übernehmen Gaskraftwerke.",
    "The web shop's batch cluster in Frankfurt: 14 servers in Germany's autumn grid, about 275 g CO₂ per kWh on average over these three days. The company also rents 8 servers in Oslo – Norway's grid runs on hydropower and emits about 30 g, a ninth. Over three days ten jobs arrive: daily reports, two AI trainings, video encoding, customer analytics, a search index and price calculations." to
        "Der Batch-Cluster des Webshops in Frankfurt: 14 Server im deutschen Herbst-Strommix, an diesen drei Tagen im Mittel rund 275 g CO₂ pro kWh. Die Firma mietet außerdem 8 Server in Oslo. Norwegens Netz läuft mit Wasserkraft und stößt rund 30 g aus, ein Neuntel. In drei Tagen kommen zehn Jobs: Tagesberichte, zwei KI-Trainings, Video-Encoding, eine Kundenanalyse, ein Suchindex und Preisberechnungen.",
    "The web shop's batch cluster in Spain: ten servers for reports, backups, imports and conversions. Over two days seven jobs arrive, each with a deadline. Nobody minds when a job runs – as long as it is finished in time." to
        "Der Batch-Cluster des Webshops in Spanien: zehn Server für Reports, Backups, Importe und Konvertierungen. In zwei Tagen kommen sieben Jobs, jeder mit einer Frist. Wann ein Job läuft, ist egal, solange er rechtzeitig fertig ist.",
    "The work in the data center grows with the bitrate: 4K needs four times as much as HD, SD less than half of HD. Viewers notice the difference on a TV, much less on a phone. Their average rating must stay at %@ or higher." to
        "Die Arbeit im Rechenzentrum wächst mit der Bitrate: 4K braucht viermal so viel wie HD, SD weniger als die Hälfte von HD. Auf einem Fernseher merkt man den Unterschied, auf einem Smartphone kaum. Ihre mittlere Bewertung muss bei %@ oder darüber bleiben.",
    "The yearly report compares the monthly figures of all years" to
        "Der Jahresbericht vergleicht die Monatszahlen aller Jahre",
    "Then keep just enough servers on for the expected load of the next 90 minutes at about 80 % – a server needs 30 minutes to start, so switch on before the load rises:" to
        "Halte dann gerade so viele Server an, dass die erwartete Last der nächsten 90 Minuten sie zu etwa 80 % auslastet. Ein Server braucht 30 Minuten zum Starten, also vor dem Anstieg einschalten:",
    "Then switch off the old system (one more quarter: archive the data)" to
        "Danach das Altsystem abschalten (ein Quartal mehr: Daten archivieren)",
    "There are several ways to learn about a change: asking at intervals (polling), asking and waiting for the answer (long polling), a connection that stays open (a stream), or a push from the phone platform. They differ in what they cost on the phone, on the server and in the network, and in how fast a change arrives. On a closed app every wake-up switches the phone's radio on for some seconds." to
        "Es gibt mehrere Wege, von einer Änderung zu erfahren: in Abständen fragen (Polling), fragen und auf die Antwort warten (Long Polling), eine Verbindung, die offen bleibt (ein Stream), oder ein Push von der Smartphone-Plattform. Sie unterscheiden sich darin, was sie auf dem Smartphone, auf dem Server und im Netz kosten und wie schnell eine Änderung ankommt. Bei geschlossener App schaltet jedes Wecken das Funkmodul des Smartphones für einige Sekunden ein.",
    "Thirteen applications, sorted the way enterprise architects sort them: by business value and by technical condition. The IT management wants less CO₂ over the next three years. The team can run three projects at a time; tuning an application, migrating it to a new platform or switching it off takes one to seven quarters. Today everything simply keeps running." to
        "Dreizehn Anwendungen, geordnet, wie es in der Enterprise-Architektur üblich ist: nach Geschäftswert und technischem Zustand. Die IT-Leitung will in den nächsten drei Jahren weniger CO₂. Das Team schafft drei Projekte gleichzeitig; eine Anwendung zu tunen, auf eine neue Plattform zu migrieren oder abzuschalten dauert ein bis sieben Quartale. Heute läuft einfach alles weiter.",
    "This rule is active." to
        "Diese Regel ist aktiv.",
    "This year the old servers are past their life: each quarter about %@ of them fail." to
        "In diesem Jahr sind die alten Server über ihre Lebensdauer: Jedes Quartal fallen etwa %@ von ihnen aus.",
    "This year's generation needs %@ less power than the first." to
        "Die Generation dieses Jahres braucht %@ weniger Strom als die erste.",
    "This year's generation: the first." to
        "Generation dieses Jahres: die erste.",
    "Three columns – own data center, cloud, SaaS – with one application on each card: what it costs, what your data say and where the number comes from." to
        "Drei Spalten (eigenes Rechenzentrum, Cloud, SaaS) mit einer Anwendung pro Karte: was sie kostet, was deine Daten sagen und woher die Zahl kommt.",
    "Three faxes a week" to
        "Drei Faxe pro Woche",
    "Three kinds of work share the data center. Each tab has its rules; Apply applies the changes of all three." to
        "Drei Arten von Arbeit teilen sich das Rechenzentrum. Jeder Tab hat seine Regeln; „Übernehmen“ gilt für die Änderungen aller drei.",
    "Three replicas per service, as in production, so that resilience can be tested." to
        "Drei Replikas pro Service wie in Produktion, damit sich Ausfallsicherheit testen lässt.",
    "Three tabs – shop, batch, training – each with its rules. Apply applies all of them; an amber note shows changes not applied yet." to
        "Drei Tabs (Shop, Batch, Training), jeder mit seinen Regeln. „Übernehmen“ gilt für alle; ein gelber Hinweis zeigt Änderungen, die noch nicht übernommen sind.",
    "Three tabs: the electricity contract with the CO₂ counted three ways, the shop's capacity rule and the batch rule." to
        "Drei Tabs: der Stromvertrag mit dem CO₂ auf drei Arten gezählt, die Kapazitätsregel des Shops und die Batch-Regel.",
    "Three years" to
        "Drei Jahre",
    "Three years with your plan" to
        "Drei Jahre mit deinem Plan",
    "Three years without measures" to
        "Drei Jahre ohne Maßnahmen",
    "Thursday" to
        "Do",
    "Tidy up with TIME" to
        "Aufräumen nach TIME",
    "Tidying up the application portfolio: each application placed by business value and technical condition, then tolerated, improved, migrated or eliminated – the TIME model made popular by Gartner. Projects take time and people; the saving comes when the old system is really off, not when the new one starts." to
        "Das Anwendungsportfolio aufräumen: jede Anwendung nach Geschäftswert und technischem Zustand einordnen, dann lassen, verbessern, migrieren oder abschalten. Das ist das TIME-Modell, bekannt gemacht von Gartner. Projekte brauchen Zeit und Leute; gespart wird erst, wenn das alte System abgeschaltet ist, nicht schon, wenn das neue startet.",
    "Tight: above 85 % utilization, requests get slow." to
        "Knapp: Über 85 % Auslastung werden Requests langsam.",
    "Time and place do not matter" to
        "Zeit und Ort sind egal",
    "Time recording" to
        "Zeiterfassung",
    "Timeline" to
        "Verlauf",
    "Timetable import" to
        "Fahrplanimport",
    "Timetable information" to
        "Fahrplanauskunft",
    "Timetable query" to
        "Fahrplananfrage",
    "to %@" to
        "bis %@",
    "To scenario %@" to
        "Weiter zu Szenario %@",
    "To the briefing" to
        "Zum Briefing",
    "To the overview" to
        "Zur Übersicht",
    "today" to
        "heute",
    "today %@ t" to
        "heute %@ t",
    "today %lld" to
        "heute %lld",
    "Today and your plan side by side: in the report, location-based, in euros." to
        "Heute und dein Plan nebeneinander: im Bericht, standortbasiert, in Euro.",
    "Today Event Sourcing, CQRS and events everywhere" to
        "Heute Event Sourcing, CQRS und Events überall",
    "Today everything active-active on two sites" to
        "Heute alles Active-Active an zwei Standorten",
    "Today the platform used the same patterns everywhere. Each pattern pays off only where its problem is. CQRS fits the timetable, read thousands of times for each change; for the bookings the second model only adds cost. Event Sourcing is worth it where the history is a requirement, as for the payments' audit trail; elsewhere it is a store that only grows. Lambda computes everything twice; one stream with a replay meets the same requirement. Publish/Subscribe saves most when subscribers only get what concerns them. Sending everything to everyone caused half as much CO₂ as constant asking, but still about four times as much as messages per line. Pipes and Filters need not wait all day as services: as a batch the steps can wait for clean power, and a faulty file still stops only its own pipe." to
        "Heute nutzte die Plattform überall dieselben Muster. Ein Muster lohnt sich aber nur dort, wo sein Problem liegt. CQRS passt zum Fahrplan, der für jede Änderung tausendfach gelesen wird; bei den Buchungen kostet das zweite Modell nur. Event Sourcing zahlt sich aus, wo die Historie eine Anforderung ist, wie beim Prüfpfad der Zahlungen; anderswo ist es ein Speicher, der nur wächst. Lambda rechnet alles zweimal; ein Stream mit Replay erfüllt dieselbe Anforderung. Publish/Subscribe spart am meisten, wenn jede App nur bekommt, was sie betrifft. Alles an alle zu schicken verursachte halb so viel CO₂ wie ständiges Nachfragen, aber immer noch etwa viermal so viel wie Meldungen je Linie. Pipes and Filters müssen nicht den ganzen Tag als Services warten: Als Batch warten die Schritte auf sauberen Strom. Eine fehlerhafte Datei hält trotzdem nur ihre eigene Pipe an.",
    "Today, some parts of the code hardly matter: a lookup in a list, a query without an index, a nightly job that compares every pair of products. But their work grows with the data – in step with it, or even with its square. Savings by a constant factor look bigger today. The complexity of an algorithm describes how its work grows." to
        "Heute gemessen spielen manche Teile des Codes kaum eine Rolle: eine Suche in einer Liste, eine Abfrage ohne Index, ein nächtlicher Job, der jedes Produktpaar vergleicht. Doch ihre Arbeit wächst mit den Daten, im Gleichschritt oder sogar mit dem Quadrat. Konstante Einsparungen sehen heute größer aus. Die Komplexität eines Algorithmus beschreibt, wie seine Arbeit wächst.",
    "↓ More below" to
        "↓ Weiter unten steht noch mehr",
    "today: −%@" to
        "heute: −%@",
    "Together" to
        "Zusammen",
    "Together they do %@ times the work of one server – each one %@, because they wait for each other." to
        "Zusammen schaffen sie das %1\$@-Fache eines Servers; jeder schafft %2\$@, weil sie aufeinander warten.",
    "tonnes over three years →" to
        "Tonnen in drei Jahren →",
    "Too late for the deadline – start by %@." to
        "Zu spät für die Frist, spätestens %@ starten.",
    "Too little: the peak is above the capacity – requests get slow or are lost." to
        "Zu wenig: Die Spitze liegt über der Kapazität. Requests werden langsam oder gehen verloren.",
    "too many story points" to
        "zu viele Story Points",
    "Total power" to
        "Leistung gesamt",
    "tracking %lld ms (at most %lld ms)" to
        "Tracking %lld ms (höchstens %lld ms)",
    "Tracking within 250 ms on average, positions at most 1 min and traffic at most 5 min old, and less CO₂ than the reference" to
        "Tracking im Mittel innerhalb von 250 ms, Positionen höchstens 1 min und Verkehr höchstens 5 min alt und weniger CO₂ als die Referenz",
    "Traffic" to
        "Verkehr",
    "traffic %@" to
        "Verkehr %@",
    "Traffic information reused for" to
        "Verkehrsinformationen wiederverwendet für",
    "Trained every night on GPUs, region Frankfurt" to
        "Jede Nacht auf GPUs trainiert, Region Frankfurt",
    "Training" to
        "Training",
    "Training done" to
        "Training fertig",
    "Training done by the end of day %lld" to
        "Training fertig bis Ende von Tag %lld",
    "Training done by the end of day 3 and less CO₂ than the reference" to
        "Training bis Ende von Tag 3 fertig und weniger CO₂ als die Referenz",
    "Training done: %@" to
        "Training fertig: %@",
    "Training jobs that do not have to finish at a particular hour are moved into the hours with the cleanest electricity, paused at checkpoints and resumed; together with power capping of the GPUs this is one of the most effective levers for the footprint of AI." to
        "Trainingsjobs, die zu keiner bestimmten Stunde fertig sein müssen, werden in die Stunden mit dem saubersten Strom verschoben, an Checkpoints pausiert und fortgesetzt; zusammen mit einem Power Cap für die GPUs senkt das den Fußabdruck von KI besonders stark.",
    "training not done" to
        "Training nicht fertig",
    "Training run" to
        "Trainingslauf",
    "Training run: progress, GPU servers, power cap and when to train – choose, set, apply." to
        "Training: Fortschritt, GPU-Server, Power Cap und Trainingszeiten. Wählen, einstellen, übernehmen.",
    "Training – green: progress, violet: GPUs training, light blue: loading after a pause; dashed: the plan with the current rules" to
        "Training (grün: Fortschritt, violett: GPUs trainieren, hellblau: Laden nach einer Pause; gestrichelt: der Plan mit den aktuellen Regeln)",
    "Trainings and reports to Oslo" to
        "Trainings und Berichte nach Oslo",
    "Trains from now on until the model is done." to
        "Trainiert ab jetzt, bis das Modell fertig ist.",
    "Trains in the hours with the lowest forecast that are needed before the deadline – with a reserve of 10 %. The plan is made again every 15 minutes with the latest forecast." to
        "Trainiert in den Stunden mit der niedrigsten Prognose, die bis zur Frist nötig sind, mit einer Reserve von einem Zehntel. Wird jede Viertelstunde neu entschieden, immer mit der neuesten Prognose.",
    "Trucks" to
        "LKWs",
    "Tuesday" to
        "Di",
    "Tune the database, consolidate the servers" to
        "Datenbank tunen, Server konsolidieren",
    "Turn your device" to
        "Dreh dein Gerät",
    "TVs" to
        "Fernseher",
    "Two and two every year" to
        "Jedes Jahr zwei und zwei",
    "Two full sets on two sites share the load; one carries on alone." to
        "Zwei volle Sätze an zwei Standorten teilen sich die Last; einer macht allein weiter.",
    "Two patterns for analytics: Lambda computes the same data in a batch layer and a stream layer; Kappa uses one stream only and replays the stored log for corrections." to
        "Zwei Muster für Auswertungen: Lambda berechnet dieselben Daten in einer Batch- und einer Stream-Schicht; Kappa nutzt nur einen Stream und spielt für Korrekturen das gespeicherte Log erneut ab.",
    "Two quarters" to
        "Zwei Quartale",
    "Two quarters of work for the data science team" to
        "Zwei Quartale Arbeit für das Data-Science-Team",
    "Two sites" to
        "Zwei Standorte",
    "UI and load tests" to
        "UI- und Lasttests",
    "UI tests %@" to
        "UI-Tests %@",
    "UI tests every night instead of with every commit" to
        "UI-Tests jede Nacht statt bei jedem Commit",
    "Unit tests" to
        "Unit-Tests",
    "Unread messages" to
        "Ungelesene Nachrichten",
    "Up to %@ tracking requests a second" to
        "Bis zu %@ Tracking-Anfragen pro Sekunde",
    "Update" to
        "Update",
    "Update the search index incrementally instead of comparing all pairs" to
        "Suchindex inkrementell aktualisieren statt alle Paare zu vergleichen",
    "Update to the current JVM version" to
        "Auf die aktuelle JVM-Version aktualisieren",
    "Upgrade the JSON library" to
        "JSON-Bibliothek aktualisieren",
    "Upgrade the web framework" to
        "Web-Framework aktualisieren",
    "Use a hash map for the product lookup" to
        "Hash-Map für die Produktsuche verwenden",
    "Utilization" to
        "Auslastung",
    "utilization ≥ %@" to
        "Auslastung ≥ %@",
    "value ↑" to
        "Wert ↑",
    "vCPU hours, storage and network of each application with the grid mix of its region, location-based. The provider's tool counts its certificates, market-based." to
        "vCPU-Stunden, Speicher und Netz jeder Anwendung mit dem Strommix ihrer Region, standortbasiert. Das Werkzeug des Anbieters rechnet seine Zertifikate ein, marktbasiert.",
    "Version %@" to
        "Version %@",
    "Video conferencing" to
        "Videokonferenzen",
    "video on click" to
        "Video auf Klick",
    "Video on click, one analytics tag" to
        "Video auf Klick, ein Analytics-Tag",
    "Video only on click" to
        "Video nur auf Klick",
    "video plays by itself" to
        "Video spielt von selbst",
    "Video quality" to
        "Videoqualität",
    "Video quality: the highest quality per device with the viewers' rating, the eco mode and its threshold. Below it: the current situation." to
        "Videoqualität: die höchste Qualität je Gerät mit der Bewertung des Publikums, der Eco-Modus und seine Schwelle. Darunter die Lage gerade jetzt.",
    "Viewers' rating" to
        "Bewertung des Publikums",
    "Viewers' rating %@ (at least %@)" to
        "Bewertung %1\$@ (mindestens %2\$@)",
    "viewers' rating %@ (at least %@)" to
        "Bewertung des Publikums %@ (mindestens %@)",
    "VMs whose peaks come at different times – batch at night, reporting in the morning, the shop in the evening – fit together; VMs that peak at the same time do not. Bin packing is a hard problem (NP-hard): for large fleets the best placement cannot be computed quickly. Simple heuristics like First Fit Decreasing are fast, but with strict rules they leave hosts half empty, and with loose ones the peaks collide – here a careful placement by hand beats them. Real schedulers combine such heuristics with daily profiles and some headroom; spreading for safety is their default." to
        "VMs, deren Spitzen zu verschiedenen Zeiten kommen (Batch nachts, Reporting morgens, der Shop abends), passen zusammen; VMs mit gleichzeitiger Spitze nicht. Bin Packing ist ein schweres Problem (NP-schwer): Für große Flotten lässt sich die beste Verteilung nicht schnell berechnen. Einfache Heuristiken wie First Fit Decreasing sind schnell, lassen mit strengen Regeln aber Hosts halb leer. Mit lockeren Regeln kollidieren die Spitzen. Hier ist eine sorgfältige Verteilung von Hand besser. Echte Scheduler verbinden solche Heuristiken mit Tagesprofilen und etwas Reserve; Verteilen aus Sicherheit ist ihre Voreinstellung.",
    "Wait for the sun" to
        "Warten auf die Sonne",
    "waiting" to
        "wartet",
    "waiting for free servers" to
        "wartet auf freie Server",
    "Waits for: %@" to
        "Wartet auf: %@",
    "Warehouse management" to
        "Lagerverwaltung",
    "warm" to
        "warm",
    "Warm standby" to
        "Warm Standby",
    "Warm the cache every night" to
        "Cache jede Nacht vorwärmen",
    "Warm, TB" to
        "Warm, TB",
    "warm-up" to
        "Vorwärmen",
    "Warsaw" to
        "Warschau",
    "Warsaw first, Paris in year 3" to
        "Erst Warschau, Paris im dritten Jahr",
    "Warsaw first, Paris only what it needs, as late as possible" to
        "Erst Warschau, Paris nur so viel wie nötig, so spät wie möglich",
    "Ways for a client to learn about changes: it asks at intervals (polling) or asks and waits (long polling), the server sends them over a connection that stays open (streaming, for example WebSocket or server-sent events), or a push service delivers them to the device." to
        "Wege, auf denen ein Client von Änderungen erfährt: Er fragt in Abständen (Polling) oder fragt und wartet (Long Polling), der Server schickt sie über eine Verbindung, die offen bleibt (Streaming, etwa WebSocket oder Server-Sent Events), oder ein Push-Dienst stellt sie dem Gerät zu.",
    "Ways to keep a system available in spite of failures: redundancy (active, passive or as a spare), recovery and degradation, as described by Bass, Clements and Kazman. A quality scenario states which availability is needed and where; a tactic states how it is reached." to
        "Wege, ein System trotz Störungen verfügbar zu halten: Redundanz (aktiv, passiv oder als Ersatz), Wiederherstellung und Degradation, wie Bass, Clements und Kazman sie beschreiben. Ein Qualitätsszenario beschreibt, welche Verfügbarkeit wo nötig ist; eine Taktik beschreibt, wie sie erreicht wird.",
    "We count a year in the steady state, location-based, including the manufacturing of the storage media." to
        "Gezählt wird ein Jahr im eingeschwungenen Zustand, standortbasiert, mit der Herstellung der Speichermedien.",
    "We count a year of electricity, location-based. A standby that is off draws nothing; a running one does." to
        "Gezählt wird der Strom eines Jahres, standortbasiert. Ein ausgeschalteter Standby braucht nichts, ein laufender schon.",
    "We count a year: servers, storage and – for the notifications – phones and network, location-based." to
        "Gezählt wird ein Jahr: Server, Speicher und bei den Meldungen auch Smartphones und Netz, standortbasiert.",
    "We count a year: the energy of the phones, of the servers (with a PUE of %@) and of the network (by the data sent), location-based." to
        "Gezählt wird ein Jahr: die Energie der Smartphones, die der Server mit einer PUE von %@, die des Netzes nach den übertragenen Daten, standortbasiert.",
    "We count a year: the servers' energy with a PUE of %@, location-based." to
        "Gezählt wird ein Jahr: die Energie der Server mit einer PUE von %@, standortbasiert.",
    "We count one year – phones, servers and network, location-based" to
        "Gezählt: ein Jahr mit Smartphones, Servern und Netz, standortbasiert",
    "We count one year, location-based" to
        "Gezählt: ein Jahr, standortbasiert",
    "We count one year, location-based, including the manufacturing of the storage media" to
        "Gezählt: ein Jahr, standortbasiert mit der Herstellung der Speichermedien",
    "We count three years, quarter by quarter, location-based. The stars go by what really changes." to
        "Gezählt werden drei Jahre, Quartal für Quartal, standortbasiert. Für die Sterne zählt die Änderung am wahren Fußabdruck.",
    "We count three years, quarter by quarter, location-based. While a project runs, the application stays as it is." to
        "Gezählt werden drei Jahre, Quartal für Quartal, standortbasiert. Solange ein Projekt läuft, bleibt die Anwendung, wie sie ist.",
    "We count three years. In the cloud server manufacturing is part of each server equivalent; in the colocation new servers are bought; the server room's are already manufactured. A team for own hardware costs €%@ a year." to
        "Gezählt werden drei Jahre. In der Cloud ist die Herstellung der Server in jedem Server-Äquivalent enthalten; für die Colocation werden neue Server gekauft; die im Serverraum sind schon hergestellt. Ein Team für eigene Hardware kostet %@ € im Jahr.",
    "Web front end" to
        "Web-Frontend",
    "Web requests" to
        "Web-Requests",
    "Web shop" to
        "Webshop",
    "Wednesday" to
        "Mi",
    "weekdays 7:00–19:00" to
        "werktags 7–19",
    "What a server draws while it does nothing – often a quarter to a half of its maximum. It is why switching off unused servers saves so much." to
        "Was ein Server zieht, während er nichts tut, oft ein Viertel bis die Hälfte seines Maximums. Darum spart das Abschalten ungenutzter Server so viel.",
    "What goes with these shoes? Needs taste and the whole catalog." to
        "Was passt zu diesen Schuhen? Braucht Geschmack und den ganzen Katalog.",
    "What if …" to
        "Was wäre, wenn …",
    "What saves the most today is not what saves the most in a year. A job with O(n²) hardly matters at the start, but after a year it takes a large share of the nights; the rewrite in another language saves only a constant share and blocks the team for months. Ask how the work grows, not only how big it is today. And watch for the rebound effect: capacity that is freed fills up quickly with new features." to
        "Was heute am meisten spart, spart nicht am meisten in einem Jahr. Ein Job mit O(n²) ist anfangs eine Fußnote und nach einem Jahr ein großer Teil der Nächte; das Neuschreiben in einer anderen Sprache spart nur einen konstanten Anteil und blockiert das Team für Monate. Frag, wie die Arbeit wächst, nicht nur, wie groß sie heute ist. Und achte auf den Rebound-Effekt: Frei gewordene Kapazität füllt sich schnell mit neuen Features.",
    "What you did is called %@: %@" to
        "Was du gemacht hast, heißt %1\$@. %2\$@",
    "What your run did differently" to
        "Was dein Lauf anders gemacht hat",
    "When the forecast changes: plan again with the latest forecast." to
        "Wenn sich die Prognose ändert: mit neuester Prognose neu planen.",
    "When the pipeline starts" to
        "Wann die Pipeline startet",
    "When the wind drops" to
        "Wenn der Wind nachlässt",
    "Where is my order?" to
        "Wo ist meine Bestellung?",
    "Where it goes is not measured yet." to
        "Wohin sie geht, ist noch nicht gemessen.",
    "Where the change comes from, t CO₂ in three years" to
        "Woher die Änderung kommt, t CO₂ in drei Jahren",
    "Where the CO₂ comes from – phones, servers, network and the rest of the app – today and with your plan." to
        "Woher das CO₂ kommt (Smartphones, Server, Netz und der Rest der App), heute und mit deinem Plan.",
    "Where to start" to
        "Wo anfangen?",
    "Where to?" to
        "Wohin?",
    "While it is closed" to
        "Bei geschlossener App",
    "While the app is open" to
        "Bei offener App",
    "While the app is open, one connection (WebSocket) stays open, and the server sends each change at once." to
        "Solange die App offen ist, bleibt eine Verbindung (WebSocket) offen. Der Server schickt jede Änderung sofort.",
    "While the large customer's payroll runs at the end of the month, every other customer works as fast as usual." to
        "Während am Monatsende der Gehaltslauf der großen Firma läuft, arbeiten alle anderen Firmen so schnell wie sonst.",
    "Wind farm contract" to
        "Windpark-Vertrag",
    "wind farm contract (PPA), annual volume" to
        "Windpark-Vertrag (PPA), Jahresmenge",
    "Wind farm contract, jobs in the greenest hours" to
        "Windpark-Vertrag, Jobs in den grünsten Stunden",
    "With events the routes service keeps its own copy of customers and trucks; a change arrives a few seconds later." to
        "Mit Events hält der Routen-Service eine eigene Kopie von Kunden und LKWs; eine Änderung kommt ein paar Sekunden später an.",
    "with every commit" to
        "bei jedem Commit",
    "With one database for all, the backup holds everyone's rows together: bringing back one customer means restoring the whole database into a copy and copying that customer's rows back – about 10 hours. With a database per customer, it is that customer's database alone – about an hour." to
        "Bei einer Datenbank für alle stecken die Zeilen aller Firmen im selben Backup: Eine Firma zurückzuholen heißt, die ganze Datenbank in eine Kopie zurückzuspielen und ihre Zeilen zurückzukopieren. Das dauert etwa 10 Stunden. Mit einer Datenbank je Firma ist es nur deren Datenbank, also etwa eine Stunde.",
    "With these settings" to
        "Mit diesen Einstellungen",
    "With these settings about %@ hours of training are left; %lld hours remain until the deadline." to
        "Mit diesen Einstellungen bleiben etwa %1\$@ Stunden Training; bis zur Frist sind es noch %2\$lld Stunden.",
    "within %@" to
        "binnen %@",
    "Within the budget and less CO₂ over three years" to
        "Budget eingehalten und weniger CO₂ in drei Jahren",
    "Without a break" to
        "Ohne Pause",
    "without a break" to
        "ohne Pause",
    "Without AI" to
        "Ohne KI",
    "Without AI: a status page, a form or a canned reply instead of a model." to
        "Ohne KI: eine Statusseite, ein Formular oder eine feste Antwort statt eines Modells.",
    "Work per stream" to
        "Arbeit pro Stream",
    "Workplace" to
        "Arbeitsplatz",
    "Year %lld" to
        "Jahr %lld",
    "Year 1" to
        "Jahr 1",
    "yes" to
        "ja",
    "You" to
        "Du",
    "You changed the rules during the run; the solution has them from the start." to
        "Du hast die Regeln während des Laufs geändert; die Lösung hat sie von Anfang an.",
    "You run the data center of a web shop in Germany. Its 20 servers are sized for the Christmas season. Today is an ordinary autumn day: in the evening many people shop, at night hardly anyone. It is midnight, and the previous shift has left every server on." to
        "Du betreibst das Rechenzentrum eines Webshops in Deutschland. Seine 20 Server sind für das Weihnachtsgeschäft ausgelegt. Heute ist ein gewöhnlicher Herbsttag: Abends kaufen viele ein, nachts kaum jemand. Es ist Mitternacht. Die vorige Schicht hat alle Server laufen lassen.",
    "You: %@" to
        "Du: %@",
    "your architecture" to
        "deine Architektur",
    "Your batch cluster: grey servers are off, light blue ones are booting, the amber bar shows a server working on a job." to
        "Dein Batch-Cluster: graue Server sind aus, hellblaue starten gerade, der gelbe Balken zeigt einen Server, der an einem Job arbeitet.",
    "Your inventory" to
        "Deine Inventur",
    "Your measures, t CO₂" to
        "Deine Maßnahmen, t CO₂",
    "Your plan" to
        "Dein Plan",
    "your plan" to
        "dein Plan",
    "Your plan: the budget, what it costs and the button that carries it out. We count three years, quarter by quarter, location-based." to
        "Dein Plan: das Budget, seine Kosten und der Button, der ihn umsetzt. Gezählt werden drei Jahre, Quartal für Quartal, standortbasiert.",
    "Your racks: grey servers are off, light blue ones are booting, the blue bar shows how busy a server is." to
        "Deine Racks: graue Server sind aus, hellblaue starten gerade, der blaue Balken zeigt, wie ausgelastet ein Server ist.",
    "Your racks: grey servers are off, the blue bar shows web requests, the amber bar batch jobs." to
        "Deine Racks: Graue Server sind aus, der blaue Balken zeigt Web-Requests, der gelbe Batch-Jobs.",
    "Your settings at the end match the solution." to
        "Deine Einstellungen am Ende entsprechen der Lösung.",
    "– plus the team for own hardware, €%@ a year, once for all applications" to
        "– dazu das Team für eigene Hardware, %@ € im Jahr, einmal für alle Anwendungen",
    "“%@”" to
        "„%@“",
    "€%@/t" to
        "%@ €/t",
    "€%@ (€%@)" to
        "%1\$@ € (%2\$@ €)",
    "€%@ in three years" to
        "%@ € in drei Jahren",
    "€%@ m" to
        "%@ Mio. €",
    "−%@ t" to
        "−%@ t",
    "≈ %@ t" to
        "≈ %@ t",
    "≤ %lld hosts" to
        "≤ %lld Hosts",
    "A promise about the quality of a service, with a number to check it by. In the game the SLA is the share of requests answered fast enough. Above 85 % utilization a server answers some requests too slowly: they count half. A request without an answer counts as not met." to
        "Eine Zusage über die Qualität eines Dienstes, mit einer Zahl zum Nachprüfen. Im Spiel ist die SLA der Anteil der Anfragen, die schnell genug beantwortet werden. Über 85 % Auslastung beantwortet ein Server einen Teil der Anfragen zu langsam. Diese Anfragen zählen nur halb. Eine Anfrage ohne Antwort zählt als nicht erfüllt.",
    "A contract with the operator of a certain wind or solar farm: the company buys its electricity at an agreed price for many years. The farm delivers only when the wind blows or the sun shines." to
        "Ein Vertrag mit dem Betreiber eines bestimmten Wind- oder Solarparks: Das Unternehmen kauft dessen Strom über viele Jahre zu einem festen Preis. Der Park liefert nur, wenn der Wind weht oder die Sonne scheint.",
    "The computing power of one physical server, as a unit for the cloud: there an application gets a share of many servers. Four server equivalents are as much computing power as four servers of the company's own." to
        "Die Rechenleistung eines physischen Servers als Maß für die Cloud, wo eine Anwendung Anteile an vielen Servern bekommt. Vier Server-Äquivalente leisten so viel wie vier eigene Server.",
    "Also used here (click for the meaning)" to
        "Kommt hier auch vor (Klick zeigt die Bedeutung)",
    "Your changes are not applied yet" to
        "Deine Änderungen sind noch nicht übernommen",
    "You have changed settings on the right. They take effect only after “Apply”; until then the old settings run." to
        "Du hast rechts Einstellungen geändert. Sie gelten erst nach „Übernehmen“. Bis dahin laufen die alten Einstellungen.",
    "Apply and start" to
        "Übernehmen und starten",
    "Start with the old settings" to
        "Mit den alten Einstellungen starten",
    "Expected SLA (goal ≥ %@)" to
        "Erwartete SLA (Ziel ≥ %@)",
    "Short peaks above the limit are fine as long as the SLA for the whole day stays at %@ or more." to
        "Kurze Spitzen über der Grenze sind in Ordnung, solange die SLA über den ganzen Tag bei mindestens %@ liegt.",
    "Plan again" to
        "Neu planen",
    "Already filled in for this year: %lld new servers from the last run or the solution. You can change them." to
        "Für dieses Jahr schon eingetragen: %lld neue Server aus dem letzten Lauf oder der Lösung. Du kannst sie ändern.",
    "Waiting for more commits (on average)" to
        "Warten auf weitere Commits (im Mittel)",
    "Start of the agent" to
        "Start des Agents",
    "only at night" to
        "nur nachts",
    "“Really” is what would be missing without this one measure. Several measures act on the same electricity, so the rows do not add up to the total." to
        "„Wirklich“ ist, was ohne diese eine Maßnahme fehlen würde. Mehrere Maßnahmen wirken auf denselben Strom. Darum ergeben die Zeilen zusammen nicht die Gesamtsumme.",
    "“CO₂ so far” at the top is the hourly count plus the manufacturing of the servers: %@ kg." to
        "„CO₂ bisher“ oben ist die Zählung in der Stunde plus die Herstellung der Server: %@ kg.",
    "Includes the team for own hardware: €%@" to
        "Darin enthalten: das Team für eigene Hardware, %@ €",
    "New servers in total: %lld, this year: %lld" to
        "Neue Server insgesamt: %lld, davon dieses Jahr: %lld",
    "would save %@ (measured)" to
        "würde laut Messung %@ sparen",
    "That was the last scenario of this track. You have three stars in every one of them." to
        "Das war das letzte Szenario in diesem Bereich. Du hast überall drei Sterne.",
    "That was the last scenario of this track. The overview shows where stars are still missing." to
        "Das war das letzte Szenario in diesem Bereich. In der Übersicht siehst du, wo noch Sterne fehlen.",
)
