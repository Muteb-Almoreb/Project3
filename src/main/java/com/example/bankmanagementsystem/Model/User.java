package com.example.bankmanagementsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="users")
public class User implements UserDetails {



    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @Size(min = 4, max = 10, message = "username Length must be between 4 and 10 characters")
    @Column(columnDefinition = "varchar(10) not null unique")
    private String username;


    @Size(min = 6, message = "password must be at least 6 characters")
    @Column(columnDefinition = "varchar(100) not null")
    private String password;


    @Size(min = 2, max = 20, message = "Name must be between 2 and 20 characters")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;


    @Email(message = "invalid email")
    @Column(columnDefinition = "varchar(100) not null unique")
    private String email;


    @Pattern(regexp = "^(CUSTOMER|EMPLOYEE|ADMIN)$", message = "role must be CUSTOMER or EMPLOYEE or ADMIN")
    @Column(columnDefinition = "varchar(10) not null")
    private String role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singleton(new SimpleGrantedAuthority(this.role));
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
