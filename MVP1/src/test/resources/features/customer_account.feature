Feature: EP-03 Customer Account
  As Customer, I want to register and manage my Customer Account,
  so that I can use the Charging Network.

  # Step Task: register Customer Account (Customer)

  Rule: US-12 As Customer, I want to register Customer Account, so that I am allowed to charge in the Charging Network.

    Scenario Outline: Customer registers a Customer Account
      When the Customer registers with ID <customerId>, name "<name>" and E-Mail "<email>"
      Then Customer <customerId> is registered with name "<name>", E-Mail "<email>" and Balance 0.00

      Examples:
        | customerId | name         | email                   |
        | 1          | Anna Huber   | anna.huber@example.at   |
        | 2          | Lukas Gruber | lukas.gruber@example.at |
        | 3          | Sophie Bauer | sophie.bauer@example.at |
        | 4          | David Wagner | david.wagner@example.at |
        | 5          | Mia Steiner  | mia.steiner@example.at  |

    Scenario: Registration rejects an already used Customer ID
      Given the following Customers are registered:
        | customerId | name       | email                 |
        | 1          | Anna Huber | anna.huber@example.at |
      When the Customer registers with ID 1, name "Lukas Gruber" and E-Mail "lukas.gruber@example.at"
      Then the creation is rejected with the message "Customer 1 already exists"
      And Customer 1 is registered with name "Anna Huber", E-Mail "anna.huber@example.at" and Balance 0.00

    Scenario: Registration rejects an already used E-Mail
      Given the following Customers are registered:
        | customerId | name       | email                 |
        | 1          | Anna Huber | anna.huber@example.at |
      When the Customer registers with ID 2, name "Lukas Gruber" and E-Mail "anna.huber@example.at"
      Then the creation is rejected with the message "E-Mail anna.huber@example.at is already registered"
      And Customer 2 is not registered

    Scenario Outline: Registration rejects <invalidData>
      When the Customer registers with ID 1, name "<name>" and E-Mail "<email>"
      Then the creation is rejected with the message "<message>"
      And Customer 1 is not registered

      Examples:
        | invalidData      | name       | email                 | message                            |
        | a missing name   |            | anna.huber@example.at | Name of Customer is required       |
        | a missing E-Mail | Anna Huber |                       | Valid E-Mail of Customer is required |
        | an invalid E-Mail| Anna Huber | anna.huber.example.at | Valid E-Mail of Customer is required |

  Rule: US-13 As Customer, I want to read Customer Account, so that I can check my registered data.

    Background:
      Given the following Customers are registered:
        | customerId | name         | email                   |
        | 1          | Anna Huber   | anna.huber@example.at   |
        | 2          | Lukas Gruber | lukas.gruber@example.at |
        | 3          | Sophie Bauer | sophie.bauer@example.at |
        | 4          | David Wagner | david.wagner@example.at |
        | 5          | Mia Steiner  | mia.steiner@example.at  |

    Scenario Outline: Customer reads own Customer Account
      When the Customer reads Customer Account <customerId>
      Then the Customer sees name "<name>", E-Mail "<email>" and Balance 0.00

      Examples:
        | customerId | name         | email                   |
        | 1          | Anna Huber   | anna.huber@example.at   |
        | 2          | Lukas Gruber | lukas.gruber@example.at |
        | 3          | Sophie Bauer | sophie.bauer@example.at |
        | 4          | David Wagner | david.wagner@example.at |
        | 5          | Mia Steiner  | mia.steiner@example.at  |

    Scenario: Customer Account does not exist
      When the Customer reads Customer Account 99
      Then no Customer Account is found

  # Step Task: manage Customers (Owner)

  Rule: US-16 As Owner, I want to read Customers, so that I know who is using my Charging Network.

    Scenario: Owner reads all Customers
      Given the following Customers are registered:
        | customerId | name         | email                   |
        | 1          | Anna Huber   | anna.huber@example.at   |
        | 2          | Lukas Gruber | lukas.gruber@example.at |
        | 3          | Sophie Bauer | sophie.bauer@example.at |
        | 4          | David Wagner | david.wagner@example.at |
        | 5          | Mia Steiner  | mia.steiner@example.at  |
      When the Owner reads all Customers
      Then the Owner sees 5 Customers
      And the Owner sees the Customers in this order:
        | customerId | name         | email                   |
        | 1          | Anna Huber   | anna.huber@example.at   |
        | 2          | Lukas Gruber | lukas.gruber@example.at |
        | 3          | Sophie Bauer | sophie.bauer@example.at |
        | 4          | David Wagner | david.wagner@example.at |
        | 5          | Mia Steiner  | mia.steiner@example.at  |

    Scenario: Owner reads Customers when nobody is registered
      Given no Customers are registered
      When the Owner reads all Customers
      Then the Owner sees 0 Customers
