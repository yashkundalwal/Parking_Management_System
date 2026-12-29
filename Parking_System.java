/*
    Parking Lot Automation System

    Step 1  : Create required enums
    Step 2  : Vehicle Heirarchy creators
    Step 3  : VehicleFactory Creation (Factory Patterns)
    Step 4  : ParkingSpot Heirarchy
    Step 5  : ParkingObserver Class
    Step 6  : ParkingFloor Class
    Step 7  : ParkingDisplayBoard(Observer Pattern)
    Step 8  : ParkingStrategy Class(Strategy Pattern)
    Step 9  : PricingStrategy Class(Strategy Pattern)
    Step 10 : PaymentStrategy Class
    Step 11 : ParkingTicket Class
    Step 12 : EntryGate Class
    Step 13 : ExitGate Class
    Step 14 : ParkingLot Class(Singleton)
    Step 15 : Main Class(Controller)
*/

import java.util.*;
import java.time.Duration;
import java.time.LocalDateTime;

/////////////////////////////////////////////////////////////////////////////
//
//                 Controller of Project
//
/////////////////////////////////////////////////////////////////////////////

/*
    1 : Create Parking Lot class

    2 : Create floors 

    3 : Add parking spots

    4 : Display board

    5 : Register observers

    6 : Add floor to parking lot

    7 : Create Entry Exit gates

    8 : Display menu
*/

