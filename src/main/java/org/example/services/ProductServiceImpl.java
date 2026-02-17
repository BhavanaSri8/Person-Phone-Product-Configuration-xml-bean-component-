package org.example.services;

import org.example.dao.ProductDao;
import org.example.entity.Product;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.List;
@Component
public class ProductServiceImpl implements ProductService{
    ProductDao productDao;

    public ProductServiceImpl( ProductDao productDao) {
        this.productDao = productDao;
    }

    @Override
    public void addProduct(Product p) {
        if(p==null || p.getpName()==null || p.getpName().isEmpty() || p.getBrand()==null || p.getBrand().isEmpty() || p.getCategory()==null || p.getCategory().isEmpty())
        {
            System.out.println("Cannot add invalid values to database!!!");
            return;
        }
        productDao.addProduct(p);
    }

    @Override
    public List<Product> display() {
        return productDao.display();
    }

    @Override
    public List<Product> filterByName(String name) {
        if(name==null){
            System.out.println("Invalid name");
            return null;
        }
        List<Product> result = productDao.filterByName(name);
        if(result.isEmpty()){
            System.out.println("No product found with name: " + name);
        }
        return result;
    }

    @Override
    public List<Product> filterByBrand(String brand) {
        if(brand==null){
            System.out.println("Invalid brand");
            return null;
        }
        List<Product> result = productDao.filterByBrand(brand);
        if(result.isEmpty()){
            System.out.println("No product found with brand: " + brand);
        }
        return result;
    }

    @Override
    public List<Product> filterByCategory(String category) {
        if(category==null){
            System.out.println("Invalid category");
            return null;
        }
        List<Product> result = productDao.filterByCategory(category);
        if(result.isEmpty()){
            System.out.println("No product found with category: " + category);
        }
        return result;
    }

    @Override
    public List<Product> filterByRating(int rating) {
        if(rating<0 || rating>5){
            System.out.println("Invalid rating. Must be between 0 and 5");
            return null;
        }
        List<Product> result = productDao.filterByRating(rating);
        if(result.isEmpty()){
            System.out.println("No product found with rating: " + rating);
        }
        return result;
    }

    @Override
    public List<Product> filterByMinCost(int cost) {
        if(cost<0){
            System.out.println("Invalid cost. Must be positive");
            return null;
        }
        return productDao.filterByMinCost(cost);
    }

    @Override
    public List<Product> filterByMaxCost(int cost) {
        if(cost<0){
            System.out.println("Invalid cost. Must be positive");
            return null;
        }
        return productDao.filterByMaxCost(cost);
    }

    @Override
    public List<Product> sortByCost() {
        return productDao.sortByCost();
    }

    @Override
    public List<Product> sortByCostDescending() {
        return productDao.sortByCostDescending();
    }

    @Override
    public List<Product> sortByName() {
        return productDao.sortByName();
    }

    @Override
    public List<Product> sortByNameDescending() {
        return productDao.sortByNameDescending();
    }

    @Override
    public List<Product> sortByDiscount() {
        return productDao.sortByDiscount();
    }

    @Override
    public List<Product> sortByDiscountDescending() {
        return productDao.sortByDiscountDescending();
    }
}
