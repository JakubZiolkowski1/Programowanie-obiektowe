package zad_03;

public class Company {
    private String name;

    public class Department {
        private String name;

        public void printNames(){
            System.out.println("Department Name: "+this.name);
            System.out.println("Company Name: "+Company.this.name);
            // this.name odnosi się do nazwy departamentu a Company.this.name do nazwy firmy
        }
    }
}
