public class NBATeamsLinkedList {

    public static void main(String[] args) {
        // ==================== INISIALISASI DATA (30 TIM, 300 PEMAIN) ====================

        // Data 30 tim NBA
        TeamLinkedList teams = new TeamLinkedList();
        teams.add(new Team("Boston Celtics", 82, 64, 18, 9887, 3657, 2201));
        teams.add(new Team("Golden State Warriors", 82, 46, 36, 9660, 3845, 2386));
        teams.add(new Team("Los Angeles Lakers", 82, 47, 35, 9679, 3534, 2328));
        teams.add(new Team("Denver Nuggets", 82, 57, 25, 9420, 3649, 2402));
        teams.add(new Team("Oklahoma City Thunder", 82, 57, 25, 9845, 3444, 2222));
        teams.add(new Team("Milwaukee Bucks", 82, 49, 33, 9760, 3640, 2173));
        teams.add(new Team("Phoenix Suns", 82, 49, 33, 9448, 3616, 2222));
        teams.add(new Team("Dallas Mavericks", 82, 50, 32, 9668, 3501, 2107));
        teams.add(new Team("Philadelphia 76ers", 82, 47, 35, 9413, 3526, 2041));
        teams.add(new Team("Miami Heat", 82, 46, 36, 9028, 3480, 2115));
        teams.add(new Team("New York Knicks", 82, 50, 32, 9250, 3715, 2017));
        teams.add(new Team("Chicago Bulls", 82, 39, 43, 9210, 3567, 2050));
        teams.add(new Team("Los Angeles Clippers", 82, 51, 31, 9479, 3526, 2107));
        teams.add(new Team("Minnesota Timberwolves", 82, 56, 26, 9266, 3575, 2173));
        teams.add(new Team("Cleveland Cavaliers", 82, 48, 34, 9258, 3550, 2296));
        teams.add(new Team("Sacramento Kings", 82, 46, 36, 9561, 3591, 2353));
        teams.add(new Team("Atlanta Hawks", 82, 36, 46, 9717, 3682, 2173));
        teams.add(new Team("New Orleans Pelicans", 82, 49, 33, 9438, 3624, 2214));
        teams.add(new Team("Brooklyn Nets", 82, 32, 50, 9070, 3591, 2132));
        teams.add(new Team("Memphis Grizzlies", 82, 27, 55, 8692, 3477, 1992));
        teams.add(new Team("Indiana Pacers", 82, 47, 35, 10110, 3395, 2517));
        teams.add(new Team("Houston Rockets", 82, 41, 41, 9373, 3723, 2025));
        teams.add(new Team("San Antonio Spurs", 82, 22, 60, 9192, 3600, 2443));
        teams.add(new Team("Orlando Magic", 82, 47, 35, 9061, 3485, 2025));
        teams.add(new Team("Detroit Pistons", 82, 14, 68, 9102, 3542, 2164));
        teams.add(new Team("Charlotte Hornets", 82, 21, 61, 8733, 3321, 2033));
        teams.add(new Team("Portland Trail Blazers", 82, 21, 61, 8782, 3436, 1886));
        teams.add(new Team("Washington Wizards", 82, 15, 67, 9300, 3362, 2288));
        teams.add(new Team("Toronto Raptors", 82, 25, 57, 9217, 3501, 2410));
        teams.add(new Team("Utah Jazz", 82, 31, 51, 9479, 3813, 2214));


        // Data 300 pemain dari 30 tim
        PlayerLinkedList allPlayers = new PlayerLinkedList();

        // Boston Celtics
        allPlayers.add(new Player("Jayson Tatum", 0, 11933, 1851, 3862, 513));
        allPlayers.add(new Player("Jaylen Brown", 7, 9809, 1492, 2901, 558));
        allPlayers.add(new Player("Kristaps Porzingis", 8, 8676, 777, 3614, 452));
        allPlayers.add(new Player("Derrick White", 9, 5635, 2221, 1819, 481));
        allPlayers.add(new Player("Jrue Holiday", 4, 14972, 6088, 3892, 975));
        allPlayers.add(new Player("Al Horford", 42, 14613, 3629, 8694, 1078));
        allPlayers.add(new Player("Payton Pritchard", 11, 1827, 461, 510, 258));
        allPlayers.add(new Player("Sam Hauser", 30, 1152, 151, 461, 203));
        allPlayers.add(new Player("Luke Kornet", 40, 1269, 237, 792, 230));
        allPlayers.add(new Player("Xavier Tillman", 26, 1238, 259, 874, 218));

        // Golden State Warriors
        allPlayers.add(new Player("Stephen Curry", 30, 24857, 5132, 6389, 956));
        allPlayers.add(new Player("Klay Thompson", 11, 15372, 1856, 3098, 793));
        allPlayers.add(new Player("Draymond Green", 23, 7476, 5493, 6089, 813));
        allPlayers.add(new Player("Andrew Wiggins", 22, 12903, 1782, 3169, 706));
        allPlayers.add(new Player("Jonathan Kuminga", 0, 2411, 417, 1076, 208));
        allPlayers.add(new Player("Brandin Podziemski", 2, 703, 278, 429, 74));
        allPlayers.add(new Player("Trayce Jackson-Davis", 32, 541, 79, 390, 68));
        allPlayers.add(new Player("Moses Moody", 4, 1374, 255, 598, 204));
        allPlayers.add(new Player("Kevon Looney", 5, 2928, 977, 3350, 523));
        allPlayers.add(new Player("Gary Payton II", 1, 1335, 336, 736, 241));

        // Los Angeles Lakers
        allPlayers.add(new Player("LeBron James", 23, 40147, 11059, 11099, 1500));
        allPlayers.add(new Player("Anthony Davis", 3, 17595, 2697, 8101, 706));
        allPlayers.add(new Player("Austin Reaves", 15, 2191, 597, 577, 207));
        allPlayers.add(new Player("Rui Hachimura", 28, 3358, 497, 1492, 281));
        allPlayers.add(new Player("D'Angelo Russell", 1, 10731, 3362, 2038, 591));
        allPlayers.add(new Player("Jarred Vanderbilt", 2, 2154, 461, 2225, 321));
        allPlayers.add(new Player("Gabe Vincent", 7, 2374, 768, 563, 319));
        allPlayers.add(new Player("Max Christie", 10, 326, 68, 176, 106));
        allPlayers.add(new Player("Jaxson Hayes", 11, 2399, 213, 1297, 319));
        allPlayers.add(new Player("Christian Wood", 35, 5760, 681, 2901, 411));

        // Denver Nuggets
        allPlayers.add(new Player("Nikola Jokic", 15, 14798, 4774, 7490, 677));
        allPlayers.add(new Player("Jamal Murray", 27, 9229, 2351, 1999, 491));
        allPlayers.add(new Player("Michael Porter Jr.", 1, 3816, 372, 1493, 243));
        allPlayers.add(new Player("Aaron Gordon", 50, 8913, 1943, 4293, 672));
        allPlayers.add(new Player("Kentavious Caldwell-Pope", 5, 8769, 1378, 2404, 775));
        allPlayers.add(new Player("Christian Braun", 0, 937, 214, 472, 158));
        allPlayers.add(new Player("Peyton Watson", 8, 463, 76, 226, 120));
        allPlayers.add(new Player("Zeke Nnaji", 22, 915, 102, 513, 184));
        allPlayers.add(new Player("Reggie Jackson", 7, 10714, 3298, 2131, 853));
        allPlayers.add(new Player("DeAndre Jordan", 6, 8993, 770, 9771, 1045));

        // Oklahoma City Thunder
        allPlayers.add(new Player("Shai Gilgeous-Alexander", 2, 8617, 1812, 1947, 388));
        allPlayers.add(new Player("Chet Holmgren", 7, 1359, 197, 649, 82));
        allPlayers.add(new Player("Jalen Williams", 8, 2035, 483, 655, 145));
        allPlayers.add(new Player("Josh Giddey", 3, 2432, 1173, 1281, 210));
        allPlayers.add(new Player("Luguentz Dort", 5, 3470, 482, 1118, 281));
        allPlayers.add(new Player("Cason Wallace", 22, 558, 122, 187, 82));
        allPlayers.add(new Player("Isaiah Joe", 11, 1404, 219, 401, 202));
        allPlayers.add(new Player("Jaylin Williams", 6, 730, 244, 715, 117));
        allPlayers.add(new Player("Gordon Hayward", 33, 12071, 3037, 3624, 846));
        allPlayers.add(new Player("Aaron Wiggins", 21, 1092, 198, 476, 200));

        // Milwaukee Bucks
        allPlayers.add(new Player("Giannis Antetokounmpo", 34, 18596, 3753, 7837, 792));
        allPlayers.add(new Player("Damian Lillard", 0, 21102, 5451, 3450, 842));
        allPlayers.add(new Player("Khris Middleton", 22, 13735, 2969, 3959, 747));
        allPlayers.add(new Player("Brook Lopez", 11, 15509, 1279, 5323, 1018));
        allPlayers.add(new Player("Bobby Portis", 9, 7806, 868, 4423, 584));
        allPlayers.add(new Player("Pat Connaughton", 24, 3218, 770, 1899, 498));
        allPlayers.add(new Player("Malik Beasley", 5, 5717, 831, 1515, 513));
        allPlayers.add(new Player("Jae Crowder", 99, 7120, 1259, 3726, 841));
        allPlayers.add(new Player("MarJon Beauchamp", 3, 626, 122, 287, 128));
        allPlayers.add(new Player("Andre Jackson Jr.", 44, 140, 55, 92, 57));

        // Phoenix Suns
        allPlayers.add(new Player("Devin Booker", 1, 15723, 3039, 2908, 621));
        allPlayers.add(new Player("Kevin Durant", 35, 28920, 4390, 7558, 1061));
        allPlayers.add(new Player("Bradley Beal", 3, 15998, 3218, 3086, 739));
        allPlayers.add(new Player("Jusuf Nurkic", 20, 6110, 1162, 4591, 521));
        allPlayers.add(new Player("Grayson Allen", 8, 3622, 692, 1021, 355));
        allPlayers.add(new Player("Royce O'Neale", 0, 3131, 1475, 2589, 526));
        allPlayers.add(new Player("Eric Gordon", 10, 13117, 2185, 2307, 886));
        allPlayers.add(new Player("Drew Eubanks", 14, 1878, 252, 1373, 348));
        allPlayers.add(new Player("Nassir Little", 25, 1221, 127, 597, 217));
        allPlayers.add(new Player("Bol Bol", 11, 882, 105, 523, 154));

        // Dallas Mavericks
        allPlayers.add(new Player("Luka Doncic", 77, 11470, 3317, 3487, 400));
        allPlayers.add(new Player("Kyrie Irving", 11, 17523, 3968, 2697, 706));
        allPlayers.add(new Player("P.J. Washington", 25, 4875, 874, 2197, 378));
        allPlayers.add(new Player("Daniel Gafford", 21, 2378, 196, 1563, 319));
        allPlayers.add(new Player("Dereck Lively II", 2, 721, 93, 565, 82));
        allPlayers.add(new Player("Derrick Jones Jr.", 55, 2981, 375, 1512, 426));
        allPlayers.add(new Player("Tim Hardaway Jr.", 10, 11843, 1493, 2459, 735));
        allPlayers.add(new Player("Josh Green", 8, 1515, 283, 517, 201));
        allPlayers.add(new Player("Maxi Kleber", 42, 3501, 545, 2342, 429));
        allPlayers.add(new Player("Dante Exum", 0, 1696, 528, 518, 347));

        // Philadelphia 76ers
        allPlayers.add(new Player("Joel Embiid", 21, 12971, 1699, 5219, 433));
        allPlayers.add(new Player("Tyrese Maxey", 0, 5553, 1139, 873, 290));
        allPlayers.add(new Player("Tobias Harris", 12, 14316, 1993, 5029, 843));
        allPlayers.add(new Player("Kelly Oubre Jr.", 9, 7027, 617, 2404, 557));
        allPlayers.add(new Player("De'Anthony Melton", 8, 2942, 909, 1121, 344));
        allPlayers.add(new Player("Nicolas Batum", 40, 10183, 3583, 5057, 995));
        allPlayers.add(new Player("Paul Reed", 44, 1341, 178, 1073, 219));
        allPlayers.add(new Player("Buddy Hield", 3, 11099, 1863, 2999, 632));
        allPlayers.add(new Player("Kyle Lowry", 7, 14981, 6967, 4423, 1115));
        allPlayers.add(new Player("Mo Bamba", 5, 2198, 199, 1715, 308));

        // Miami Heat
        allPlayers.add(new Player("Jimmy Butler", 22, 14457, 3942, 4484, 755));
        allPlayers.add(new Player("Bam Adebayo", 13, 7306, 1746, 4220, 482));
        allPlayers.add(new Player("Tyler Herro", 14, 5275, 1102, 1448, 292));
        allPlayers.add(new Player("Terry Rozier", 2, 8660, 2432, 2276, 580));
        allPlayers.add(new Player("Jaime Jaquez Jr.", 11, 1097, 196, 287, 75));
        allPlayers.add(new Player("Duncan Robinson", 55, 4124, 606, 1119, 368));
        allPlayers.add(new Player("Caleb Martin", 16, 2529, 442, 1184, 271));
        allPlayers.add(new Player("Nikola Jovic", 5, 410, 117, 235, 71));
        allPlayers.add(new Player("Kevin Love", 42, 14755, 2038, 9152, 928));
        allPlayers.add(new Player("Haywood Highsmith", 24, 650, 176, 401, 156));

        // New York Knicks
        allPlayers.add(new Player("Jalen Brunson", 11, 7965, 2736, 1756, 453));
        allPlayers.add(new Player("Julius Randle", 30, 12891, 2697, 6636, 631));
        allPlayers.add(new Player("OG Anunoby", 8, 4102, 608, 1726, 395));
        allPlayers.add(new Player("Donte DiVincenzo", 0, 3218, 936, 1547, 344));
        allPlayers.add(new Player("Josh Hart", 3, 4976, 1789, 3266, 509));
        allPlayers.add(new Player("Mitchell Robinson", 23, 2755, 219, 2731, 370));
        allPlayers.add(new Player("Isaiah Hartenstein", 55, 1928, 477, 1827, 317));
        allPlayers.add(new Player("Bojan Bogdanovic", 44, 11821, 1313, 2901, 731));
        allPlayers.add(new Player("Miles McBride", 2, 680, 191, 166, 170));
        allPlayers.add(new Player("Precious Achiuwa", 5, 2065, 174, 1421, 240));

        // Chicago Bulls
        allPlayers.add(new Player("DeMar DeRozan", 11, 23554, 4390, 4758, 1110));
        allPlayers.add(new Player("Zach LaVine", 8, 14120, 2465, 2686, 584));
        allPlayers.add(new Player("Nikola Vucevic", 9, 14811, 2640, 9460, 893));
        allPlayers.add(new Player("Coby White", 0, 5635, 1573, 1530, 328));
        allPlayers.add(new Player("Alex Caruso", 6, 2690, 1269, 1420, 363));
        allPlayers.add(new Player("Ayo Dosunmu", 12, 1954, 597, 638, 230));
        allPlayers.add(new Player("Patrick Williams", 44, 1856, 267, 804, 193));
        allPlayers.add(new Player("Andre Drummond", 3, 11050, 1109, 9993, 832));
        allPlayers.add(new Player("Jevon Carter", 5, 1845, 595, 663, 345));
        allPlayers.add(new Player("Torrey Craig", 13, 2814, 498, 1904, 471));

        // Los Angeles Clippers
        allPlayers.add(new Player("Kawhi Leonard", 2, 13313, 2125, 4124, 628));
        allPlayers.add(new Player("Paul George", 13, 17822, 3326, 5085, 848));
        allPlayers.add(new Player("James Harden", 1, 25885, 7626, 5857, 1072));
        allPlayers.add(new Player("Ivica Zubac", 40, 5012, 608, 4127, 509));
        allPlayers.add(new Player("Terance Mann", 14, 2519, 747, 1341, 335));
        allPlayers.add(new Player("Norman Powell", 24, 6867, 856, 1494, 496));
        allPlayers.add(new Player("Russell Westbrook", 0, 25301, 9450, 8312, 1162));
        allPlayers.add(new Player("Mason Plumlee", 44, 6387, 1600, 4833, 762));
        allPlayers.add(new Player("Amir Coffey", 7, 1243, 260, 442, 222));
        allPlayers.add(new Player("Bones Hyland", 5, 1855, 521, 461, 168));

        // Minnesota Timberwolves
        allPlayers.add(new Player("Anthony Edwards", 5, 7253, 1461, 1856, 299));
        allPlayers.add(new Player("Karl-Anthony Towns", 32, 13122, 1993, 6216, 573));
        allPlayers.add(new Player("Rudy Gobert", 27, 9897, 946, 8142, 719));
        allPlayers.add(new Player("Jaden McDaniels", 3, 2618, 439, 998, 271));
        allPlayers.add(new Player("Mike Conley", 10, 15444, 6109, 2991, 1109));
        allPlayers.add(new Player("Naz Reid", 11, 3381, 394, 1533, 315));
        allPlayers.add(new Player("Nickeil Alexander-Walker", 9, 2465, 663, 689, 257));
        allPlayers.add(new Player("Kyle Anderson", 1, 4216, 1785, 2748, 625));
        allPlayers.add(new Player("Monte Morris", 23, 4004, 1587, 874, 394));
        allPlayers.add(new Player("Jordan McLaughlin", 6, 959, 563, 278, 222));

        // Cleveland Cavaliers
        allPlayers.add(new Player("Donovan Mitchell", 45, 12753, 2498, 2378, 513));
        allPlayers.add(new Player("Darius Garland", 10, 5849, 1989, 816, 307));
        allPlayers.add(new Player("Evan Mobley", 4, 3350, 581, 1854, 215));
        allPlayers.add(new Player("Jarrett Allen", 31, 6989, 873, 5644, 479));
        allPlayers.add(new Player("Max Strus", 1, 2649, 487, 866, 273));
        allPlayers.add(new Player("Caris LeVert", 3, 7378, 1969, 1932, 495));
        allPlayers.add(new Player("Isaac Okoro", 35, 2038, 381, 694, 245));
        allPlayers.add(new Player("Georges Niang", 20, 3380, 442, 1269, 452));
        allPlayers.add(new Player("Dean Wade", 32, 1289, 198, 779, 219));
        allPlayers.add(new Player("Sam Merrill", 5, 513, 91, 116, 107));

        // Sacramento Kings
        allPlayers.add(new Player("De'Aaron Fox", 5, 10476, 2942, 1729, 452));
        allPlayers.add(new Player("Domantas Sabonis", 10, 9370, 3192, 6067, 566));
        allPlayers.add(new Player("Keegan Murray", 13, 1957, 216, 731, 157));
        allPlayers.add(new Player("Malik Monk", 0, 5819, 1391, 1435, 458));
        allPlayers.add(new Player("Harrison Barnes", 40, 12384, 1530, 4310, 846));
        allPlayers.add(new Player("Kevin Huerter", 9, 4490, 1168, 1373, 385));
        allPlayers.add(new Player("Trey Lyles", 41, 4122, 532, 2228, 552));
        allPlayers.add(new Player("Davion Mitchell", 15, 1145, 386, 280, 226));
        allPlayers.add(new Player("Sasha Vezenkov", 7, 227, 21, 100, 42));
        allPlayers.add(new Player("Chris Duarte", 23, 1523, 292, 497, 175));

        // Atlanta Hawks
        allPlayers.add(new Player("Trae Young", 11, 11846, 4159, 1618, 433));
        allPlayers.add(new Player("Dejounte Murray", 5, 7129, 2596, 2980, 452));
        allPlayers.add(new Player("Jalen Johnson", 1, 1222, 237, 725, 160));
        allPlayers.add(new Player("Clint Capela", 15, 7810, 770, 7272, 638));
        allPlayers.add(new Player("De'Andre Hunter", 12, 4016, 439, 1150, 281));
        allPlayers.add(new Player("Bogdan Bogdanovic", 13, 6289, 1276, 1725, 419));
        allPlayers.add(new Player("Onyeka Okongwu", 17, 1916, 222, 1223, 201));
        allPlayers.add(new Player("Saddiq Bey", 41, 4065, 608, 1548, 291));
        allPlayers.add(new Player("Kobe Bufkin", 4, 82, 16, 24, 17));
        allPlayers.add(new Player("AJ Griffin", 14, 650, 75, 155, 90));

        // New Orleans Pelicans
        allPlayers.add(new Player("Zion Williamson", 1, 4474, 762, 1150, 184));
        allPlayers.add(new Player("Brandon Ingram", 14, 10323, 2197, 2530, 491));
        allPlayers.add(new Player("CJ McCollum", 3, 13778, 2548, 2487, 699));
        allPlayers.add(new Player("Herbert Jones", 5, 1673, 403, 663, 220));
        allPlayers.add(new Player("Trey Murphy III", 25, 1755, 230, 529, 166));
        allPlayers.add(new Player("Jonas Valanciunas", 17, 11538, 1210, 8049, 816));
        allPlayers.add(new Player("Larry Nance Jr.", 22, 4217, 856, 3141, 497));
        allPlayers.add(new Player("Dyson Daniels", 11, 620, 273, 372, 120));
        allPlayers.add(new Player("Jordan Hawkins", 24, 850, 115, 186, 75));
        allPlayers.add(new Player("Naji Marshall", 8, 1421, 406, 687, 218));

        // Brooklyn Nets
        allPlayers.add(new Player("Mikal Bridges", 1, 6649, 1318, 2198, 474));
        allPlayers.add(new Player("Cameron Johnson", 2, 4124, 616, 1475, 321));
        allPlayers.add(new Player("Nic Claxton", 33, 2501, 381, 1947, 257));
        allPlayers.add(new Player("Ben Simmons", 10, 5849, 2700, 2795, 332));
        allPlayers.add(new Player("Cameron Thomas", 24, 3034, 400, 555, 196));
        allPlayers.add(new Player("Dennis Schroder", 17, 10839, 3940, 2186, 759));
        allPlayers.add(new Player("Dorian Finney-Smith", 28, 4712, 794, 2588, 549));
        allPlayers.add(new Player("Lonnie Walker IV", 4, 3450, 542, 853, 320));
        allPlayers.add(new Player("Day'Ron Sharpe", 20, 855, 131, 792, 131));
        allPlayers.add(new Player("Noah Clowney", 21, 77, 12, 46, 23));

        // Memphis Grizzlies
        allPlayers.add(new Player("Ja Morant", 12, 7357, 2277, 1378, 287));
        allPlayers.add(new Player("Jaren Jackson Jr.", 13, 6280, 486, 2035, 363));
        allPlayers.add(new Player("Desmond Bane", 22, 4690, 891, 1236, 268));
        allPlayers.add(new Player("Marcus Smart", 36, 6720, 2893, 2198, 601));
        allPlayers.add(new Player("Brandon Clarke", 15, 2755, 345, 1421, 237));
        allPlayers.add(new Player("Luke Kennard", 10, 4668, 860, 1184, 431));
        allPlayers.add(new Player("Vince Williams Jr.", 5, 595, 108, 335, 70));
        allPlayers.add(new Player("GG Jackson", 45, 680, 55, 192, 48));
        allPlayers.add(new Player("Santi Aldama", 7, 1055, 165, 597, 151));
        allPlayers.add(new Player("John Konchar", 46, 1289, 381, 1178, 246));

        // Indiana Pacers
        allPlayers.add(new Player("Tyrese Haliburton", 0, 4768, 2419, 1059, 281));
        allPlayers.add(new Player("Pascal Siakam", 43, 9820, 2088, 3866, 510));
        allPlayers.add(new Player("Myles Turner", 33, 8439, 747, 3902, 563));
        allPlayers.add(new Player("Bennedict Mathurin", 0, 2244, 266, 611, 152));
        allPlayers.add(new Player("Andrew Nembhard", 2, 1324, 574, 401, 146));
        allPlayers.add(new Player("Aaron Nesmith", 23, 1785, 219, 659, 207));
        allPlayers.add(new Player("Jarace Walker", 5, 246, 78, 237, 63));
        allPlayers.add(new Player("Obi Toppin", 1, 2092, 238, 878, 283));
        allPlayers.add(new Player("T.J. McConnell", 9, 5321, 3073, 1851, 578));
        allPlayers.add(new Player("Jalen Smith", 25, 1526, 137, 959, 182));

        // Houston Rockets
        allPlayers.add(new Player("Alperen Sengun", 28, 2420, 570, 1421, 180));
        allPlayers.add(new Player("Jalen Green", 4, 4426, 803, 856, 223));
        allPlayers.add(new Player("Fred VanVleet", 5, 7872, 2901, 2008, 501));
        allPlayers.add(new Player("Jabari Smith Jr.", 10, 2055, 207, 1162, 158));
        allPlayers.add(new Player("Dillon Brooks", 9, 7552, 977, 2110, 483));
        allPlayers.add(new Player("Amen Thompson", 1, 608, 161, 435, 62));
        allPlayers.add(new Player("Cam Whitmore", 7, 514, 29, 161, 42));
        allPlayers.add(new Player("Tari Eason", 17, 762, 94, 490, 82));
        allPlayers.add(new Player("Jae'Sean Tate", 8, 2376, 529, 1157, 212));
        allPlayers.add(new Player("Jeff Green", 32, 11311, 1188, 3816, 1184));

        // San Antonio Spurs
        allPlayers.add(new Player("Victor Wembanyama", 1, 1522, 274, 755, 71));
        allPlayers.add(new Player("Devin Vassell", 24, 3058, 649, 1134, 232));
        allPlayers.add(new Player("Jeremy Sochan", 10, 1423, 401, 719, 130));
        allPlayers.add(new Player("Keldon Johnson", 3, 5691, 768, 1695, 319));
        allPlayers.add(new Player("Tre Jones", 33, 1600, 831, 578, 206));
        allPlayers.add(new Player("Zach Collins", 23, 1856, 392, 1188, 230));
        allPlayers.add(new Player("Malaki Branham", 22, 1318, 240, 298, 142));
        allPlayers.add(new Player("Blake Wesley", 14, 281, 120, 102, 95));
        allPlayers.add(new Player("Julian Champagnie", 30, 452, 101, 196, 92));
        allPlayers.add(new Player("Sandro Mamukelashvili", 54, 725, 148, 510, 132));

        // Orlando Magic
        allPlayers.add(new Player("Paolo Banchero", 5, 2969, 706, 1195, 152));
        allPlayers.add(new Player("Franz Wagner", 22, 3604, 696, 1056, 231));
        allPlayers.add(new Player("Jalen Suggs", 4, 1801, 582, 607, 172));
        allPlayers.add(new Player("Wendell Carter Jr.", 34, 4920, 940, 3609, 318));
        allPlayers.add(new Player("Cole Anthony", 50, 2795, 878, 1003, 213));
        allPlayers.add(new Player("Moritz Wagner", 21, 2379, 365, 1222, 277));
        allPlayers.add(new Player("Jonathan Isaac", 1, 1289, 129, 699, 147));
        allPlayers.add(new Player("Markelle Fultz", 20, 3123, 1395, 856, 255));
        allPlayers.add(new Player("Gary Harris", 14, 6934, 1176, 1668, 563));
        allPlayers.add(new Player("Joe Ingles", 7, 5716, 2375, 1993, 715));

        // Detroit Pistons
        allPlayers.add(new Player("Cade Cunningham", 2, 2404, 765, 718, 137));
        allPlayers.add(new Player("Jaden Ivey", 23, 2197, 638, 562, 151));
        allPlayers.add(new Player("Jalen Duren", 0, 1197, 140, 1205, 129));
        allPlayers.add(new Player("Ausar Thompson", 9, 550, 118, 405, 63));
        allPlayers.add(new Player("Bojan Bogdanovic", 44, 11821, 1313, 2901, 731)); // Duplikat? Ada di Knicks juga
        allPlayers.add(new Player("Isaiah Stewart", 28, 2697, 342, 2291, 269));
        allPlayers.add(new Player("Simone Fontecchio", 19, 747, 126, 292, 118));
        allPlayers.add(new Player("Quentin Grimes", 6, 1386, 235, 412, 183));
        allPlayers.add(new Player("Marcus Sasser", 25, 608, 253, 116, 71));
        allPlayers.add(new Player("James Wiseman", 13, 1238, 109, 649, 125));

        // Charlotte Hornets
        allPlayers.add(new Player("LaMelo Ball", 1, 3328, 1287, 1056, 162));
        allPlayers.add(new Player("Brandon Miller", 24, 1277, 179, 315, 74));
        allPlayers.add(new Player("Miles Bridges", 0, 5691, 1025, 2361, 349));
        allPlayers.add(new Player("Mark Williams", 5, 698, 58, 517, 62));
        allPlayers.add(new Player("Grant Williams", 2, 2588, 442, 1342, 313));
        allPlayers.add(new Player("Cody Martin", 11, 1195, 453, 679, 196));
        allPlayers.add(new Player("Nick Richards", 14, 1481, 130, 1118, 228));
        allPlayers.add(new Player("Tre Mann", 23, 1459, 292, 421, 169));
        allPlayers.add(new Player("Vasilije Micic", 29, 213, 131, 57, 43));
        allPlayers.add(new Player("P.J. Washington", 25, 4875, 874, 2197, 378)); // Duplikat? Ada di Mavs juga

        // Portland Trail Blazers
        allPlayers.add(new Player("Deandre Ayton", 2, 6632, 792, 4272, 395));
        allPlayers.add(new Player("Anfernee Simons", 1, 4820, 1060, 946, 332));
        allPlayers.add(new Player("Scoot Henderson", 0, 813, 319, 172, 62));
        allPlayers.add(new Player("Jerami Grant", 9, 8769, 999, 2988, 624));
        allPlayers.add(new Player("Shaedon Sharpe", 17, 1205, 217, 368, 112));
        allPlayers.add(new Player("Matisse Thybulle", 4, 1484, 381, 747, 345));
        allPlayers.add(new Player("Jabari Walker", 34, 698, 70, 422, 129));
        allPlayers.add(new Player("Toumani Camara", 33, 532, 88, 340, 70));
        allPlayers.add(new Player("Kris Murray", 8, 434, 91, 249, 62));
        allPlayers.add(new Player("Malcolm Brogdon", 11, 7708, 2514, 2372, 470));

        // Washington Wizards
        allPlayers.add(new Player("Kyle Kuzma", 33, 9168, 1210, 3349, 521));
        allPlayers.add(new Player("Jordan Poole", 13, 4975, 1073, 856, 321));
        allPlayers.add(new Player("Deni Avdija", 8, 2341, 597, 1433, 283));
        allPlayers.add(new Player("Tyus Jones", 5, 4212, 2697, 1197, 566));
        allPlayers.add(new Player("Bilal Coulibaly", 0, 501, 102, 256, 63));
        allPlayers.add(new Player("Corey Kispert", 24, 1726, 211, 447, 213));
        allPlayers.add(new Player("Marvin Bagley III", 35, 3405, 250, 1894, 286));
        allPlayers.add(new Player("Richaun Holmes", 22, 4218, 443, 2611, 458));
        allPlayers.add(new Player("Landry Shamet", 14, 2999, 564, 593, 360));
        allPlayers.add(new Player("Johnny Davis", 1, 355, 93, 147, 78));

        // Toronto Raptors
        allPlayers.add(new Player("Scottie Barnes", 4, 3241, 1042, 1698, 214));
        allPlayers.add(new Player("RJ Barrett", 9, 6429, 978, 1818, 329));
        allPlayers.add(new Player("Immanuel Quickley", 5, 3571, 882, 946, 290));
        allPlayers.add(new Player("Jakob Poeltl", 19, 4400, 935, 3968, 540));
        allPlayers.add(new Player("Kelly Olynyk", 41, 7203, 1421, 3754, 735));
        allPlayers.add(new Player("Gary Trent Jr.", 33, 4918, 621, 1137, 371));
        allPlayers.add(new Player("Bruce Brown", 11, 3180, 989, 1618, 381));
        allPlayers.add(new Player("Gradey Dick", 1, 495, 65, 131, 60));
        allPlayers.add(new Player("Ochai Agbaji", 30, 706, 126, 244, 137));
        allPlayers.add(new Player("Chris Boucher", 25, 3154, 280, 1863, 337));

        // Utah Jazz
        allPlayers.add(new Player("Lauri Markkanen", 23, 7552, 657, 3326, 440));
        allPlayers.add(new Player("Collin Sexton", 2, 6571, 1242, 1121, 318));
        allPlayers.add(new Player("Walker Kessler", 24, 690, 69, 622, 76));
        allPlayers.add(new Player("John Collins", 20, 7150, 721, 3719, 440));
        allPlayers.add(new Player("Keyonte George", 3, 893, 329, 210, 75));
        allPlayers.add(new Player("Jordan Clarkson", 0, 11771, 2217, 2697, 721));
        allPlayers.add(new Player("Taylor Hendricks", 0, 303, 33, 144, 40));
        allPlayers.add(new Player("Brice Sensabaugh", 8, 221, 99, 102, 32));
        allPlayers.add(new Player("Talen Horton-Tucker", 5, 2331, 638, 770, 230));
        allPlayers.add(new Player("Luka Samanic", 19, 521, 80, 312, 80));


        // ==================== SORTING TIM BERDASARKAN WINS ====================

        // Tampilkan data sebelum diurutkan
        teams.printTable("# Buatlah output dibawah ini dengan java programming language, diberikan data 30 tim NBA");

        // Reset counters dan urutkan menggunakan QuickSort
        SortUtils.resetCounters();
        long startTimeTeamSort = System.nanoTime();
        SortUtils.quickSortTeams(teams, 0, teams.size - 1);
        long elapsedTimeTeamSort = System.nanoTime() - startTimeTeamSort;

        // Tampilkan data setelah diurutkan
        System.out.println("**Urutkan team berdasarkan jumlah kemenangan menggunakan quicksort**");
        System.out.println();
        System.out.println("---");
        System.out.println();
        teams.printTable("## Diurutkan Berdasarkan Jumlah Kemenangan");

        // ==================== TAMPILKAN SEMUA PEMAIN (300 DATA) ====================

        // Tampilkan semua pemain (BELUM DIURUTKAN)
        System.out.println("# SEMUA PEMAIN DARI 30 TIM (BELUM DIURUTKAN)");
        System.out.println();
        allPlayers.printAllPlayersCombined();

        // ==================== SORTING SEMUA PEMAIN (MERGE SORT) ====================

        // Buat salinan list untuk Merge Sort (karena list akan dimodifikasi)
        PlayerLinkedList allPlayersMergeSort = allPlayers.copy();

SortUtils.resetCounters(); // Reset buat Merge Sort
long startTimeMerge = System.nanoTime();
SortUtils.mergeSortPlayers(allPlayersMergeSort, 0, allPlayersMergeSort.size - 1);
long elapsedTimeMerge = System.nanoTime() - startTimeMerge;

// !! TAMBAHKAN INI: SIMPAN HASIL MERGE SORT !!
int mergeRecursive = SortUtils.mergeSortRecursiveCount;
int mergeCompare = SortUtils.mergeComparisonCount;

System.out.println("# SEMUA PEMAIN DIURUTKAN BERDASARKAN PPG (MENGGUNAKAN MERGE SORT)");
        System.out.println();
        allPlayersMergeSort.printAllPlayersSortedByPPG("Merge Sort");
        System.out.println("\nElapsed Time is " + (elapsedTimeMerge / 1000000.0) + " msec");
        System.out.println();

        // ==================== SORTING SEMUA PEMAIN (QUICK SORT) ====================

        // Buat salinan list untuk Quick Sort (dari data asli, BUKAN data yg sudah di-sort)
        PlayerLinkedList allPlayersQuickSort = allPlayers.copy();

        SortUtils.resetCounters(); // Reset buat Quick Sort
        long startTimeQuick = System.nanoTime();
        SortUtils.quickSortPlayers(allPlayersQuickSort, 0, allPlayersQuickSort.size - 1);
        long elapsedTimeQuick = System.nanoTime() - startTimeQuick;

// !! TAMBAHKAN INI: SIMPAN HASIL QUICK SORT !!
        int quickRecursive = SortUtils.quickSortRecursiveCount;
        int quickCompare = SortUtils.quickComparisonCount;
        int quickSwap = SortUtils.quickSwapCount;

        System.out.println("# SEMUA PEMAIN DIURUTKAN BERDASARKAN PPG (MENGGUNAKAN QUICK SORT)");
        System.out.println();
        allPlayersQuickSort.printAllPlayersSortedByPPG("Quick Sort");
        System.out.println("\nElapsed Time is " + (elapsedTimeQuick / 1000000.0) + " msec");
        System.out.println();

        // ==================== PENCARIAN PEMAIN ====================
        // Kita akan cari pemain dari 300 data. Misalnya, Joel Embiid (PPG ~29.95)

        double targetPPG = 29.95; // Target: Joel Embiid

        // Linear Search (Gunakan list 'allPlayers' yang masih acak/original)
        int[] linearSearchCount = {0};
        System.out.println("Mencari Pemain dengan PPG " + targetPPG + " Menggunakan Linear Search (Data Acak)");
        long startTimeLinear = System.nanoTime();
        // Gunakan 'allPlayers' (list asli yang acak)
        Player foundPlayerLinear = allPlayers.linearSearch(targetPPG, linearSearchCount);
        long elapsedTimeLinear = System.nanoTime() - startTimeLinear;

        if (foundPlayerLinear != null) {
            System.out.println("Ditemukan Pemain: " + foundPlayerLinear.playerName);
        } else {
            System.out.println("Pemain tidak ditemukan");
        }
        System.out.println("Elapsed Time is " + (elapsedTimeLinear / 1000000.0) + " msec");
        System.out.println();

        // Binary Search (Gunakan list yang sudah di-sort, misal 'allPlayersQuickSort')
        int[] binarySearchCount = {0};
        System.out.println("Mencari Pemain dengan PPG " + targetPPG + " Menggunakan Binary Search (Data Terurut)");
        long startTimeBinary = System.nanoTime();
        // Gunakan 'allPlayersQuickSort' (list yang sudah terurut)
        Player foundPlayerBinary = allPlayersQuickSort.binarySearch(targetPPG, binarySearchCount);
        long elapsedTimeBinary = System.nanoTime() - startTimeBinary;

        if (foundPlayerBinary != null) {
            System.out.println("Ditemukan Pemain: " + foundPlayerBinary.playerName);
        } else {
            System.out.println("Pemain tidak ditemukan");
        }
        System.out.println("Elapsed Time is " + (elapsedTimeBinary / 1000000.0) + " msec");
        System.out.println();

        // ==================== PENCARIAN KANDIDAT MVP ====================
        // Kita gunakan list yang sudah di-sort, misal 'allPlayersQuickSort'

        double minPPG = 23.3; // Target MVP sama seperti modul

        System.out.println("# MENCARI KANDIDAT MVP BERDASARKAN PPG ≥ " + minPPG);
        System.out.println();

        long startTimeMVPSearch = System.nanoTime();
        // Gunakan 'allPlayersQuickSort' (list yang sudah terurut)
        PlayerLinkedList mvpCandidates = allPlayersQuickSort.findMVPCandidates(minPPG);
        long elapsedTimeMVPSearch = System.nanoTime() - startTimeMVPSearch;

        mvpCandidates.printMVPCandidates();
        System.out.println("Elapsed Time is " + (elapsedTimeMVPSearch / 1000000.0) + " msec");
        System.out.println();

        // ==================== ANALISIS KOMPLEKSITAS ====================
        // Catatan: Counters (Recursive, Comparison, Swap) untuk Merge dan Quick
        // akan di-reset oleh SortUtils.resetCounters() sebelum setiap pemanggilan sort.
        // Analisis di bawah ini akan mengambil counters dari EKSEKUSI QUICK SORT TERAKHIR.

        SortUtils.printAnalysisResults(
        elapsedTimeMerge / 1000000.0, mergeRecursive, mergeCompare, // Data Merge Sort
        elapsedTimeQuick / 1000000.0, quickRecursive, quickCompare, quickSwap, // Data Quick Sort
        elapsedTimeLinear / 1000000.0, linearSearchCount[0], // Data Linear
        elapsedTimeBinary / 1000000.0, binarySearchCount[0], // Data Binary
        elapsedTimeMVPSearch / 1000000.0 // Data MVP
);
    }
}