class Parking_System
{
    public static void main(String A[]) throws Exception
    {
        Scanner sobj = new Scanner(System.in);

        ///////////////////////////////////////////////////////////////////
        //
        //         Create Single Parking Lot Object
        //
        ///////////////////////////////////////////////////////////////////

        ParkingLot parkingLot = ParkingLot.getInstance();

        parkingLot.setParkingLotName("Marvellous Park Engine");

        ///////////////////////////////////////////////////////////////////
        //
        //         Create Multiple floors
        //
        ///////////////////////////////////////////////////////////////////

        // Floor 1
        ParkingFloor floor1 = new ParkingFloor(1);

        // Floor 2
        ParkingFloor floor2 = new ParkingFloor(2);

        ///////////////////////////////////////////////////////////////////
        //
        //         Add Parking Spot
        //
        ///////////////////////////////////////////////////////////////////

        // Floor 1
        floor1.addParkingSpot(new BikeSpot(101));
        floor1.addParkingSpot(new BikeSpot(102));

        floor1.addParkingSpot(new CarSpot(103));
        floor1.addParkingSpot(new CarSpot(104));

        floor1.addParkingSpot(new TruckSpot(105));
        floor1.addParkingSpot(new TruckSpot(106));

        // Floor 2
        floor2.addParkingSpot(new BikeSpot(201));
        floor2.addParkingSpot(new BikeSpot(202));

        floor2.addParkingSpot(new CarSpot(203));
        floor2.addParkingSpot(new CarSpot(204));

        floor2.addParkingSpot(new TruckSpot(205));
        floor2.addParkingSpot(new TruckSpot(206));

        ///////////////////////////////////////////////////////////////////
        //
        //         Create Display Board
        //
        ///////////////////////////////////////////////////////////////////

        // Floor1 Display Board
        ParkingDisplayBoard board1 = new ParkingDisplayBoard(floor1);

        // Floor2 Display Board
        ParkingDisplayBoard board2 = new ParkingDisplayBoard(floor2);

        ///////////////////////////////////////////////////////////////////
        //
        //         Register the Observers
        //
        ///////////////////////////////////////////////////////////////////

        // Register the display board with the observer
        floor1.addObserver(board1);

        floor2.addObserver(board2);

        ///////////////////////////////////////////////////////////////////
        //
        //         Add floors to Parking Lot
        //
        ///////////////////////////////////////////////////////////////////

        parkingLot.addFloors(floor1);
        parkingLot.addFloors(floor2);

        ///////////////////////////////////////////////////////////////////
        //
        //         Create EntryGate and ExitGate
        //
        ///////////////////////////////////////////////////////////////////

        EntryGate entryGate = new EntryGate(1);

        ExitGate exitGate = new ExitGate(1);

        ///////////////////////////////////////////////////////////////////
        //
        //         Display Menu
        //
        ///////////////////////////////////////////////////////////////////

        int choice = 0;

        while(true)
        {
            System.out.println("--------------------------------------------------------------------");
            System.out.println("-----------------------Marvellous Park Engine-----------------------");
            System.out.println("--------------------------------------------------------------------");

            System.out.println("1 : Park Vehicle");
            System.out.println("2 : Exit Vehicle");
            System.out.println("3 : Search Vehicle");
            System.out.println("4 : Display Parking Lot");
            System.out.println("5 : Exit");

            System.out.println("Enter the choice");

            choice = sobj.nextInt();

            try
            {
                switch(choice)
                {
                    case 1: // Park vehicle
                        {
                            System.out.println();

                            System.out.println("Select the Vehicle type : ");
                            System.out.println("1 : Bike");
                            System.out.println("2 : Car");
                            System.out.println("3 : Truck");
                            int type = sobj.nextInt();

                            System.out.println("Enter Vehicle Number : ");
                            String number = sobj.next();

                            Vehicle vehicle;

                            // Factory Patter

                            switch(type)
                            {
                                case 1: // Bike
                                    vehicle = VehicleFactory.createVehicle(VehicleType.BIKE, number);
                                    break;
                                case 2: // Car
                                    vehicle = VehicleFactory.createVehicle(VehicleType.CAR, number);
                                    break;
                                case 3: // Truck
                                    vehicle = VehicleFactory.createVehicle(VehicleType.TRUCK, number);
                                    break;
                                default:
                                    System.out.println("Invalid type of vehicle");
                                    continue;
                            }

                            // Park the vehicle and generate the ticket
                            ParkingTicket ticket = parkingLot.parkVehicle(vehicle, entryGate);

                            // Generate the ticket
                            ticket.displayTicket();

                            break;
                        } // End of case 1

                    case 2: // Exit Vehicle
                        {
                            System.out.println("Enter Ticket Number : ");
                            int ticketNumber = sobj.nextInt();

                            System.out.println();

                            System.out.println("Enter the Payment Option");
                            System.out.println("1 : Cash");
                            System.out.println("2 : UPI");
                            System.out.println("3 : Card");

                            int paymentType = sobj.nextInt();

                            PaymentStrategy paymentStrategy;

                            switch(paymentType)
                            {
                                case 1: // Cash
                                    paymentStrategy = new CashPayment();
                                    break;
                                case 2: // UPI
                                    paymentStrategy = new UPIPayment();
                                    break;
                                case 3: // Card
                                    paymentStrategy = new CardPayment();
                                    break;
                                default:
                                    System.out.println("Invalid payment option");
                                    continue;
                            } // End of payment switch

                            parkingLot.removeVehicle(ticketNumber, exitGate, paymentStrategy);
                        } // End of case 2

                    case 3: // Search Vehicle
                        {
                            System.out.println("Enter the Vehicle Number : ");

                            String vehicleNumber = sobj.next();

                            ParkingTicket ticket = parkingLot.searchVehicle(vehicleNumber);

                            if(ticket == null)
                            {
                                System.out.println("This vehicle is not parked");
                            }
                            else
                            {
                                ticket.displayTicket();
                            }
                            break;
                        } // End of case 3

                    case 4: // Display Parking Lot
                        {
                            parkingLot.displayParkingLot();
                            break;
                        } // End of case 4

                    case 5:
                        {
                            System.out.println("Thank You for Marvellous Park Engine");
                            sobj.close();
                            return;
                        }

                    default:
                        {
                            System.out.println("Invalid Option");
                        }
                } // End of switch
            } // End of try 
            catch(Exception eobj)
            {
                System.out.println("Exception occured : "+eobj);
            }
        }  // End of while
    }  // End of main
} // End of main class

