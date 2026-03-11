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

        CustomerAccount c = new CustomerAccount();
        c.setName("David");
        c.setDescription("Premium Account");
        c.setDate(new Date());
        c.setStatus("Active");

        session.save(c);

        tx.commit();
        session.close();

        System.out.println("Inserted Successfully");

        // Update

        Session session2 = sf.openSession();
        Transaction tx2 = session2.beginTransaction();

        CustomerAccount ca = session2.get(CustomerAccount.class,1);
        ca.setStatus("Inactive");

        session2.update(ca);

        tx2.commit();
        session2.close();

        System.out.println("Updated Successfully");

    }
}
