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