# Spring Java Configuration, Component Scanning, Autowiring and Bean Selection

This README is based on the current project:

``` text
eleven.spring.javaconfig
│
├── Alien.java
├── App.java
├── Computer.java
├── Desktop.java
├── Laptop.java
└── config
    └── AppConfig.java
```

The project uses **Java-based Spring configuration** instead of
`spring.xml`.

------------------------------------------------------------------------

# 1. Main Idea: Java Configuration Instead of `spring.xml`

In earlier XML-based projects, the Spring container was created like
this:

``` java
ApplicationContext context =
        new ClassPathXmlApplicationContext("spring.xml");
```

The bean definitions were written in an XML file.

In this project, we use Java configuration:

``` java
ApplicationContext context =
        new AnnotationConfigApplicationContext(AppConfig.class);
```

Here Spring receives the configuration from:

``` java
AppConfig.class
```

So instead of reading bean definitions from `spring.xml`, Spring reads
the configuration class.

------------------------------------------------------------------------

# 2. `@Configuration`

The project's `AppConfig` class contains:

``` java
@Configuration
@ComponentScan("eleven.spring.javaconfig")
public class AppConfig
{
}
```

## What does `@Configuration` mean?

``` java
@Configuration
```

tells Spring that this class contains configuration for the Spring
application.

Conceptually:

``` text
App.java
   |
   v
AnnotationConfigApplicationContext(AppConfig.class)
   |
   v
Spring reads AppConfig
   |
   v
@ComponentScan scans the package
   |
   v
Spring finds @Component classes
   |
   v
Spring creates and manages beans
```

------------------------------------------------------------------------

# 3. `@ComponentScan`

The project uses:

``` java
@ComponentScan("eleven.spring.javaconfig")
```

This tells Spring to scan the package:

``` text
eleven.spring.javaconfig
```

for component classes.

The following classes are components in the project:

``` java
@Component
public class Alien
```

``` java
@Component
public class Laptop implements Computer
```

``` java
@Component("com2")
public class Desktop implements Computer
```

Because of component scanning, Spring automatically detects these
classes and registers them as beans.

Therefore, in the current project, you do **not** need active `@Bean`
methods for these three classes.

------------------------------------------------------------------------

# 4. Default Bean Names

When we write:

``` java
@Component
public class Alien
{
}
```

Spring's default bean name is:

``` text
alien
```

Therefore:

``` java
Alien obj = context.getBean("alien", Alien.class);
```

works.

Similarly:

``` java
@Component
public class Laptop implements Computer
{
}
```

has the default bean name:

``` text
laptop
```

So it can be requested as:

``` java
Laptop laptop = context.getBean("laptop", Laptop.class);
```

------------------------------------------------------------------------

# 5. Giving a Component a Custom Name

The project uses:

``` java
@Component("com2")
public class Desktop implements Computer
{
}
```

This explicitly gives the `Desktop` bean the name:

``` text
com2
```

Therefore:

``` java
Desktop desktop = context.getBean("com2", Desktop.class);
```

returns the `Desktop` bean.

This is important because the `Alien` class also uses:

``` java
@Qualifier("com2")
```

to select this bean.

------------------------------------------------------------------------

# 6. The `Computer` Interface

The project contains:

``` java
public interface Computer
{
    void compile();
}
```

Both `Laptop` and `Desktop` implement this interface.

## `Laptop`

``` java
@Component
public class Laptop implements Computer
{
    public Laptop()
    {
        System.out.println("Laptop object created");
    }

    @Override
    public void compile()
    {
        System.out.println("Compiling using laptop");
    }
}
```

## `Desktop`

``` java
@Component("com2")
public class Desktop implements Computer
{
    public Desktop()
    {
        System.out.println("Desktop object created");
    }

    @Override
    public void compile()
    {
        System.out.println("Compiling in Desktop");
    }
}
```

Therefore, Spring has two beans that implement `Computer`:

``` text
Computer
   |
   +---- Laptop
   |
   +---- Desktop
```

