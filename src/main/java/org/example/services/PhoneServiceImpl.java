package org.example.services;

import org.example.dao.PhoneDao;
import org.example.dao.PhoneDaoImpl;
import org.example.entity.Phone;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class PhoneServiceImpl implements PhoneService{
    PhoneDao phoneDao;

    public PhoneServiceImpl(PhoneDao phoneDao) {
        this.phoneDao = phoneDao;
    }

    @Override
    public void addPhone(Phone p) {
        if(p==null || p.getName()==null || p.getName().isEmpty() || p.getBrand()==null || p.getBrand().isEmpty())
        {
            System.out.println("Cannot add invalid values to database!!!");
            return;
        }
        phoneDao.addPhone(p);
    }

    @Override
    public Phone findPhoneById(int id) {
        Phone p=null;
        if(id>0)
            p = phoneDao.findPhoneById(id);
        else
            System.out.println("Invalid id provided");
        if(p==null) {
            System.out.println("No phone exists with given id!!!");
        }
        return p;
    }



    @Override
    public void deleteById(int id) {
        if(id<=0){
            System.out.println("Invalid id provided");
            return;
        }
        phoneDao.deleteById(id);
    }

    @Override
    public List<Phone> findAll() {
        return phoneDao.findAll();
    }

    @Override
    public List<Phone> filterByBrand(String brand) {
        if(brand==null){
            System.out.println("Invalid brand");
            return null;
        }
        List<Phone> result = phoneDao.filterByBrand(brand);
        if(result.isEmpty()){
            System.out.println("No phone found with brand: " + brand);
        }
        return result;
    }

    @Override
    public List<Phone> sortByName() {
        return phoneDao.sortByName();
    }

    @Override
    public List<Phone> sortByNameDescending() {
        return phoneDao.sortByNameDescending();
    }

    @Override
    public List<Phone> sortByCost() {
        return phoneDao.sortByCost();
    }

    @Override
    public List<Phone> sortByCostDescending() {
        return phoneDao.sortByCostDescending();
    }

    @Override
    public List<Phone> sortByDate() {
        return phoneDao.sortByDate();
    }

    @Override
    public List<Phone> sortByDateDescending() {
        return phoneDao.sortByDateDescending();
    }
}
