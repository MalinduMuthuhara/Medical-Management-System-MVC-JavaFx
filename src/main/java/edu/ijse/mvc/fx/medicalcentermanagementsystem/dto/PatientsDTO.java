package edu.ijse.mvc.fx.medicalcentermanagementsystem.dto;

public class PatientsDTO {

    private int patientsId;
    private String name;
    private int age;
    private String gender;
    private String address;

    public PatientsDTO(int patientsId, String name, int age, String gender, String address) {
        this.patientsId = patientsId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.address = address;
    }

    public int getPatientsId() {
        return patientsId;
    }

    public void setPatientsId(int patientsId) {
        this.patientsId = patientsId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "PatientsDTO{" +
                "patientsId=" + patientsId +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
