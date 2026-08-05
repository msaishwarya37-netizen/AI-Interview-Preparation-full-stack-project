package com.aiportal.model;

import jakarta.persistence.*;

@Entity
@Table(name = "roles")
public class Role {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(length = 20, nullable = false, unique = true)
    private ERole name;

    public Role() {}

    public Role(Integer id, ERole name) {
        this.id = id;
        this.name = name;
    }

    public static RoleBuilder builder() {
        return new RoleBuilder();
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public ERole getName() { return name; }
    public void setName(ERole name) { this.name = name; }

    public static class RoleBuilder {
        private Integer id;
        private ERole name;

        public RoleBuilder id(Integer id) { this.id = id; return this; }
        public RoleBuilder name(ERole name) { this.name = name; return this; }
        public Role build() { return new Role(id, name); }
    }
}