/////////////////////////////////////////////////////////////////////////////
//
//       Step 1 : Create Enums
//       It is Used to create fixed constants which are
//       required throughout the project
//
/////////////////////////////////////////////////////////////////////////////

// Represents the Different types of Vehicle supported by the project
enum VehicleType
{
    BIKE,
    CAR,
    TRUCK
}

// Represents Different types of Parking Spots
enum SpotType
{
    BIKE,
    CAR,
    TRUCK
}

// Represent Current state of Parking Tickets
enum TicketStatus
{
    ACTIVE,
    CLOSED
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 2 : Create Vehicle Class Heirarchy
//       It is Used to create multiple type of classes
//       which represents the types of Vehicles
//       Concepts : Abstraction, Inheritance, Polymorphism, Encapsulation
//
/////////////////////////////////////////////////////////////////////////////

// Class which represent a generic vehicle type
abstract class Vehicle
{
    // Abstracted (Hidden) Characteristics of class
    private String vehicleNumber;
    private VehicleType vehicleType;

    // Parameterised Constructor
    public Vehicle(String vehicleNumber, VehicleType vehicleType)
    {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    // Concret getter method
    public VehicleType getVehicleType()
    {
        return this.vehicleType;
    }

    // Concret getter method
    public String getVehicleNumber()
    {
        return this.vehicleNumber;
    }

    // Every concrete class will provide its own Defination
    public abstract void display();
}

// Class which represents the vehicle type as Bike
class Bike extends Vehicle
{
    public Bike(String vehicleNumber)
    {
        // calls vehicle class constructor
        super(vehicleNumber, VehicleType.BIKE);
    }

    // Method Overriding
    @Override
    public void display()
    {
        System.out.println("Bike : " + getVehicleNumber());
    }
}

// Class which represents the vehicle type as Car
class Car extends Vehicle
{
    public Car(String vehicleNumber)
    {
        // calls vehicle class constructor
        super(vehicleNumber, VehicleType.CAR);
    }

    // Method Overriding
    @Override
    public void display()
    {
        System.out.println("Car : " + getVehicleNumber());
    }
}

// Class which represents the vehicle type as Truck
class Truck extends Vehicle
{
    public Truck(String vehicleNumber)
    {
        // calls vehicle class constructor
        super(vehicleNumber, VehicleType.TRUCK);
    }

    // Method Overriding
    @Override
    public void display()
    {
        System.out.println("Truck : " + getVehicleNumber());
    }
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 3 : Create Vehicle Factory Class
//       It is Used to centralised the creation of Vehicle objects
//       Concepts : Factory Design Pattern
//
/////////////////////////////////////////////////////////////////////////////

class VehicleFactory
{
    // Creates and return the desired class Object
    public static Vehicle createVehicle(VehicleType type, String number)
    {
        switch(type)
        {
            case BIKE:
                return new Bike(number);

            case CAR:
                return new Car(number);

            case TRUCK:
                return new Truck(number);
            
            default:
                throw new IllegalArgumentException("Invalid Vehicle Type");
        }
    }
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 4 : Create ParkingSpot Heirarchy
//       It is used to create heirarchy of ParkingSpot
//       Concepts : Concepts : Abstraction, Inheritance, Polymorphism, Encapsulation
//
/////////////////////////////////////////////////////////////////////////////

abstract class ParkingSpot
{
    // Unique Number for parking spot
    private int spotNumber;

    // Type of Parking Spot
    private SpotType spotType;

    // Indicates whether spot is currently occupied of not
    private boolean occupied;

    // Stores information about the vehicle
    private Vehicle vehicle;

    // Parameterised constructor
    public ParkingSpot(int spotNumber, SpotType spotType)
    {
        this.spotNumber = spotNumber;
        this.spotType = spotType;

        // Initialised with default value
        this.occupied = false;
        this.vehicle = null;
    }

    public int getSpotNumber()
    {
        return this.spotNumber;
    }

    public SpotType getSpotType()
    {
        return this.spotType;
    }

