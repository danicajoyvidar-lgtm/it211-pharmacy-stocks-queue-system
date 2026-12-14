# it211-pharmacy-stocks-queue-system
# Pharmacy Queue and Medicine System

A Java console application for managing pharmacy customer queues and medicine inventory. Customers can get a queue ticket and check its status or medicine availability. Staff can call the next customer, manage stock, and review low-stock and expiration alerts.

## Requirements

- JDK 17 or later
- A terminal opened in the project folder

## Setup and run

The application loads its rules from `rule-config.properties` in the current working directory. Create that file in the project folder before starting the app. For example:

```properties
# Queue calling order: priority-first or regular-first
queue=priority-first

# Maximum number of waiting or currently served customers
queue.capacity=50

# Low-stock rule: minimum, out-of-stock, or fixed-threshold
lowStock=minimum
lowStock.threshold=10

# Expiry rule: days-before or already-expired
expiry=days-before
expiry.days=30
```

Compile all Java source files and start the program from that folder:

```sh
javac *.java
java Main
```

The demo staff credentials are `admin` / `admin123`.

To load a configuration file at a different path, pass the `pharmacy.rules.config` system property:

```sh
java -Dpharmacy.rules.config=path/to/rule-config.properties Main
```

## Features

### Customer menu

- Register for a queue ticket. Senior citizens, people with disabilities (PWD), and pregnant customers are registered in the priority lane when an eligibility option is selected.
- Look up a ticket by its number (for example, `R-001` or `P-001`) and check how many customers are ahead.
- Search medicine availability by name.
- View the current serving number and the public queue board.

### Staff dashboard

- View queue records and call the next customer.
- View, add, and update medicine inventory.
- Check low-stock and expiration alerts, with behavior selected by the configuration file.
- Search inventory by medicine name.

The app starts with three sample medicines. Queue records and inventory changes are kept in memory and reset when the program exits; there is no database or file-based inventory storage.

## Validation demo

`ValidationTest` is a small standalone validation demo. To compile and run it:

```sh
javac *.java
java ValidationTest
```

## Project structure

The source files are organized around the console entry point (`Main`), application facade (`PharmacyApplication`), queue and ticket management, medicine inventory, configurable alert and calling rules, and validation. All classes currently use the default Java package.
