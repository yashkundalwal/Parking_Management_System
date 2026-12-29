# Parking Management System

A console-based parking management system written in Java, built to practise object-oriented programming and low-level system design.

## Features
- Park bikes, cars and trucks in type-specific spots across two floors
- Generate a parking ticket for each vehicle
- Search a parked vehicle by its number
- Hourly billing (partial hours rounded up, minimum 1 hour)
- Pay by cash, UPI or card (simulated)
- Display board updates when a spot is taken or freed
- Prevents the same vehicle number from being parked twice

## Parking Charges
| Vehicle | Rate per hour |
|---|---|
| Bike | Rs. 20 |
| Car | Rs. 50 |
| Truck | Rs. 100 |

## Design Patterns Used
| Pattern | Where it is used |
|---|---|
| Singleton | `ParkingLot` |
| Factory | `VehicleFactory` |
| Strategy | `ParkingStrategy`, `PricingStrategy`, `PaymentStrategy` |
| Observer | `ParkingFloor` notifies `ParkingDisplayBoard` |

## OOP Concepts
Abstraction, inheritance, polymorphism, encapsulation and composition.

## How to Run
Requires JDK 8 or later.

```bash
git clone https://github.com/YOUR_USERNAME/Parking_Management_System.git
cd Parking_Management_System
javac -d out Parking_System.java
java -cp out Parking_System
```

## Menu
```
1 : Park Vehicle
2 : Exit Vehicle
3 : Search Vehicle
4 : Display Parking Lot
5 : Exit
```

## Known Limitations
- Data is stored in memory and lost when the program closes
- Non-numeric input at a menu can crash the program
- Vehicle numbers are case-sensitive and cannot contain spaces
- Weekend pricing is implemented but not yet used

## Future Improvements
- Input validation
- Database storage
- Automatic weekend pricing
- Nearest-spot parking strategy
- Unit tests