    public boolean isOccupied()
    {
        return this.occupied;
    }

    public Vehicle getVehicle()
    {
        return this.vehicle;
    }

    // It is used to Park the vehicle
    public void parkedVehicle(Vehicle vehicle)
    {
        if(this.occupied == true)
        {
            throw new RuntimeException("Parking Spot is already occupied");
        }
        else
        {
            this.vehicle = vehicle;
            this.occupied = true;
        }
    }

    public Vehicle removeVehicle()
    {
        if(this.occupied == true)
        {
            Vehicle temp = vehicle;

            this.vehicle = null;
            this.occupied = false;

            return temp;
        }
        else
        {
            throw new RuntimeException("Parking Spot is alreadt empty");
        }
    }

    // This Method decides whether we can park it in the spot or not
    public abstract boolean canFitVehicle(Vehicle vehicle);

    public void display()
    {
        System.out.println("Spot : " + spotNumber + "["+spotType+"]");

        if(this.occupied == true)
        {
            System.out.println("Occupied by : "+ vehicle.getVehicleNumber());
        }
        else
        {
            System.out.println("Spot is available");
        }
    }
} // end of ParkingSpot class

class BikeSpot extends ParkingSpot
{
    public BikeSpot(int spotNumber)
    {
        super(spotNumber,SpotType.BIKE); 
    }

    @Override
    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(vehicle.getVehicleType() == VehicleType.BIKE)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}

class CarSpot extends ParkingSpot
{
    public CarSpot(int spotNumber)
    {
        super(spotNumber,SpotType.CAR); 
    }

    @Override
    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(vehicle.getVehicleType() == VehicleType.CAR)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}

class TruckSpot extends ParkingSpot
{
    public TruckSpot(int spotNumber)
    {
        super(spotNumber,SpotType.TRUCK); 
    }