------------------------------------------------------------------------

# 7. `@Autowired`

The current `Alien` class contains:

``` java
@Autowired
@Qualifier("com2")
private Computer com;
```

`@Autowired` tells Spring:

> Inject a suitable bean into this dependency.

The dependency type is:

``` java
Computer
```

Spring searches the container for a bean that implements `Computer`.

------------------------------------------------------------------------

# 8. Why `@Qualifier` Is Needed Here

Suppose we only write:

``` java
@Autowired
private Computer com;
```

Spring finds two candidates:

``` text
Laptop implements Computer
Desktop implements Computer
```

So Spring cannot automatically know which implementation should be
injected.

This causes an error similar to:

``` text
NoUniqueBeanDefinitionException
```

because more than one bean matches the `Computer` type.

The project solves this using:

``` java
@Autowired
@Qualifier("com2")
private Computer com;
```

The qualifier tells Spring exactly which bean to inject:

``` text
com2 -> Desktop
```

Therefore:

``` java
private Computer com;
```

actually receives a `Desktop` object.

Conceptually:

``` text
Alien
  |
  | @Autowired
  | @Qualifier("com2")
  v
Computer reference
  |
  v
Desktop bean
```

------------------------------------------------------------------------

# 9. How the Current Project Runs

The current `App.java` contains:

``` java
ApplicationContext context =
        new AnnotationConfigApplicationContext(AppConfig.class);

Alien obj = context.getBean("alien", Alien.class);

System.out.println(obj.getAge());

obj.code();
```

Step by step:

## Step 1: Create the Spring container

``` java
ApplicationContext context =
        new AnnotationConfigApplicationContext(AppConfig.class);
```

Spring loads `AppConfig`.

## Step 2: Scan the package

Because `AppConfig` contains:

``` java
@ComponentScan("eleven.spring.javaconfig")
```

Spring scans the package and finds:

``` text
Alien
Laptop
Desktop
```

because they have `@Component`.

## Step 3: Create the beans

Spring manages the detected components.

The constructors can print messages such as:

``` text
Object Created
Laptop object created
Desktop object created
```

The exact creation timing/order should not be relied upon as a learning
rule, but singleton components are normally created eagerly when the
application context is initialized unless lazy initialization changes
that behavior.

## Step 4: Inject `Computer` into `Alien`

Spring sees:

``` java
@Autowired
@Qualifier("com2")
private Computer com;
```

and injects the bean named:

``` text
com2
```

which is the `Desktop` component.

## Step 5: Get the `Alien` bean

``` java
Alien obj = context.getBean("alien", Alien.class);
```

Spring returns the `Alien` bean.

## Step 6: Call `code()`

``` java
obj.code();
```

The method is:

``` java
public void code(){
    System.out.println("Coding");
    com.compile();
}
```

Since `com` contains the `Desktop` bean, the output includes:

``` text
Coding
Compiling in Desktop
```

------------------------------------------------------------------------

# 10. `@Qualifier` Example with Laptop

The project currently has this commented line:

``` java
//@Qualifier("laptop")
```

If we change the code to:

``` java
@Autowired
@Qualifier("laptop")
private Computer com;
```

Spring injects the `Laptop` bean instead.

Now:

``` java
obj.code();
```

uses:

``` java
Laptop.compile();
```

and prints:

``` text
Coding
Compiling using laptop
```

So `@Qualifier` lets us choose between multiple beans of the same type.

------------------------------------------------------------------------

# 11. `@Primary` as an Alternative

Another way to resolve multiple beans of the same type is `@Primary`.

Example:

``` java
@Component
@Primary
public class Desktop implements Computer
{
    @Override
    public void compile()
    {
        System.out.println("Compiling in Desktop");
    }
}
```

Then we can write:

``` java
@Autowired
private Computer com;
```

If Spring finds both `Laptop` and `Desktop`, it chooses the bean marked:

``` java
@Primary
```

## Important Difference

### `@Qualifier`

Choose a specific bean:

