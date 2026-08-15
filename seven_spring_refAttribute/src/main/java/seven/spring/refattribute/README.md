if we create another fucntion in laptop and we want to call that function in alien class

Just by simpply writing it won't be called it will just create a container to use this object in the Laptop Alien class

    <bean id="laptop" class="seven.spring.refattribute.Laptop"></bean>

We need to invoke the object in App and then create the getters and setters

Abd then we will need to reference the value

    <bean id="alien1" class="seven.spring.refattribute.Alien">
        <property name="age" value="21"></property>
        <property name="lap" ref="laptop"></property>
    </bean>
    <bean id="laptop" class="seven.spring.refattribute.Laptop"></bean>