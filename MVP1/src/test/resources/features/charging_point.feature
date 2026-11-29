Feature: EP-02 Charging Point
  As Owner, I want to manage the Charging Points and their Operating Status,
  so that Customers can charge at working Charging Points.

  # Step Task: manage Charging Points (Owner)

  Rule: US-05 As Owner, I want to create Charging Point (AC/DC) at Charging Station, so that Customers can charge their Electric Vehicles at this Charging Station.

    Background:
      Given the Charging Network has the following Charging Stations:
        | stationId | name                    | address                           |
        | 1         | Wien Hauptbahnhof       | Am Hauptbahnhof 1, 1100 Wien      |
        | 2         | Wien Praterstern        | Praterstern 1, 1020 Wien          |
        | 3         | FH Technikum Wien       | Höchstädtplatz 6, 1200 Wien       |
        | 4         | Wien Westbahnhof        | Europaplatz 2, 1150 Wien          |
        | 5         | Donauzentrum            | Wagramer Straße 94, 1220 Wien     |
        | 6         | Shopping City Süd       | Vösendorf Süd 1, 2334 Vösendorf   |
        | 7         | St. Pölten Hauptbahnhof | Bahnhofplatz 1, 3100 St. Pölten   |
        | 8         | Linz Hauptbahnhof       | Bahnhofplatz 3, 4020 Linz         |
        | 9         | Graz Hauptbahnhof       | Europaplatz 4, 8020 Graz          |
        | 10        | Salzburg Hauptbahnhof   | Südtiroler Platz 1, 5020 Salzburg |

    Scenario Outline: Owner creates an <chargingMode> Charging Point at a Charging Station
      When the Owner creates Charging Point <chargingPointId> with Charging Mode <chargingMode> at Charging Station <stationId>
      Then Charging Station <stationId> has 1 Charging Point
      And Charging Point <chargingPointId> at Charging Station <stationId> has Charging Mode <chargingMode> and Operating Status AVAILABLE

      Examples:
        | stationId | chargingPointId | chargingMode |
        | 1         | 101             | AC           |
        | 1         | 102             | DC           |
        | 3         | 303             | DC           |
        | 5         | 501             | AC           |
        | 7         | 702             | DC           |
        | 10        | 1001            | AC           |

    Scenario: Owner equips all 10 Charging Stations with 2 to 5 Charging Points
      When the Owner creates the following Charging Points:
        | stationId | chargingPointId | chargingMode |
        | 1         | 101             | AC           |
        | 1         | 102             | DC           |
        | 1         | 103             | DC           |
        | 2         | 201             | AC           |
        | 2         | 202             | AC           |
        | 3         | 301             | AC           |
        | 3         | 302             | AC           |
        | 3         | 303             | DC           |
        | 3         | 304             | DC           |
        | 4         | 401             | AC           |
        | 4         | 402             | DC           |
        | 5         | 501             | AC           |
        | 5         | 502             | AC           |
        | 5         | 503             | AC           |
        | 5         | 504             | DC           |
        | 5         | 505             | DC           |
        | 6         | 601             | AC           |
        | 6         | 602             | DC           |
        | 6         | 603             | DC           |
        | 7         | 701             | AC           |
        | 7         | 702             | DC           |
        | 8         | 801             | AC           |
        | 8         | 802             | AC           |
        | 8         | 803             | DC           |
        | 9         | 901             | AC           |
        | 9         | 902             | DC           |
        | 9         | 903             | DC           |
        | 9         | 904             | DC           |
        | 10        | 1001            | AC           |
        | 10        | 1002            | DC           |
      Then the Charging Stations have the following number of Charging Points:
        | stationId | count |
        | 1         | 3     |
        | 2         | 2     |
        | 3         | 4     |
        | 4         | 2     |
        | 5         | 5     |
        | 6         | 3     |
        | 7         | 2     |
        | 8         | 3     |
        | 9         | 4     |
        | 10        | 2     |
      And all Charging Points have Operating Status AVAILABLE

    Scenario: Owner cannot create a 6th Charging Point at a Charging Station
      Given the following Charging Points exist:
        | stationId | chargingPointId | chargingMode |
        | 5         | 501             | AC           |
        | 5         | 502             | AC           |
        | 5         | 503             | AC           |
        | 5         | 504             | DC           |
        | 5         | 505             | DC           |
      When the Owner creates Charging Point 506 with Charging Mode AC at Charging Station 5
      Then the creation is rejected with the message "Charging Station 5 already has 5 Charging Points"
      And Charging Station 5 has 5 Charging Points

    Scenario: Owner cannot create a Charging Point with an already used Charging Point ID
      Given the following Charging Points exist:
        | stationId | chargingPointId | chargingMode |
        | 1         | 101             | AC           |
        | 1         | 102             | DC           |
        | 1         | 103             | DC           |
      When the Owner creates Charging Point 101 with Charging Mode DC at Charging Station 1
      Then the creation is rejected with the message "Charging Point 101 already exists"
      And Charging Station 1 has 3 Charging Points
      And Charging Point 101 at Charging Station 1 has Charging Mode AC and Operating Status AVAILABLE

    Scenario: Owner cannot create a Charging Point at a Charging Station that does not exist
      When the Owner creates Charging Point 9901 with Charging Mode AC at Charging Station 99
      Then the creation is rejected with the message "Charging Station 99 does not exist"
      And the Charging Network contains 10 Charging Stations

  Rule: US-06 As Owner, I want to read Charging Points of Charging Station, so that I know which Charging Points and Charging Modes each Charging Station offers.

    Background:
      Given the Charging Network has the following Charging Stations:
        | stationId | name                    | address                           |
        | 1         | Wien Hauptbahnhof       | Am Hauptbahnhof 1, 1100 Wien      |
        | 2         | Wien Praterstern        | Praterstern 1, 1020 Wien          |
        | 3         | FH Technikum Wien       | Höchstädtplatz 6, 1200 Wien       |
        | 4         | Wien Westbahnhof        | Europaplatz 2, 1150 Wien          |
        | 5         | Donauzentrum            | Wagramer Straße 94, 1220 Wien     |
        | 6         | Shopping City Süd       | Vösendorf Süd 1, 2334 Vösendorf   |
        | 7         | St. Pölten Hauptbahnhof | Bahnhofplatz 1, 3100 St. Pölten   |
        | 8         | Linz Hauptbahnhof       | Bahnhofplatz 3, 4020 Linz         |
        | 9         | Graz Hauptbahnhof       | Europaplatz 4, 8020 Graz          |
        | 10        | Salzburg Hauptbahnhof   | Südtiroler Platz 1, 5020 Salzburg |
      And the following Charging Points exist:
        | stationId | chargingPointId | chargingMode |
        | 1         | 101             | AC           |
        | 1         | 102             | DC           |
        | 1         | 103             | DC           |
        | 2         | 201             | AC           |
        | 2         | 202             | AC           |
        | 3         | 301             | AC           |
        | 3         | 302             | AC           |
        | 3         | 303             | DC           |
        | 3         | 304             | DC           |
        | 4         | 401             | AC           |
        | 4         | 402             | DC           |
        | 5         | 501             | AC           |
        | 5         | 502             | AC           |
        | 5         | 503             | AC           |
        | 5         | 504             | DC           |
        | 5         | 505             | DC           |
        | 6         | 601             | AC           |
        | 6         | 602             | DC           |
        | 6         | 603             | DC           |
        | 7         | 701             | AC           |
        | 7         | 702             | DC           |
        | 8         | 801             | AC           |
        | 8         | 802             | AC           |
        | 8         | 803             | DC           |
        | 9         | 901             | AC           |
        | 9         | 902             | DC           |
        | 9         | 903             | DC           |
        | 9         | 904             | DC           |
        | 10        | 1001            | AC           |
        | 10        | 1002            | DC           |

    Scenario Outline: Owner reads the Charging Points of Charging Station <stationId>
      When the Owner reads the Charging Points of Charging Station <stationId>
      Then the Owner sees <count> Charging Points
      And <ac> of them have Charging Mode AC and <dc> have Charging Mode DC

      Examples:
        | stationId | count | ac | dc |
        | 1         | 3     | 1  | 2  |
        | 2         | 2     | 2  | 0  |
        | 3         | 4     | 2  | 2  |
        | 4         | 2     | 1  | 1  |
        | 5         | 5     | 3  | 2  |
        | 6         | 3     | 1  | 2  |
        | 7         | 2     | 1  | 1  |
        | 8         | 3     | 2  | 1  |
        | 9         | 4     | 1  | 3  |
        | 10        | 2     | 1  | 1  |

    Scenario: Owner reads the Charging Point IDs and Charging Modes of Charging Station 3
      When the Owner reads the Charging Points of Charging Station 3
      Then the Owner sees the Charging Points in this order:
        | chargingPointId | chargingMode | operatingStatus |
        | 301             | AC           | AVAILABLE       |
        | 302             | AC           | AVAILABLE       |
        | 303             | DC           | AVAILABLE       |
        | 304             | DC           | AVAILABLE       |

    Scenario Outline: Owner reads a single Charging Point by its Charging Point ID
      When the Owner reads Charging Point <chargingPointId>
      Then the Owner sees Charging Point <chargingPointId> with Charging Mode <chargingMode>

      Examples:
        | chargingPointId | chargingMode |
        | 102             | DC           |
        | 504             | DC           |
        | 801             | AC           |

    Scenario: Owner reads a Charging Point that does not exist
      When the Owner reads Charging Point 9999
      Then no Charging Point is found

  # Step Task: manage Operating Status (Owner)

  Rule: US-09 As Owner, I want to set Charging Point Out of Order, so that Customers do not try to use a defective Charging Point.

    Background:
      Given the Charging Network has the following Charging Stations:
        | stationId | name                    | address                           |
        | 1         | Wien Hauptbahnhof       | Am Hauptbahnhof 1, 1100 Wien      |
        | 2         | Wien Praterstern        | Praterstern 1, 1020 Wien          |
        | 3         | FH Technikum Wien       | Höchstädtplatz 6, 1200 Wien       |
        | 4         | Wien Westbahnhof        | Europaplatz 2, 1150 Wien          |
        | 5         | Donauzentrum            | Wagramer Straße 94, 1220 Wien     |
        | 6         | Shopping City Süd       | Vösendorf Süd 1, 2334 Vösendorf   |
        | 7         | St. Pölten Hauptbahnhof | Bahnhofplatz 1, 3100 St. Pölten   |
        | 8         | Linz Hauptbahnhof       | Bahnhofplatz 3, 4020 Linz         |
        | 9         | Graz Hauptbahnhof       | Europaplatz 4, 8020 Graz          |
        | 10        | Salzburg Hauptbahnhof   | Südtiroler Platz 1, 5020 Salzburg |
      And the following Charging Points exist:
        | stationId | chargingPointId | chargingMode |
        | 1         | 101             | AC           |
        | 1         | 102             | DC           |
        | 1         | 103             | DC           |
        | 2         | 201             | AC           |
        | 2         | 202             | AC           |
        | 3         | 301             | AC           |
        | 3         | 302             | AC           |
        | 3         | 303             | DC           |
        | 3         | 304             | DC           |
        | 4         | 401             | AC           |
        | 4         | 402             | DC           |
        | 5         | 501             | AC           |
        | 5         | 502             | AC           |
        | 5         | 503             | AC           |
        | 5         | 504             | DC           |
        | 5         | 505             | DC           |
        | 6         | 601             | AC           |
        | 6         | 602             | DC           |
        | 6         | 603             | DC           |
        | 7         | 701             | AC           |
        | 7         | 702             | DC           |
        | 8         | 801             | AC           |
        | 8         | 802             | AC           |
        | 8         | 803             | DC           |
        | 9         | 901             | AC           |
        | 9         | 902             | DC           |
        | 9         | 903             | DC           |
        | 9         | 904             | DC           |
        | 10        | 1001            | AC           |
        | 10        | 1002            | DC           |

    Scenario Outline: Owner sets a Charging Point Out of Order
      When the Owner sets Charging Point <chargingPointId> Out of Order
      Then Charging Point <chargingPointId> has Operating Status OUT_OF_ORDER
      And the other Charging Points at Charging Station <stationId> stay AVAILABLE after changing Charging Point <chargingPointId>

      Examples:
        | stationId | chargingPointId |
        | 1         | 101             |
        | 3         | 303             |
        | 10        | 1002            |

    Scenario: Owner cannot set a missing Charging Point Out of Order
      When the Owner sets Charging Point 999 Out of Order
      Then the Operating Status change is rejected with the message "Charging Point 999 does not exist"
      And all Charging Points have Operating Status AVAILABLE

  Rule: US-10 As Owner, I want to set Charging Point Available, so that a repaired Charging Point can be used again.

    Background:
      Given the Charging Network has the following Charging Stations:
        | stationId | name                    | address                           |
        | 1         | Wien Hauptbahnhof       | Am Hauptbahnhof 1, 1100 Wien      |
        | 2         | Wien Praterstern        | Praterstern 1, 1020 Wien          |
        | 3         | FH Technikum Wien       | Höchstädtplatz 6, 1200 Wien       |
        | 4         | Wien Westbahnhof        | Europaplatz 2, 1150 Wien          |
        | 5         | Donauzentrum            | Wagramer Straße 94, 1220 Wien     |
        | 6         | Shopping City Süd       | Vösendorf Süd 1, 2334 Vösendorf   |
        | 7         | St. Pölten Hauptbahnhof | Bahnhofplatz 1, 3100 St. Pölten   |
        | 8         | Linz Hauptbahnhof       | Bahnhofplatz 3, 4020 Linz         |
        | 9         | Graz Hauptbahnhof       | Europaplatz 4, 8020 Graz          |
        | 10        | Salzburg Hauptbahnhof   | Südtiroler Platz 1, 5020 Salzburg |
      And the following Charging Points exist:
        | stationId | chargingPointId | chargingMode |
        | 1         | 101             | AC           |
        | 1         | 102             | DC           |
        | 1         | 103             | DC           |
        | 2         | 201             | AC           |
        | 2         | 202             | AC           |
        | 3         | 301             | AC           |
        | 3         | 302             | AC           |
        | 3         | 303             | DC           |
        | 3         | 304             | DC           |
        | 4         | 401             | AC           |
        | 4         | 402             | DC           |
        | 5         | 501             | AC           |
        | 5         | 502             | AC           |
        | 5         | 503             | AC           |
        | 5         | 504             | DC           |
        | 5         | 505             | DC           |
        | 6         | 601             | AC           |
        | 6         | 602             | DC           |
        | 6         | 603             | DC           |
        | 7         | 701             | AC           |
        | 7         | 702             | DC           |
        | 8         | 801             | AC           |
        | 8         | 802             | AC           |
        | 8         | 803             | DC           |
        | 9         | 901             | AC           |
        | 9         | 902             | DC           |
        | 9         | 903             | DC           |
        | 9         | 904             | DC           |
        | 10        | 1001            | AC           |
        | 10        | 1002            | DC           |

    Scenario Outline: Owner sets a repaired Charging Point Available again
      Given Charging Point <chargingPointId> is Out of Order
      When the Owner sets Charging Point <chargingPointId> Available
      Then Charging Point <chargingPointId> has Operating Status AVAILABLE

      Examples:
        | chargingPointId |
        | 102             |
        | 301             |
        | 1002            |

    Scenario: Available Charging Point stays Available
      Given Charging Point 101 has Operating Status AVAILABLE
      When the Owner sets Charging Point 101 Available
      Then Charging Point 101 has Operating Status AVAILABLE
