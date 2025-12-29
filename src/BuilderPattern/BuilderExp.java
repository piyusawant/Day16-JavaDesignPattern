package BuilderPattern;

class User {
    private final String name;
    private final int age;
    private final String email;
    private final String phone;
    private final String address;

    private User(Builder builder) {
        this.name = builder.name;
        this.age = builder.age;
        this.email = builder.email;
        this.phone = builder.phone;
        this.address = builder.address;
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', age=" + age +
                ", email='" + email + "', phone='" + phone +
                "', address='" + address + "'}";
    }

    ///  builder class
    public static class Builder {
        //required
        private static String name;
        //optional
        private int age;
        private String email;
        private String phone;
        private String address;

        public Builder(String name) {
            this.name = name;

        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder email(String email) {
            this.email = email;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}
public class BuilderExp
{
    public static void main(String[] args)
    {
        User user = new User.Builder("Priyanka")
                .age(25)
                .email("priyanka123@gmail.com")
                .phone("9822114576")
                .address("Pune")
                .build();

        System.out.println(user);
    }
}
