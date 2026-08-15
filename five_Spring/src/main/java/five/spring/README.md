# Spring IoC Container and Bean Scopes

This README is based on the Java files in this project:

-   `Alien.java`
-   `Laptop.java`
-   `App.java`

## 1. Project Classes

### `Alien.java`

``` java
package five.spring;

public class Alien
{
    int age;

    public Alien()
    {
        System.out.println("Object Created");
    }

    public void code(){
        System.out.println("Coding");
    }
}
```

The `Alien` class has:

-   An `age` instance variable.
-   A constructor that prints `Object Created`.
-   A `code()` method that prints `Coding`.

### `Laptop.java`

``` java
package five.spring;

public class Laptop {
    public Laptop()
    {
        System.out.println("Laptop Object Created");
    }
}
```

The `Laptop` constructor helps us see when Spring creates a `Laptop`
object.

------------------------------------------------------------------------

# 2. Creating the Spring Container

In `App.java`, we have:

``` java
ApplicationContext context =
        new ClassPathXmlApplicationContext("spring.xml");
```

This creates a Spring `ApplicationContext` and loads the bean
definitions from `spring.xml`.

The Spring container reads the bean configuration and manages the
objects (beans) defined there.

For example, if `spring.xml` contains:

``` xml
<bean id="laptop" class="five.spring.Laptop"/>
```

Spring knows that `Laptop` is a bean it should manage.

With the default singleton scope, when the `ApplicationContext` is
initialized, Spring normally creates the singleton bean instance.
Therefore, the `Laptop` constructor can print:

``` text
Laptop Object Created
```

This means that Spring has created the `Laptop` bean object.

------------------------------------------------------------------------

# 3. Getting a Bean from the Container

A Spring-managed object can be requested using its bean ID:

``` java
Alien obj1 = (Alien) context.getBean("alien1");
```

Here:

-   `context` is the Spring container.
-   `"alien1"` is the bean ID.
-   `getBean()` asks Spring for that bean.
-   The returned object is cast to `Alien`.

------------------------------------------------------------------------

# 4. Multiple Bean Definitions

Suppose `spring.xml` contains:

``` xml
<bean id="alien1" class="five.spring.Alien"/>
<bean id="alien2" class="five.spring.Alien"/>
```

These are two separate bean definitions.

We can retrieve them separately:

``` java
Alien obj1 = (Alien) context.getBean("alien1");
Alien obj2 = (Alien) context.getBean("alien2");
```

They represent different Spring-managed bean instances.

Because the `Alien` constructor prints:

``` text
Object Created
```

you can observe object creation when the beans are created.

------------------------------------------------------------------------

# 5. Singleton Scope - Default Scope

Consider this configuration:

``` xml
<bean id="alien1" class="five.spring.Alien"/>
```

By default, the scope is `singleton`. It can also be written explicitly
as:

``` xml
<bean id="alien1"
      class="five.spring.Alien"
      scope="singleton"/>
```

Now consider the code already present in `App.java`:

``` java
Alien obj1 = (Alien) context.getBean("alien1");
obj1.age = 21;
System.out.println(obj1.age);

Alien obj2 = (Alien) context.getBean("alien1");
System.out.println(obj2.age);
```

### Output

``` text
21
21
```

## Why are both values `21`?

Both calls use the same bean ID:

``` java
context.getBean("alien1")
```

With singleton scope, Spring returns the same bean instance for that ID
from the same `ApplicationContext`.

Conceptually:

``` text
obj1 ───────┐
            ├──> Alien object
obj2 ───────┘       age = 21
```

So:

``` java
obj1.age = 21;
```

changes the same object that `obj2` later refers to.

### Why use Singleton?

Singleton is useful when one shared instance is enough, for example:

-   Service classes
-   Repository classes
-   Shared application components
-   Stateless business logic

> In Spring, singleton means one shared bean instance per Spring IoC
> container for that bean definition.

------------------------------------------------------------------------

# 6. Prototype Scope

If we want Spring to create a new object every time we call `getBean()`,
we use prototype scope:

``` xml
<bean id="alien1"
      class="five.spring.Alien"
      scope="prototype"/>
```

Now use the same Java code:

``` java
Alien obj1 = (Alien) context.getBean("alien1");
obj1.age = 21;
System.out.println(obj1.age);

Alien obj2 = (Alien) context.getBean("alien1");
System.out.println(obj2.age);
```

### Expected Output

``` text
21
0
```

`0` is the default value of an `int` instance variable because `obj2` is
a new `Alien` object.

Conceptually:

``` text
getBean("alien1") ──> Alien object 1
                      age = 21

getBean("alien1") ──> Alien object 2
                      age = 0
```

