package com.vortexstudios.backend.entities;

import java.util.Date;

public class User {
    private Long UserId;
    private String name;
    private String gender;
    private String email;
    private Date createdAt;
    private Date editedAt;
    private Integer cellphone;
    private Address adress;

    public User(){

    }

    public User(Long userId, String name, String gender, String email, Date createdAt, Date editedAt, Integer cellphone,
            Address adress) {
        UserId = userId;
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.createdAt = createdAt;
        this.editedAt = editedAt;
        this.cellphone = cellphone;
        this.adress = adress;
    }

    public Long getUserId() {
        return UserId;
    }

    public void setUserId(Long userId) {
        UserId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public Date getEditedAt() {
        return editedAt;
    }

    public void setEditedAt(Date editedAt) {
        this.editedAt = editedAt;
    }

    public Integer getCellphone() {
        return cellphone;
    }

    public void setCellphone(Integer cellphone) {
        this.cellphone = cellphone;
    }

    public Address getAdress() {
        return adress;
    }

    public void setAdress(Address adress) {
        this.adress = adress;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((UserId == null) ? 0 : UserId.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        User other = (User) obj;
        if (UserId == null) {
            if (other.UserId != null)
                return false;
        } else if (!UserId.equals(other.UserId))
            return false;
        return true;
    }
    
    

}
