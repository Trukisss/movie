package com.mycompany.movie.domain;


import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "users")
public class AppUser {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Integer id;


private String firstName;
private String lastName;

@Column(nullable = false, unique = true)
private String email;


private String phone;
private String address;
private String password;


// Rol de Usuario
@ManyToOne // esta notacion indica que hay una relacion de muchos a uno entre AppUser y Role,
// lo que significa que un usuario puede tener un solo rol, pero un rol puede ser asignado a muchos usuarios
@JoinColumn(name = "role_id")// esta notacion especifica el nombre de la columna en la tabla "users" que se utilizará para almacenar la clave foránea que hace referencia a la tabla "roles"
private Role role;

private Date createdAt;

public Integer getId() {
    return id;
}

public void setId(Integer id) {
    this.id = id;
}

public String getFirstName() {
    return firstName;
}

public void setFirstName(String firstName) {
    this.firstName = firstName;
}

public String getLastName() {
    return lastName;
}

public void setLastName(String lastName) {
    this.lastName = lastName;
}

public String getEmail() {
    return email;
}

public void setEmail(String email) {
    this.email = email;
}

public Role getRole() {
    return role;
}

public void setRole(Role role) {
    this.role = role;
}

public Date getCreatedAt() {
    return createdAt;
}

public void setCreatedAt(Date createdAt) {
    this.createdAt = createdAt;
}

public String getPhone() {
    return phone;
}

public void setPhone(String phone) {
    this.phone = phone;
}

public String getAddress() {
    return address;
}

public void setAddress(String adress) {
    this.address = adress;
}

public String getPassword() {
    return password;
}

public void setPassword(String password) {
    this.password = password;
}
/*  
public void setAddress(String address) {
    // TODO Auto-generated method stub
    throw new UnsupportedOperationException("Unimplemented method 'setAddress'");
}*/





}
