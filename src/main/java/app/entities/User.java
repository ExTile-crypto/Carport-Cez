package app.entities;

public class User {
    private String user_id;
    private String email;
    private String password;
    private String role;
    private String name;
    private String address;
    private String zip;
    private String phone;


    public User(String phone, String zip, String address, String name, String role, String password, String email, String user_id) {
        this.phone = phone;
        this.zip = zip;
        this.address = address;
        this.name = name;
        this.role = role;
        this.password = password;
        this.email = email;
        this.user_id = user_id;

    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getZip() {
        return zip;
    }

    public void setZip(String zip) {
        this.zip = zip;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}

