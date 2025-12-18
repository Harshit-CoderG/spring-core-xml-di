# 🌱 Spring Core XML Dependency Injection

This project demonstrates **Spring Core Dependency Injection (DI)** using **XML-based configuration**.  
It is created to understand how Spring manages beans and performs dependency injection internally.

---

## 📌 Project Objective

- Understand **Inversion of Control (IoC)**
- Learn **Dependency Injection using XML**
- Practice **Constructor Injection** and **Setter Injection**
- Understand how **BeanFactory / ApplicationContext** work

---

## 🛠️ Technologies Used

- Java
- Spring Core
- Maven
- XML Configuration

---

## 📁 Project Structure
```
spring-core-xml-di
├── src
│ ├── dto
│ │ └── Product.java
│ └── controller
│ └── ProductDriver.java
├── resources
│ └── myspring.xml
├── pom.xml
├── README.md
└── .gitignore
```

---

## 🧩 Components Explanation

### 1️⃣ Product (DTO)

A simple POJO class.

```java
public class Product {
    private int id;
    private String name;
    private double price;
}
```
### 2️⃣ XML Configuration (myspring.xml)
🔹 Constructor Injection
```xml
<bean id="product" class="com.jsp.spring_core_xml_di.dto.Product">
    <constructor-arg index="0" value="3242"/>
    <constructor-arg index="1" value="Remote"/>
    <constructor-arg index="2" value="300"/>
</bean>
```
🔹 Setter Injection
```xml
<bean id="product1" class="com.jsp.spring_core_xml_di.dto.Product">
    <property name="id" value="3246"/>
    <property name="name" value="Mobile"/>
    <property name="price" value="1500"/>
</bean>
```
### 3️⃣ ProductDriver (Main Class)
```java
BeanFactory beanFactory =new ClassPathXmlApplicationContext("myspring.xml");

Product product = (Product) beanFactory.getBean("product");
Product product1 = (Product) beanFactory.getBean("product1");
```
This shows:

- Object creation handled by Spring

- Dependency Injection without using new keyword

## 🔍 Key Concepts Demonstrated
- Inversion of Control (IoC)

- Dependency Injection (DI)

- Constructor-based Injection

- Setter-based Injection

- XML-based Spring Configuration

- Loose coupling

## ❓ Why XML-based DI?
- Helps understand Spring internals

- Commonly asked in interviews

- Still used in legacy applications

## 🚀 How to Run
1. Clone the repository

2. Import as a Maven project

3. Run ProductDriver class

## 🎯 Learning Outcome
- Understand how Spring manages beans

- Learn DI using XML configuration

- Understand constructor vs setter injection

## 👨‍💻 Author
**Harshit**  
Java Backend Developer  
(Spring | Hibernate | JDBC)

---
⭐ If you find this project helpful, feel free to star the repository!