    @Override
    public boolean canFitVehicle(Vehicle vehicle)
    {
        if(vehicle.getVehicleType() == VehicleType.TRUCK)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 5 : Create ParkingObserver Class
//       It is Used to automatically update display board when 
//       the parking availability changes
//       Concepts : Observer Design Pattern
//
/////////////////////////////////////////////////////////////////////////////

interface ParkingObserver
{
    void update();
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 6 : Create ParkingFloor Class
//       It is Used manage parking floor
//       Concepts : Composition, ArrayList, Object Management
//
/////////////////////////////////////////////////////////////////////////////

class ParkingFloor
{
    // Unique floor number
    private int floorNumber;

    // Collections of all parking spots
    private List<ParkingSpot> parkingSpots;

    // Collection of observers registered for the floor
    private List<ParkingObserver> observers;

    public ParkingFloor(int floorNumber)
    {
        this.floorNumber = floorNumber;

        this.parkingSpots = new ArrayList<>();

        this.observers = new ArrayList<>();
    }

    public int getFloorNumber()
    {
        return floorNumber;
    }

    public void addParkingSpot(ParkingSpot spot)
    {
        parkingSpots.add(spot);
    }

    public void addObserver(ParkingObserver observer)
    {
        observers.add(observer);
    }

    private void notifyObservers()
    {
        for(ParkingObserver observer : observers)
        {
            observer.update();
        }
    }

    // Method is going to search parking spot for specific type of vehicle
    public ParkingSpot findAvailableSpot(Vehicle vehicle)
    {
        for(ParkingSpot spot : parkingSpots)
        {
            if(!spot.isOccupied() && spot.canFitVehicle(vehicle))
            {
                return spot;
            }
        }

        return null;
    }

    // called when new vehicle gets parked
    public void occupySpot(ParkingSpot spot , Vehicle vehicle)
    {
        // allocate spot for the vehicle
        spot.parkedVehicle(vehicle);

        // notify all observers about the availability of spots
        notifyObservers();
    }

    public void releaseSpot(ParkingSpot spot)
    {
        // release the already allocated spot
        spot.removeVehicle();

        // notify all observers about the availability of spots
        notifyObservers();
    }

    public int getAvailableCount(SpotType type)
    {
        int count = 0;

        for(ParkingSpot spot : parkingSpots)
        {
            if((spot.getSpotType() == type) && (!spot.isOccupied()))
            {
                count++;
            }
        }

        return count;
    }

    // Display all parking spots on specific floor
    public void displayFloor()
    {
        System.out.println();

        System.out.println("Floor : " + floorNumber);

        for(ParkingSpot spot : parkingSpots)
        {
            spot.display();
        }
    }
    
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 7 : Create ParkingDisplayBoard class
//       It is Used to create a class which displays the
//       Parking Status
//
//       Subject   ->  ParkingFloor 
//       Observer  ->  ParkingDisplayBoard
//
//       Note  :  Any Oberserver is going to observe subject
//                There will be multiple observers for one subject
//
//       Concepts : Observer Design Patterns
//
/////////////////////////////////////////////////////////////////////////////

class ParkingDisplayBoard implements ParkingObserver
{
    // Floor whose availability is displayed by this board
    private ParkingFloor floor;

    public ParkingDisplayBoard(ParkingFloor floor)
    {
        this.floor = floor;
    }

    // Automatically called whenever floor availability changes
    @Override
    public void update()
    {
        System.out.println();
        
        System.out.println("----------------------Display Board----------------------");

        System.out.println("Floor : " + floor.getFloorNumber());
        
        System.out.println("Available Bike Spot : " + floor.getAvailableCount(SpotType.BIKE));
        
        System.out.println("Available Car Spot : " + floor.getAvailableCount(SpotType.CAR));
        
        System.out.println("Available Truck Spot : " + floor.getAvailableCount(SpotType.TRUCK));
        
        System.out.println("-------------------------------------------------------------------");
        
        System.out.println();
    }
}

// We can create new observers for the same subject
/*
    class ParkingWebsite implements ParkingObserver
    {
        public void update()
        {

        }
    }
*/

/////////////////////////////////////////////////////////////////////////////
//
//       Step 8 : Create ParkingStrategy class
//       It is Used to create a class ParkingStrategy which is
//       responsible to decide parking spot selection
//
//       Concepts : Strategy Design Patterns
//
/////////////////////////////////////////////////////////////////////////////

// Defines common concepts for parking spot selection algorithm
interface ParkingStrategy
{
    ParkingSpot findSpot(List<ParkingFloor> floors, Vehicle vehicle);
}

// Selects the first available parking spot
class FirstAvailableParkingStrategy implements ParkingStrategy
{
    @Override
    public ParkingSpot findSpot(List<ParkingFloor> floors, Vehicle vehicle)
    {
        // iterate over all available floors
        for(ParkingFloor floor : floors)
        {
            ParkingSpot spot = floor.findAvailableSpot(vehicle);

            if(spot != null)
            {
                return spot;
            }
        }

        return null;
    }
}

/*
    class NearestAvailableParkingStrategy implements ParkingStrategy
    {

    }
*/

/////////////////////////////////////////////////////////////////////////////
//
//       Step 9 : Create PricingStrategy class
//       It is Used to create a class PricingStrategy
//       It keeps the pricing algorithm independent of exit logic
//
//       Concepts : Strategy Design Patterns
//
/////////////////////////////////////////////////////////////////////////////

interface PricingStrategy
{
    double calculatePrice(Vehicle vehicle, long hours);
}

class NormalPricingStrategy implements PricingStrategy
{
    @Override
    public double calculatePrice(Vehicle vehicle, long hours)
    {
        if(hours <= 0)
        {
            hours = 1;
        }

        switch(vehicle.getVehicleType())
        {
            case BIKE:
                return hours * 20;

            case CAR:
                return hours * 50;
            
            case TRUCK:
                return hours * 100;

            default:
                return 0;
        }
    }
}

class WeekendPricingStrategy implements PricingStrategy
{
    @Override
    public double calculatePrice(Vehicle vehicle, long hours)
    {
        if(hours <= 0)
        {
            hours = 1;
        }

        switch(vehicle.getVehicleType())
        {
            case BIKE:
                return hours * 40;

            case CAR:
                return hours * 100;
            
            case TRUCK:
                return hours * 200;

            default:
                return 0;
        }
    }
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 10 : Create PaymentStrategy class
//       It is Used to create a class PaymentStrategy
//       It supports different types of payment methods
//
//       Concepts : Strategy Design Patterns
//
/////////////////////////////////////////////////////////////////////////////

// Common contract for all Payment Methods
interface PaymentStrategy
{
    void pay(double amount);
}

class UPIPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("UPI Payment Succesfull : Rs. "+amount);
    }
}

class CardPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Card Payment Succesfull : Rs. "+amount);
    }
}

class CashPayment implements PaymentStrategy
{
    @Override
    public void pay(double amount)
    {
        System.out.println("Cash Payment Succesfull : Rs. "+amount);
    }
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 11 : Create ParkingTicket class
//       It is Used to represent one complete parking transaction
//
//       Concepts : Strategy Design Patterns
//
/////////////////////////////////////////////////////////////////////////////

class ParkingTicket
{
    // Used for generating unique tickets
    private static int counter = 1000;