``` java
@Autowired
@Qualifier("com2")
private Computer com;
```

### `@Primary`

Choose one bean as the default candidate:

``` java
@Primary
@Component
public class Desktop implements Computer
{
}
```

For the current project, `@Qualifier("com2")` is the active approach.

------------------------------------------------------------------------

# 12. Using `@Bean` Instead of `@Component`

The project currently has several `@Bean` examples commented out in
`AppConfig.java`.

For example:

``` java
@Bean
public Laptop laptop()
{
    return new Laptop();
}
```

A `@Bean` method tells Spring to register the returned object as a bean.

By default, the bean name is the method name.

Therefore:

``` java
@Bean
public Laptop laptop()
```

creates a bean named:

``` text
laptop
```

We can get it using:

``` java
Laptop laptop = context.getBean("laptop", Laptop.class);
```

## Custom `@Bean` Name

Example:

``` java
@Bean(name = "com2")
public Desktop desktop()
{
    return new Desktop();
}
```

The method name is:

``` text
desktop
```

but the bean name is:

``` text
com2
```

So we use:

``` java
Desktop desktop = context.getBean("com2", Desktop.class);
```

------------------------------------------------------------------------

# 13. Multiple Bean Names / Aliases

A `@Bean` can have multiple names:

``` java
@Bean(name = {"com2", "desktop1", "Beast1"})
public Desktop desktop()
{
    return new Desktop();
}
```

Now all of these names refer to the same bean:

``` java
context.getBean("com2");
context.getBean("desktop1");
context.getBean("Beast1");
```

Bean names are case-sensitive, so:

``` text
Beast1
```

and:

``` text
beast1
```

are different names.

------------------------------------------------------------------------

# 14. Important: `@Component` vs `@Bean`

Both can register objects as Spring beans, but they are used
differently.

## `@Component`

Place it on the class:

``` java
@Component
public class Alien
{
}
```

Spring finds it using:

``` java
@ComponentScan(...)
```

This is the approach actively used by the current project.

## `@Bean`

Place it on a method inside a configuration class:

``` java
@Configuration
public class AppConfig
{
    @Bean
    public Alien alien()
    {
        return new Alien();
    }
}
```

Spring calls the method and manages the returned object as a bean.

------------------------------------------------------------------------

# 15. `@Scope`

Spring beans have scopes.

The default scope is:

``` text
singleton
```

If we want a new bean instance whenever it is requested, we can use:

``` java
@Component
@Scope("prototype")
public class Alien
{
}
```

A clearer alternative is:

``` java
@Component
@Scope(ConfigurableBeanFactory.SCOPE_PROTOTYPE)
public class Alien
{
}
```

For example:

``` java
Alien obj1 = context.getBean("alien", Alien.class);
Alien obj2 = context.getBean("alien", Alien.class);
```

With prototype scope:

``` text
obj1 != obj2
```

because Spring creates a separate instance for each request.

With the default singleton scope:

``` text
obj1 == obj2
```

because Spring returns the same bean instance from the same application
context.

------------------------------------------------------------------------

# 16. Injecting Values with `@Value`

If we want to inject a simple value, we can use `@Value`.

Example:

``` java
@Component
public class Alien
{
    @Value("21")
    private int age;
}
```

Then Spring injects:

``` text
21
```

into:

``` java
age
```

A better practical approach is often to load values from a properties
file, for example:

``` properties
alien.age=21
```

and then:

``` java
@Value("${alien.age}")
private int age;
```

That requires the appropriate property configuration to be enabled.

------------------------------------------------------------------------

# 17. Constructor Injection

The current project uses field injection:

``` java
@Autowired
@Qualifier("com2")
private Computer com;
```

The project also contains this constructor:

``` java
public Alien(int age, Computer com) {
    this.age = age;
    this.com = com;
}
```

For a single required dependency, constructor injection can be written
like this:

``` java
@Component
public class Alien
{
    private Computer com;

    public Alien(@Qualifier("com2") Computer com)
    {
        this.com = com;
    }
}
```

