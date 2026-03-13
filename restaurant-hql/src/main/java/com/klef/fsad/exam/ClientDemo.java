package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
 public static void main(String[] args)
 {
  Configuration cfg = new Configuration();
  cfg.configure();
  cfg.addAnnotatedClass(Restaurant.class);

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Transaction tx = session.beginTransaction();

  Restaurant r = new Restaurant();

  r.setId(1);
  r.setName("Paradise");
  r.setDate("2026-03-13");
  r.setStatus("Open");
  r.setLocation("Hyderabad");

  session.save(r);

  tx.commit();

  System.out.println("Restaurant Record Inserted");

  session.beginTransaction();

  String hql="update Restaurant set name=:n,status=:s where id=:i";

  Query<?> q=session.createQuery(hql);

  q.setParameter("n","Bawarchi");
  q.setParameter("s","Closed");
  q.setParameter("i",1);

  int result=q.executeUpdate();

  session.getTransaction().commit();

  System.out.println(result+" Record Updated");

  session.close();
  sf.close();
 }
}