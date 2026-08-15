So here instead of using spring.xml we will create new package inside the old package and name it config
And inside that we will create AppConfig class

And now also the main file we will change it.
And the AppConfig class we will annotate with @Configuration

And for the spring to make it create and manage object we will annotate the class that needs to be managed with @Bean

here default name of the Bean will be the the method name

If we want to change the name we need to change it with name parameter

    @Bean(name = "com2")
    public Desktop desktop()
    {
        return new Desktop();
    }


    ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
    Desktop dt = context.getBean("com2", Desktop.class);
    dt.compile();

Also here we can use more than one name and these names are case sensitive

    @Bean(name = {"com2", "desktop1", "Beast1"})
    public Desktop desktop()
    {
        return new Desktop();
    }

For scope will we use @scope annottation

Intaed of wrting all these we can add @Component at top of all the classes and then in appconfig use @ComponentScan

    @Configuration
    @ComponentScan("eleven.spring.javaconfig")
    public class AppConfig

if we use @Autowired on top of object it will search for the object inside the container

    @Autowired
    private Computer com;

here we are using inetrface if there are 2 classes which uses the interface
then we can use @Qualifier with the class name to use the specific class

    @Autowired
    @Qualifier("laptop")
    private Computer com;

or if there is class with the interface if we want to use different name

    @Autowired
    @Qualifier("com2")
    private Computer com;
    
    @Component("com2")
    public class Desktop implements Computer

If there are 2 classes which implements the interface then we get error because it don't know which class to pick so now we are using @Qualifier
instead of @Qualifier we can use @primary

The Scope of this we can use @Scope("prototype")


if we want to inject a value we can use @value