    // Ticket number for unique ticket
    private int ticketNumber;

    // Vehicle associated with that ticket
    private Vehicle vehicle;

    // Floor on which vehicle is parked
    private ParkingFloor floor;

    // Actual spot on which the vehicle is parked
    private ParkingSpot spot;

    // Time at which vehicle arrives
    private LocalDateTime entryTime;

    // Time at which vehicle exited from parking floor
    private LocalDateTime exitTime;

    // It maintains the status of the ticket
    private TicketStatus status;

    public ParkingTicket(
                            Vehicle vehicle,
                            ParkingFloor floor,
                            ParkingSpot spot
                        )
    {
        this.ticketNumber = ++counter;
        this.vehicle = vehicle;
        this.floor = floor;
        this.spot = spot;
        this.entryTime = LocalDateTime.now();
        this.status = TicketStatus.ACTIVE;
    }

    // Getter method for ticketNumber
    public int getTicketNumber()
    {
        return this.ticketNumber;
    }

    // Getter method for vehicle
    public Vehicle getVehicle()
    {
        return this.vehicle;
    }

    // Getter method for floor
    public ParkingFloor getFloor()
    {
        return this.floor;
    }

    // Getter method for spot
    public ParkingSpot getSpot()
    {
        return this.spot;
    }

    // Getter method for entryTime
    public LocalDateTime getEntryTime()
    {
        return this.entryTime;
    }

    // Getter method for exitTime
    public LocalDateTime getExitTime()
    {
        return this.exitTime;
    }

    // Getter method for status
    public TicketStatus getStatus()
    {
        return this.status;
    }

    // method gets called when vehicle is going out
    public void closeTicket()
    {
        this.exitTime = LocalDateTime.now();
        this.status = TicketStatus.CLOSED;
    }

    // Calculate the total number of hours
    public long calculateHours()
    {
        LocalDateTime endtime;

        if(exitTime == null)
        {
            endtime = LocalDateTime.now();
        }
        else
        {
            endtime = exitTime;
        }

        // Calculate the actual time
        long minutes = Duration.between(entryTime, endtime).toMinutes();

        // Converts minutes to hours
        long hours = minutes/60;

        if(minutes % 60 != 0)
        {
            hours++;
        }

        if(hours == 0)
        {
            hours = 1;
        }

        return hours;
    }

