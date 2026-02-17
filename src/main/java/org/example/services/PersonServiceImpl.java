package org.example.services;

import org.example.dao.PersonDao;
import org.example.entity.Person;
import org.springframework.stereotype.Component;

import java.util.List;
//@Component
public class PersonServiceImpl implements PersonService{
    PersonDao personDao;

    public PersonServiceImpl(PersonDao personDao) {
        this.personDao = personDao;
    }

    @Override
    public List<Person> findAll() {
        return personDao.findAll();
    }

    @Override
    public void addPerson(Person p) {
        if(p==null || p.getFname()==null || p.getFname().isEmpty() || p.getLname()==null || p.getLname().isEmpty())
        {
            System.out.println("Cannot add invalid values to database!!!");
            return;
        }
        personDao.addPerson(p);
    }

    @Override
    public void deleteById(int id) {
        personDao.deleteById(id);
    }

    @Override
    public Person findById(int id) {
        Person p=null;
        if(id>0)
            p = personDao.findById(id);
        else
            System.out.println("Invalid id provided");
        if(p==null) {
            System.out.println("No phone exists with given id!!!");
        }
        return p;
    }

    @Override
    public List<Person> findByNameContaining(String n) {
        if(n==null){
            System.out.println("Invalid string");
            return null;
        }
        List<Person> result = personDao.findByNameContaining(n);
        if(result.isEmpty()){
            System.out.println("No person found with name containing: " + n);
        }
        return result;
    }

    @Override
    public List<Person> findSortedByFname() {
        return personDao.findSortedByFname();
    }
}
