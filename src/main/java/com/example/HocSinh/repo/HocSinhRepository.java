package com.example.HocSinh.repo;

import com.example.HocSinh.model.HocSinh;
import com.example.HocSinh.ulti.HibernateConfig;
import org.hibernate.Session;

import java.util.List;

public class HocSinhRepository {
    Session session = null;
    public HocSinhRepository() {session = HibernateConfig.getFACTORY().openSession();
    }
    public List<HocSinh> getAll() {
        return session.createQuery("select hs from HocSinh hs").list();
    }
    public HocSinh getById(Integer id) {
        return session.find(HocSinh.class,id);
    }
    public void ThemHocSinh(HocSinh hs) {
        try{
            session.getTransaction().begin();
            session.save(hs);
            session.getTransaction().commit();
        }catch (Exception e ) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void SuaHocSinh(HocSinh hs) {
        try{
            session.getTransaction().begin();
            session.merge(hs);
            session.getTransaction().commit();
        }catch (Exception e ) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void XoaHocSinh(Integer id) {
        try{
            session.getTransaction().begin();
            session.delete(this.getById(id));
            session.getTransaction().commit();
        }catch (Exception e ) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }
}
