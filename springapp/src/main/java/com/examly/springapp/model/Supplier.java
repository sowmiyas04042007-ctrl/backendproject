package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Supplier {
    @Id

    private Long supplierId;
   private String name;
   private String contactInfo;
   private String address;

   public Supplier(){

   }
   public Supplier(String name, String contactInfo, String address) {
    this.name = name;
    this.contactInfo = contactInfo;
    this.address = address;
}
   public Long getSupplierId() {
    return supplierId;
   }
   public void setSupplierId(Long supplierId) {
    this.supplierId = supplierId;
   }
   public String getName() {
    return name;
   }
   public void setName(String name) {
    this.name = name;
   }
   public String getContactInfo() {
    return contactInfo;
   }
   public void setContactInfo(String contactInfo) {
    this.contactInfo = contactInfo;
   }
   public String getAddress() {
    return address;
   }
   public void setAddress(String address) {
    this.address = address;
   }

    


}
