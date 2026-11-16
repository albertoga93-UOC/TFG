package com.tfg.reservadeportivas.owner.entity;

import com.tfg.reservadeportivas.enums.OwneType;
import com.tfg.reservadeportivas.enums.Rol;
import com.tfg.reservadeportivas.facility.entity.SportFacility;
import com.tfg.reservadeportivas.user.entity.User;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "owner")
public class Owner {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "owner_type", nullable = false)
    private OwneType ownerType;

    @Column(name = "nif_cif", nullable = false)
    private String nifOrCif;

    @Column(name = "business_name", nullable = true)
    private String businessName;

    @Column(name = "phone", nullable = false)
    private String phone;

    @Column(name = "owner_mail", nullable = true)
    private String email;

    @Column(name = "iban", nullable = false)
    private String iban;

    @Column(name = "name_iban", nullable = false)
    private String nameIban;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @OneToMany(mappedBy = "owner")
    private List<SportFacility> sportFacilities = new ArrayList<>();

    public Owner(OwneType ownerType, String nifOrCif, String businessName, String phone,String email ,String iban,
                 String nameIban, User user) {
        this.ownerType = ownerType;
        this.nifOrCif = nifOrCif;
        this.businessName = businessName;
        this.phone = phone;
        this.email= email;
        this.iban = iban;
        this.nameIban = nameIban;
        this.user = user;
    }

    public Owner() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OwneType getOwnerType() {
        return ownerType;
    }

    public void setOwnerType(OwneType ownerType) {
        this.ownerType = ownerType;
    }

    public String getNifOrCif() {
        return nifOrCif;
    }

    public void setNifOrCif(String nifOrCif) {
        this.nifOrCif = nifOrCif;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getNameIban() {
        return nameIban;
    }

    public void setNameIban(String nameIban) {
        this.nameIban = nameIban;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<SportFacility> getSportFacilities() {
        return sportFacilities;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setSportFacilities(List<SportFacility> sportFacilities) {
        this.sportFacilities = sportFacilities;
    }

    @PrePersist
    protected  void onPersist(){
        this.user.setRol(Rol.BOTH);
        this.user.setIsOwner(true);
    }
}
