Instead of laptop if we want to use desktop we can do it

So created interface of computer so if we run it will pass the method of laptop
Or it will pass the pass the object of Desktop

        <proerty name="age" value="21"></proerty>
        <proerty name="lap" ref="laptop"></proerty>

If we give this it fails because it is looking for Computer

        <proerty name="age" value="21"></proerty>
        <proerty name="com" ref="laptop"></proerty>

Now instaed of giving property if the bean object has the same name it should pick then we use autowire

    <bean id="alien1" class="nine.spring.Alien" autowire="byName">
        <property name="age" value="21"></property>
    </bean>

    <bean id="laptop" class="nine.spring.Laptop"></bean>
    <bean id="com" class="nine.spring.Desktop"></bean>

When we use byType no need to explicitly mention it will pick based on the type

    <bean id="alien1" class="nine.spring.Alien" autowire="byType">
        <property name="age" value="21"></property>
    </bean>

    <bean id="d" class="nine.spring.Desktop"></bean>

When you use byType and there are 2 values with same type we can use primary

    <bean id="alien1" class="nine.spring.Alien" autowire="byType">
        <property name="age" value="21"></property>
    </bean>

    <bean id="d" class="nine.spring.Desktop" primary="true"></bean>
    <bean id="com" class="nine.spring.laptop"></bean>   
