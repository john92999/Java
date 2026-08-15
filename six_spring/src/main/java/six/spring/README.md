If the age in the laptop class is a private variable we need to generate getters and Setters

Instead of setting age using getters and setters.

        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        Alien obj1 = (Alien) context.getBean("alien");
        obj1.setAge(21);
        System.out.println(obj1.getAge());
        obj1.code();

we can set it in spring.xml file, This will set the age in the setter

    <bean id="alien1" class="six.spring.Alien">
        <property name="age" value="21"></property>
    </bean>