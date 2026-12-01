# The Duck App 

The Duck App is an example in the book "*Head First Design Patterns*" by Eric Freeman and Elisabeth Robson.
The app demonstrates the use of the **Strategy Pattern**, which allows different types of ducks to have different flying and quacking behaviors. 

Each duck class has a reference to a FlyBehavior and a QuackBehavior, which are interfaces that define the behavior of flying and quacking, respectively. The concrete implementations of these interfaces can be swapped out at runtime, allowing for different behaviors for different types of ducks.
