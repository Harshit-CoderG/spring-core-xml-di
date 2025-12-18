package com.jsp.spring_core_xml_di.controller;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.jsp.spring_core_xml_di.dto.Product;

public class ProductDriver {
public static void main(String[] args) {
	BeanFactory beanFactory=new ClassPathXmlApplicationContext("myspring.xml");
	Product product= (Product)beanFactory.getBean("product");
	System.out.println("Id: "+product.getId());
	Product product1= (Product)beanFactory.getBean("product1");
	System.out.println("Id: "+product1.getId());
	
	((ClassPathXmlApplicationContext) beanFactory).close();
	
}
}
