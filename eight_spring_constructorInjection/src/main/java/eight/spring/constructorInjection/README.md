In these we can set objects using constructor too

    public Alien(int age)
    {
        this.age = age;
    }

Similarly like the property in srping.xml we have cosntructor arg

    <bean id="alien1" class="eight.spring.constructorInjection.Alien">
        <constructor-arg value="20" ></constructor-arg>
        <property name="lap" ref="laptop"></property>
    </bean>
    <bean id="laptop" class="eight.spring.constructorInjection.Laptop"></bean>

Similarly if there is a constructor with two parameters

    <bean id="alien1" class="eight.spring.constructorInjection.Alien">
        <constructor-arg value="20" ></constructor-arg>
        <constructor-arg ref="laptop" ></constructor-arg>
    </bean>
    <bean id="laptop" class="eight.spring.constructorInjection.Laptop"></bean>

here it will assign values based on the sequence if the first refer to laptop and next value is 20 it will fail giving type mismatchg error.

    <constructor-arg type="eight.spring.constructorInjection.Laptop" ref="laptop"></constructor-arg>
    <constructor-arg type="int" value="20" ></constructor-arg>

If there is another int varaible salary it wil fail beacuse it doesnot know 20 for whom to assign is it salary or age.

        <constructor-arg     index="2" ref="laptop"></constructor-arg>
        <constructor-arg index="0" value="18" ></constructor-arg>
        <constructor-arg index="1" value="21000" ></constructor-arg>

Or we can write name instead of index

        <constructor-arg name="lap" ref="laptop"></constructor-arg>
        <constructor-arg name="age" value="18" ></constructor-arg>
        <constructor-arg name="salary" value="21000" ></constructor-arg>

Or if we use a different name in spring.xml we can use Constructor properties to specify the names

@ConstructorProperties({"age", "salary", "lap1"})