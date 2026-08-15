When we run this code

    ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

It will load all the beans eventhough we are not using it

If we want to make the object intialized only when it is used we need to use the lazy-init="true"

And also if we use liek below the bean can be used by Alien class and no other class can use it.

    <bean id="alien1" class="ten.spring.lazyinit.Alien" autowire="byType">
        <property name="age" value="21"></property>
        <property name="com">
            <bean id="d" class="ten.spring.lazyinit.Laptop" primary="true"></bean>
        </property>
    </bean>
    