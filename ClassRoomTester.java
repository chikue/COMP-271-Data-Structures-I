public class ClassRoomTester {
    public static void main(String[] args) {
        Scanner170 myFile;
        ClassRoom cuneo202;
        ClassRoom cuneo312;
        ClassRoom dumbach106;
        cuneo202 = new ClassRoom(202, "Cuneo", 30);
        cuneo312 = new ClassRoom();
        dumbach106 = new ClassRoom(106, "Dumbach", 25);
        System.out.println(cuneo202);
        System.out.println(cuneo312);
        System.out.println(dumbach106);
        System.out.println(cuneo202.isLightOn());

        //use mutator to add people
        for (int i = 0; i < 5; i++) {
            cuneo202.addPerson();
            cuneo202.addPerson("person with name " + i);
            System.out.println(cuneo202);
        }

        System.out.println(123456789 / 100 % 10);
    }
}