Spring can use this constructor to inject the dependency.

This makes the dependency explicit and is generally preferred in modern
Spring applications.

------------------------------------------------------------------------

# 18. Corrected Example of `Alien`

A component-scanning version based on this project could look like:

``` java
package eleven.spring.javaconfig;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien
{
    private int age;

    @Autowired
    @Qualifier("com2")
    private Computer com;

    public Alien()
    {
        System.out.println("Object Created");
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        System.out.println("Setter Called");
        this.age = age;
    }

    public void code()
    {
        System.out.println("Coding");
        com.compile();
    }
}
```

------------------------------------------------------------------------

# 19. Corrected Example of `AppConfig`

The active configuration in this project can remain simple:

``` java
package eleven.spring.javaconfig.config;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("eleven.spring.javaconfig")
public class AppConfig
{
}
```

Because `Alien`, `Laptop`, and `Desktop` already use `@Component`,
component scanning finds them automatically.

------------------------------------------------------------------------

# 20. Corrected Example of `App`

``` java
package eleven.spring.javaconfig;

import eleven.spring.javaconfig.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App
{
    public static void main(String[] args)
    {
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Alien obj = context.getBean("alien", Alien.class);

        System.out.println(obj.getAge());

        obj.code();
    }
}
```

Because `Alien` uses:

``` java
@Qualifier("com2")
```

the call:

``` java
obj.code();
```

uses the `Desktop` implementation.

------------------------------------------------------------------------

# 21. Full Flow of the Current Project

``` text
App.java
   |
   | new AnnotationConfigApplicationContext(AppConfig.class)
   v
Spring ApplicationContext
   |
   | reads
   v
AppConfig
   |
   | @ComponentScan("eleven.spring.javaconfig")
   v
Finds @Component classes
   |
   +-------------------+
   |                   |
   v                   v
Alien               Computer implementations
                      |
                 +----+----+
                 |         |
                 v         v
              Laptop    Desktop ("com2")
                           |
                           | @Qualifier("com2")
                           v
                         Alien.com
```

Then:

``` java
Alien obj = context.getBean("alien", Alien.class);
obj.code();
```

produces the flow:

``` text
Alien
  |
  v
code()
  |
  v
com.compile()
  |
  v
Desktop.compile()
```

Result:

``` text
Coding
Compiling in Desktop
```

------------------------------------------------------------------------

# 22. Summary

## Java Configuration

``` java
@Configuration
public class AppConfig
{
}
```

Replaces XML-style configuration.

## Create the Container

``` java
ApplicationContext context =
        new AnnotationConfigApplicationContext(AppConfig.class);
```

## Automatically Find Components

``` java
@ComponentScan("eleven.spring.javaconfig")
```

## Register a Class as a Bean

``` java
@Component
public class Alien
{
}
```

## Give a Component a Custom Name

``` java
@Component("com2")
public class Desktop
{
}
```

## Inject a Dependency

``` java
@Autowired
private Computer com;
```

## Select One Bean When Multiple Beans Match

``` java
@Qualifier("com2")
```

## Or Set a Default Candidate

``` java
@Primary
```

## Create a Bean Using a Configuration Method

``` java
@Bean
public Laptop laptop()
{
    return new Laptop();
}
```

## Give `@Bean` Multiple Names

``` java
@Bean(name = {"com2", "desktop1", "Beast1"})
```

## Create a New Bean Instance for Each Request

``` java
@Scope("prototype")
```

## Inject a Simple Value

``` java
@Value("21")
private int age;
```

------------------------------------------------------------------------

# Key Learning Point

This project demonstrates Spring's move from:

``` text
spring.xml
```

to:

``` text
Java Configuration + Annotations
```

The active project flow is:

``` text
@Configuration
        +
@ComponentScan
        +
@Component
        +
@Autowired
        +
@Qualifier
```

This allows Spring to discover components, create and manage beans, and
inject the correct dependencies without defining the current beans in
`spring.xml`.