    // It will Display Complete ticket on screen
    public void displayTicket()
    {
        System.out.println();
        System.out.println("--------------------------------------------------------------------");
        System.out.println("---------------------------Parking Ticket---------------------------");
        System.out.println("--------------------------------------------------------------------");

        System.out.println("Ticket Number : " + this.ticketNumber);

        System.out.println("Vehicle Number : " + this.vehicle.getVehicleNumber());

        System.out.println("Vehicle Type : " + this.vehicle.getVehicleType());

        System.out.println("Floor : " + floor.getFloorNumber());
        
        System.out.println("Spot NUmber : " + this.spot.getSpotNumber());

        System.out.println("Entry Time : " + this.entryTime);

        System.out.println("Ticket Status : "+ this.status);
        
        System.out.println("-------------------------------------------------------------------");

        System.out.println();   
    }
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 12 : Create EntryGate class
//       It is Used to handle entry of a vehicle and
//       its ticket generation
//
/////////////////////////////////////////////////////////////////////////////

class EntryGate
{
    private int gateNumber;

    public EntryGate(int gateNumber)
    {
        this.gateNumber = gateNumber;
    }

    public int getGateNumber()
    {
        return this.gateNumber;
    }

    // It generates the new parking ticket when the new vehicle enters
    public ParkingTicket generateTicket(Vehicle vehicle, ParkingFloor floor, ParkingSpot spot)
    {
        System.out.println("Vehicle entering form gate: "+ this.gateNumber);

        // New Parking ticket generated for the vehicle
        return new ParkingTicket(vehicle, floor, spot);
    }
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 13 : Create ExitGate class
//       It is Used to handle Billing and payment during
//       the vehicle exit
//
/////////////////////////////////////////////////////////////////////////////

class ExitGate
{
    private int gateNumber;

    public ExitGate(int gateNumber)
    {
        this.gateNumber = gateNumber;
    }

    public int getGateNumber()
    {
        return this.gateNumber;
    }

    // this performs complete exit operations
    public void processExit(
                                ParkingTicket ticket, 
                                PricingStrategy pricingStrategy,
                                PaymentStrategy paymentStrategy
                            )
    {
        // Step 1 - Close the ticket and record the exit time
        ticket.closeTicket();

        // Step 2 - Calculate the parking duration
        long hours = ticket.calculateHours();

        // Step 3 - Calculate the parking charges
        double amount = pricingStrategy.calculatePrice(ticket.getVehicle(), hours);

        System.out.println();
        System.out.println("Vehicle exiting from gate : "+ gateNumber);
        System.out.println("Parking duration : " + hours);
        System.out.println("Parking charges : " + amount);

        // Step 4 - Process the payment using selected payment strategy
        paymentStrategy.pay(amount); 
    }
}

/////////////////////////////////////////////////////////////////////////////
//
//       Step 14 : Create ParkingLot class
//       This class is the main controller of complete
//       parking system
//
//       Concepts : Singleton Design Pattern
//
/////////////////////////////////////////////////////////////////////////////

class ParkingLot
{
    // instance of class
    private static ParkingLot instance;

    // Store the ParkingLot name 
    private String parkingLotName;

    // Store all floors of the Parking lot
    private List<ParkingFloor> floors;

    // Maps the ticketnumber with active parking slot
    private Map<Integer, ParkingTicket> activeTickets;

    // Maps vehicle number with active tickets 
    // used for searching vehicle 
    // It prevents duplicate parking
    private Map<String, ParkingTicket> vehicleTicketMap;

    // Algorithm used for selecting parking spot
    private ParkingStrategy parkingStrategy;

    // Algorithm used for calculating Parking charges
    private PricingStrategy pricingStrategy;

    // private constructor for singleton class
    private ParkingLot()
    {
        this.floors = new ArrayList<>();
        this.activeTickets = new HashMap<>();
        this.vehicleTicketMap = new HashMap<>();

        // Default parking strategy
        parkingStrategy = new FirstAvailableParkingStrategy();

        // Default pricing strategy
        pricingStrategy = new NormalPricingStrategy();
    }

    // Method to return the singleton class object
    public static synchronized ParkingLot getInstance()
    {
        if(instance == null)
        {
            instance =  new ParkingLot();
        }

        return instance;
    }

    // used to set name for complete parking lot
    public void setParkingLotName(String parkingLotName)
    {
        this.parkingLotName = parkingLotName;
    }

