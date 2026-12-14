class Student {
private String name;
private int[] id;

Student(int id, String name) {
    this.id = id;
    this.name = name;
}

void display() {
    System.out.println(id + "-" + name);
}
