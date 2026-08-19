package com.securehers.data;
import jakarta.persistence.*;
@Entity @Table(name="locations") public class LocationEntity { @Id private Long id; @Column(nullable=false) private String name; private double latitude,longitude; protected LocationEntity(){} public LocationEntity(long id,String name,double latitude,double longitude){this.id=id;this.name=name;this.latitude=latitude;this.longitude=longitude;} public Long getId(){return id;} public String getName(){return name;} public double getLatitude(){return latitude;} public double getLongitude(){return longitude;} }
