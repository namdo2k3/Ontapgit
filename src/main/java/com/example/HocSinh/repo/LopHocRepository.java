package com.example.HocSinh.repo;

import com.example.HocSinh.model.HocSinh;
import com.example.HocSinh.model.LopHoc;
import com.example.HocSinh.ulti.HibernateConfig;
import org.hibernate.Session;

import java.util.List;

public class LopHocRepository {
    Session session = null;
    public LopHocRepository() {session = HibernateConfig.getFACTORY().openSession();
    }
    public List<LopHoc> getAll() {
        return session.createQuery("select lh from LopHoc lh").list();
    }
    public LopHoc getById(Integer id) {
        return session.find(LopHoc.class,id);
    }
    public void ThemLopHoc(LopHoc lh) {
        try{
            session.getTransaction().begin();
            session.save(lh);
            session.getTransaction().commit();
        }catch (Exception e ) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void SuaLopHoc(LopHoc lh) {
        try{
            session.getTransaction().begin();
            session.merge(lh);
            session.getTransaction().commit();
        }catch (Exception e ) {
            session.getTransaction().rollback();
            e.printStackTrace();
        }
    }

    public void XoaLopHoc(Integer id) {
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