Therefore:

``` java
obj1 != obj2
```

for prototype scope.

### Why use Prototype?

Prototype scope is useful when every use requires a separate object with
independent state.

Examples include:

-   Temporary processing objects
-   Stateful objects
-   Objects whose data should not be shared with another usage

------------------------------------------------------------------------

# 7. Comparing Singleton and Prototype

  -----------------------------------------------------------------------
  Feature                 Singleton               Prototype
  ----------------------- ----------------------- -----------------------
  Default Spring scope    Yes                     No

  Object returned by      Same bean instance      New bean instance
  repeated `getBean()`                            
  calls                                           

  Is state shared?        Yes                     No

  `obj1.age = 21`, then   Second reference sees   New object starts with
  get bean again          `21`                    `0`

  Common use              Shared components       Independent/stateful
                                                  objects
  -----------------------------------------------------------------------

------------------------------------------------------------------------

# 8. Example Using Your `Alien` Class

## Singleton Configuration

### `spring.xml`

``` xml
<bean id="alien1" class="five.spring.Alien"/>
```

### `App.java`

``` java
ApplicationContext context =
        new ClassPathXmlApplicationContext("spring.xml");

Alien obj1 = (Alien) context.getBean("alien1");
obj1.age = 21;
System.out.println(obj1.age);

Alien obj2 = (Alien) context.getBean("alien1");
System.out.println(obj2.age);
```

### Result

``` text
21
21
```

Both variables refer to the same Spring bean.

------------------------------------------------------------------------

## Prototype Configuration

### `spring.xml`

``` xml
<bean id="alien1"
      class="five.spring.Alien"
      scope="prototype"/>
```

### `App.java`

``` java
ApplicationContext context =
        new ClassPathXmlApplicationContext("spring.xml");

Alien obj1 = (Alien) context.getBean("alien1");
obj1.age = 21;
System.out.println(obj1.age);

Alien obj2 = (Alien) context.getBean("alien1");
System.out.println(obj2.age);
```

### Result

``` text
21
0
```

Each `getBean("alien1")` call receives a new `Alien` object.

------------------------------------------------------------------------

# 9. Other Spring Scopes

The main scopes you should know are:

## 9.1 Singleton

``` text
One shared bean instance per Spring container
```

Example:

``` xml
<bean id="alien1" class="five.spring.Alien" scope="singleton"/>
```

Use when the object can be shared.

------------------------------------------------------------------------

## 9.2 Prototype

``` text
A new bean instance for every getBean() request
```

Example:

``` xml
<bean id="alien1" class="five.spring.Alien" scope="prototype"/>
```

Use when every caller needs an independent object.

------------------------------------------------------------------------

## 9.3 Request Scope

Used mainly in Spring web applications.

A new bean is associated with each HTTP request.

Example:

``` java
@Component
@Scope("request")
public class RequestData {
}
```

Use for request-specific information.

------------------------------------------------------------------------

## 9.4 Session Scope

Used mainly in web applications.

One bean instance is associated with an HTTP session.

Example:

``` java
@Component
@Scope("session")
public class UserSession {
}
```

Use for session-specific information such as temporary user session
data.

------------------------------------------------------------------------

## 9.5 Application Scope

Used in web applications.

A bean is associated with the lifecycle of the web application scope.

Example:

``` java
@Component
@Scope("application")
public class ApplicationData {
}
```

Use for data shared at the web-application scope.

------------------------------------------------------------------------

## 9.6 WebSocket Scope

Used for WebSocket-based applications.

A bean can be associated with a WebSocket session.

Use it when data belongs specifically to one WebSocket
connection/session.

------------------------------------------------------------------------

# 10. Final Summary

``` text
ApplicationContext
        |
        v
Loads spring.xml
        |
        v
Reads Bean Definitions
        |
        +-------------------------------+
        |                               |
        v                               v
    Singleton                       Prototype
    Same object                     New object
    shared                          every getBean()
        |                               |
        v                               v
 obj1.age = 21                   obj1.age = 21
 obj2.age = 21                   obj2.age = 0
```

## Remember

### Default Singleton

``` xml
<bean id="alien1" class="five.spring.Alien"/>
```

Repeated calls:

``` java
context.getBean("alien1");
```

return the same Spring bean instance.

### Prototype

``` xml
<bean id="alien1"
      class="five.spring.Alien"
      scope="prototype"/>
```

Repeated calls:

``` java
context.getBean("alien1");
```

create/request a new bean instance each time.

The examples above directly use the `Alien` class, its `age` field, its
constructor, the `Laptop` constructor, and the `ApplicationContext` /
`getBean()` pattern from this project.
