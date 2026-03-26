// "this" corresponds to the" enclosing class" where the closure is defined

// "owner" corresponds to the "enclosing object" where the closure is defined, 
// which may be either "a class or a closure"

// "delegate" corresponds to a third party object where methods calls or
// properties are resolved whenever the receiver of the message is not defined
class Car {
    String name
    int x = 3

    def c1 = {
        // c1's owner is the Car instance, 
        // and c1's delegate is also the Car instance by default, 
        // so all three will print the same object reference (the Car instance).
        println "    this: ${getThisObject()}" 
        println "   owner: ${getOwner()}"
        println "delegate: ${getDelegate()}"
        
        println this == delegate
        println this == owner
        println delegate == owner
        int x = 4

        def c11 = {
            // c11's owner is c1, and c11's delegate is also c1 by default,
            // so this will print the same object reference (the c1 closure instance).
            println "${delegate == this}" // false, default delegate is owner - c1, not car instance, so false
            println "${delegate == owner}" // true, default delegate is owner - c1, so true
            println "car name: ${name}"
            println "x: ${x}"
            println "this.x: ${this.x}"
        }
        
        println "car name: ${name}"
        c11()
    }
}

Car car = new Car(name: "BMW")

// c1 is a closure, and when we call it, the delegate is set to the owner of the closure, which is the Car instance. So when we call car.c1(), the delegate will be the Car instance, and the output will show that this, owner, and delegate are all the same object (the Car instance).
car.c1()

car.c1.delegate = {name: "Audi"}
// default order is owner first, then delegate, 
// so it will print the name of the car as "BMW" because the owner is still the Car instance, 
// and the delegate is not used in this case.
car.c1()

// change delegate strategy to delegate first, then owner, 
// so it will print the name of the car as "Audi" because the delegate is now used first, 
// and the owner is only used if the delegate does not have the property or method being accessed.
car.c1.resolveStrategy = Closure.DELEGATE_FIRST
car.c1()