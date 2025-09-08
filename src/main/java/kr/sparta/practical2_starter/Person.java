package kr.sparta.practical2_starter;

/*
 model
 */

public class Person {
    private String name;
    private String mbti;
    private String age;
    private String food;
    private String color;

    public Person() {}
    public Person(String name, String mbti, String age, String food, String color) {
     this.name = name;
     this.mbti = mbti;
     this.age = age;
     this.food = food;
     this.color = color;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getFood() {
        return food;
    }

    public void setFood(String food) {
        this.food = food;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMbti() {
        return mbti;
    }

    public void setMbti(String email) {
        this.mbti = email;
    }


}
