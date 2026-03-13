package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

public static void main(String[] args) {

Configuration cfg = new Configuration();
cfg.configure();

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Transaction tx = session.beginTransaction();

/* -------- INSERT OPERATION -------- */

Supplier s = new Supplier();
s.setName("ABC Supplier");
s.setDescription("Electronics");
s.setDate(new Date());
s.setStatus("Active");

session.save(s);

System.out.println("Record Inserted");

/* -------- UPDATE OPERATION -------- */

Supplier s1 = session.get(Supplier.class,1);  // ID = 1

if(s1 != null)
{
    s1.setName("Updated Supplier");
    s1.setStatus("Inactive");

    session.update(s1);
    System.out.println("Record Updated");
}

tx.commit();

session.close();
sf.close();

}
}