Feature: EP-01 Charging Station
  As Owner, I want to manage Charging Stations,
  so that I can operate and extend my Charging Network.

  # Step Task: manage Charging Stations (Owner)

  Rule: US-01 As Owner, I want to create Charging Station, so that the Charging Network can grow with new locations.

    Scenario Outline: Owner creates a Charging Station
      Given the Charging Network has no Charging Stations
      When the Owner creates Charging Station <stationId> named "<name>" at "<address>"
      Then the Charging Network contains 1 Charging Station
      And Charging Station <stationId> is named "<name>" and located at "<address>"

      Examples:
        | stationId | name                    | address                                  |
        | 1         | Wien Hauptbahnhof       | Am Hauptbahnhof 1, 1100 Wien             |
        | 2         | Wien Praterstern        | Praterstern 1, 1020 Wien                 |
        | 3         | FH Technikum Wien       | Höchstädtplatz 6, 1200 Wien              |
        | 4         | Wien Westbahnhof        | Europaplatz 2, 1150 Wien                 |
        | 5         | Donauzentrum            | Wagramer Straße 94, 1220 Wien            |
        | 6         | Shopping City Süd       | Vösendorf Süd 1, 2334 Vösendorf          |
        | 7         | St. Pölten Hauptbahnhof | Bahnhofplatz 1, 3100 St. Pölten          |
        | 8         | Linz Hauptbahnhof       | Bahnhofplatz 3, 4020 Linz                |
        | 9         | Graz Hauptbahnhof       | Europaplatz 4, 8020 Graz                 |
        | 10        | Salzburg Hauptbahnhof   | Südtiroler Platz 1, 5020 Salzburg        |

    Scenario: Owner builds up the Charging Network with 10 Charging Stations
      Given the Charging Network has no Charging Stations
      When the Owner creates the following Charging Stations:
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
      Then the Charging Network contains 10 Charging Stations

    Scenario: Owner cannot create a Charging Station with an already used station ID
      Given the Charging Network has no Charging Stations
      And the Owner has created Charging Station 1 named "Wien Hauptbahnhof" at "Am Hauptbahnhof 1, 1100 Wien"
      When the Owner creates Charging Station 1 named "Wien Mitte" at "Landstraßer Hauptstraße 1, 1030 Wien"
      Then the creation is rejected with the message "Charging Station 1 already exists"
      And the Charging Network contains 1 Charging Station
      And Charging Station 1 is named "Wien Hauptbahnhof" and located at "Am Hauptbahnhof 1, 1100 Wien"

    Scenario Outline: Owner cannot create a Charging Station without <missing>
      Given the Charging Network has no Charging Stations
      When the Owner creates Charging Station 11 named "<name>" at "<address>"
      Then the creation is rejected with the message "<message>"
      And the Charging Network contains 0 Charging Stations

      Examples:
        | missing | name       | address                       | message                                 |
        | name    |            | Hauptplatz 1, 7000 Eisenstadt | Name of Charging Station is required    |
        | address | Eisenstadt |                               | Address of Charging Station is required |

  Rule: US-02 As Owner, I want to read Charging Stations, so that I have an overview of all locations of my Charging Network.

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

    Scenario: Owner reads all Charging Stations of the Charging Network
      When the Owner reads all Charging Stations
      Then the Owner sees 10 Charging Stations
      And the Owner sees the Charging Stations in this order:
        | stationId | name                    |
        | 1         | Wien Hauptbahnhof       |
        | 2         | Wien Praterstern        |
        | 3         | FH Technikum Wien       |
        | 4         | Wien Westbahnhof        |
        | 5         | Donauzentrum            |
        | 6         | Shopping City Süd       |
        | 7         | St. Pölten Hauptbahnhof |
        | 8         | Linz Hauptbahnhof       |
        | 9         | Graz Hauptbahnhof       |
        | 10        | Salzburg Hauptbahnhof   |

    Scenario Outline: Owner reads a single Charging Station by its station ID
      When the Owner reads Charging Station <stationId>
      Then the Owner sees Charging Station "<name>" at "<address>"

      Examples:
        | stationId | name                    | address                           |
        | 1         | Wien Hauptbahnhof       | Am Hauptbahnhof 1, 1100 Wien      |
        | 3         | FH Technikum Wien       | Höchstädtplatz 6, 1200 Wien       |
        | 7         | St. Pölten Hauptbahnhof | Bahnhofplatz 1, 3100 St. Pölten   |
        | 10        | Salzburg Hauptbahnhof   | Südtiroler Platz 1, 5020 Salzburg |

    Scenario: Owner reads a Charging Station that does not exist
      When the Owner reads Charging Station 99
      Then no Charging Station is found