    // used to add new Parking floor
    public void addFloors(ParkingFloor floor)
    {
        // Insert in array list
        floors.add(floor);
    }

    // this method returns list of all floors
    public List<ParkingFloor> getFloors()
    {
        return floors;
    }

    // this method can be used to change default parking strategy
    public void setParkingStrategy(ParkingStrategy strategy)
    {
        this.parkingStrategy = strategy;
    }

    // this method is used to change default pricing strategy
    public void setPricingStrategy(PricingStrategy strategy)
    {
        this.pricingStrategy = strategy;
    }

    /*
        Algorithm for parking the vehicle 

        Check Duplicate Vehicle
                |
        Find available spot
                |
        Identify floor for vehicle
                |
        Occupy spot for vehicle
                |
        Generate ticket for vehicle 
                |
        Store the final ticket
    */
    public ParkingTicket parkVehicle(
                                        Vehicle vehicle,
                                        EntryGate entryGate
                                    )
    {
        // Step 1 - Prevent the same vehicle for being parked multiple times
        if(vehicleTicketMap.containsKey(vehicle.getVehicleNumber()))
        {
            System.out.println("This vehicle is already parked ");
            throw new RuntimeException("This vehicle is already parked ");
        }

        // Step 2 - Find the available spot
        ParkingSpot spot = parkingStrategy.findSpot(floors, vehicle);

        // if there is no empty spot
        if(spot == null)
        {
            throw new RuntimeException("Parking is full");
        }

        // Step 3 - Identify the exact floor for the vehicle
        ParkingFloor selectedFloor = null;

        for(ParkingFloor floor : floors)
        {
            ParkingSpot temp = floor.findAvailableSpot(vehicle);

            if(temp == spot)
            {
                selectedFloor = floor;
                break;
            }
        }

        if(selectedFloor == null)
        {
            throw new RuntimeException("Unable to identify floor");
        }

        // Step 4 - Occupy the spot
        selectedFloor.occupySpot(spot, vehicle);

        // Step 5 - Generate Parking ticket from entry gate
        ParkingTicket ticket = entryGate.generateTicket(vehicle, selectedFloor, spot);

        // Step 6 - Store the ticket using ticket number
        activeTickets.put(ticket.getTicketNumber(), ticket);

        // Step 7 - Store ticket using vehicle number
        vehicleTicketMap.put(vehicle.getVehicleNumber(), ticket);

        return ticket;
    }

    /*
        Find ticket
            |
        Process exit
            |
        Calculate charges
            |
        Payment
            |
        Release spot
            |
        remove active records
    */
    public void removeVehicle(
                                int ticketNumber,
                                ExitGate exitGate,
                                PaymentStrategy paymentStrategy
    )
    {
        // Step 1 - Find active ticket using ticket number
        ParkingTicket ticket = activeTickets.get(ticketNumber);

        if(ticket == null)
        {
            throw new RuntimeException("There is no such ticket");
        }

        // Step 2 - Perform billing and payment
        exitGate.processExit(ticket, pricingStrategy, paymentStrategy);

        // Step 3 - Release the occupied spot 
        ticket.getFloor().releaseSpot(ticket.getSpot());

        // Step 4 - Remove ticket
        activeTickets.remove(ticketNumber);

        // Step 5 - Remove vehicle from active vehicle
        vehicleTicketMap.remove(ticket.getVehicle().getVehicleNumber());

        System.out.println("Vehicle removed successfully");
    }

    // Search the specfied method
    public ParkingTicket searchVehicle(String vehicleNumber)
    {
        return vehicleTicketMap.get(vehicleNumber);
    }

    // Display complete parking lot information
    public void displayParkingLot()
    {
        System.out.println();
        System.out.println("--------------------------------------------------------------------");
        System.out.println("-------------------------Parking Lot Details------------------------");
        System.out.println("--------------------------------------------------------------------");

        for(ParkingFloor floor : floors)
        {
            floor.displayFloor();
        }
    }
}  // End of ParkingLot class