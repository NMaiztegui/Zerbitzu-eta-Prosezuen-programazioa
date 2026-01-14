package StudentObject;

import java.io.Serializable;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author maiztegui.naroa
 * object of type "Student" (int id, string name, int age, float distanceToCollege)
 */
public class Student  implements Serializable{

    public int id;
    public String name;
    public int age;
    public float distanceToCollege;

    public Student(String izena, int adina, float distantzia) {
        this.name = izena;
        this.age = adina;
        this.distanceToCollege = distantzia;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
    public float getDistance(){
        return distanceToCollege;
    }
    
    public void setId( int id){
        this.id = id;
    }

}
