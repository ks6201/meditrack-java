package org.example.Entities;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public abstract class Person {
    protected String name;
    protected int age;
    protected String gender;
    protected String phoneNo;
}
