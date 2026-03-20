package com.example.main;
import com.example.entity.Product;
import com.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
public class MainApp {
public static void main(String[] args){
Session s=HibernateUtil.getSessionFactory().openSession();
Transaction tx=s.beginTransaction();
s.save(new Product("Laptop","Electronics",50000,10));
s.save(new Product("Phone","Electronics",20000,0));
s.save(new Product("Shirt","Clothing",1500,20));
tx.commit();
s.close();
}
}