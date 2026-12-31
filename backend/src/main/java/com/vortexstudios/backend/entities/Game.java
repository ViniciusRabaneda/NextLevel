package com.vortexstudios.backend.entities;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name="tb_game")
public class Game implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long gameId;
    private String name;
    private String description;
    private Double price;
    private String language;
    private String developer;
    private String publisher;
    private Date release;
    @Embedded
    private MinimumRequirements minimumRequirements;
    private Double discount;
    
    public Game(){
    }
    
    public Game(Long gameId, String name, String description, Double price, String language, String developer,
            String publisher, Date release, MinimumRequirements minimumRequirements, Double discount) {
        this.gameId = gameId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.language = language;
        this.developer = developer;
        this.publisher = publisher;
        this.release = release;
        this.minimumRequirements = minimumRequirements;
        this.discount = discount;
    }

    public Long getGameId() {
        return gameId;
    }

    public void setGameId(Long gameId) {
        this.gameId = gameId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Date getRelease() {
        return release;
    }

    public void setRelease(Date release) {
        this.release = release;
    }

    public MinimumRequirements getMinimumRequirements() {
        return minimumRequirements;
    }

    public void setMinimumRequirements(MinimumRequirements minimumRequirements) {
        this.minimumRequirements = minimumRequirements;
    }

    public Double getDiscount() {
        return discount;
    }

    public void setDiscount(Double discount) {
        this.discount = discount;
    }

    @Override
    public int hashCode() {
        return Game.class.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!(obj instanceof Game other))
            return false;
        return gameId != null && gameId.equals(other.gameId);
    }

    
    
    
    

}
