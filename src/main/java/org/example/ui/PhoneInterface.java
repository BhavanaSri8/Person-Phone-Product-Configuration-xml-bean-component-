package org.example.ui;

import org.example.dao.PhoneDao;
import org.example.dao.PhoneDaoImpl;
import org.example.entity.Phone;
import org.example.services.PhoneService;
import org.example.services.PhoneServiceImpl;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

import java.awt.desktop.AppHiddenListener;
import java.util.List;
import java.util.Scanner;
@Configuration
@ComponentScan(basePackages="org.example")
public class PhoneInterface {
//    @Bean
//    public PhoneDao pdao(){
//        return new PhoneDaoImpl();
//    }
//    @Bean
//    public PhoneService pService(PhoneDao pdao){
//        return new PhoneServiceImpl(pdao);
//    }

    public static void main(String[] args) {
//        ApplicationContext cxt = new AnnotationConfigApplicationContext(PhoneInterface.class);
//        PhoneService pss=(PhoneService) cxt.getBean(PhoneService.class) ;

//        PhoneService ps=new PhoneServiceImpl();

        ApplicationContext ctxt = new ClassPathXmlApplicationContext("applicationContext.xml");
        PhoneService ps=(PhoneService) ctxt.getBean("phoneService") ;
//        PhoneDao pa=new PhoneDaoImpl();
        Scanner sc=new Scanner(System.in);

        while(true){
            System.out.println("---------------Phone------------------");
            System.out.println("1. Display All Phones");
            System.out.println("2. Add Phone");
            System.out.println("3. Delete By ID");
            System.out.println("4. Filter By Brand");
            System.out.println("5. Sort By Name");
            System.out.println("6. Sort By Name Descending");
            System.out.println("7. Sort By Cost");
            System.out.println("8. Sort By Cost Descending");
            System.out.println("9. Sort By Date");
            System.out.println("10. Sort By Date Descending");
            System.out.println("11.Find By ID");
            System.out.println("0. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    ps.findAll().forEach(System.out::println);
                    break;
                case 2:
                    System.out.println("\nEnter Name: ");
                    String name=sc.next();

                    System.out.println("\nEnter Brand: ");
                    String br1=sc.next();

                    System.out.println("\nEnter cost: ");
                    double cost1=sc.nextDouble();

                    System.out.println("\nEnter camera Pixel: ");
                    int pixel=sc.nextInt();

                    System.out.println("\nEnter Date of Manufacture: ");
                    String date=sc.next();

                    ps.addPhone(new Phone(name,br1,cost1,pixel,date));
                    break;
                case 3:
                    System.out.println("\nEnter ID: ");
                    int id=sc.nextInt();
                    ps.deleteById(id);
                    break;
                case 4:
                    System.out.println("\nEnter Brand: ");
                    String brand=sc.next();
                    List<Phone> p=ps.filterByBrand(brand);
                    p.stream().forEach(System.out::println);
                    break;
                case 5:
                    System.out.println("\nSort By Name: ");
                    List<Phone> p1=ps.sortByName();
                    p1.stream().forEach(System.out::println);
                    break;
                case 6:
                    System.out.println("\nSort By Name Descending: ");
                    List<Phone> p2=ps.sortByNameDescending();
                    p2.stream().forEach(System.out::println);
                    break;
                case 7:
                    System.out.println("\nSort By Cost: ");
                    List<Phone> c1=ps.sortByCost();
                    c1.stream().forEach(System.out::println);
                    break;
                case 8:
                    System.out.println("\nSort By Cost Descending: ");
                    List<Phone> c2=ps.sortByCostDescending();
                    c2.stream().forEach(System.out::println);
                    break;
                case 9:
                    System.out.println("\nSort By Date: ");
                    List<Phone> d1=ps.sortByDate();
                    d1.stream().forEach(System.out::println);
                    break;
                case 10:
                    System.out.println("\nSort By Date Descending: ");
                    List<Phone> d2=ps.sortByDateDescending();
                    d2.stream().forEach(System.out::println);
                    break;
                case 11:
                    System.out.println("\nEnter id: ");
                    int id1=sc.nextInt();
                    Phone p3=ps.findPhoneById(id1);
                    System.out.println(p3);
                    break;

                case 0:
                    System.out.println("exiting.......");
                    System.exit(0);
                default:
                    System.out.println("\nInvalid Choice..");
            }
        }
    }
}
