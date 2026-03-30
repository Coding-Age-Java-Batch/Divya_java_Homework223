package OneDArray;

class First {
    String name;
    int id;
    float marks;

    public First(String name,int id , float marks){
        this.name=name;
        this.id=id;
        this.marks=marks;
    }

    void display(){
        System.out.println("Name:"+name);
        System.out.println("Id:"+ id);
        System.out.println("marks:"+marks);
        System.out.println("..................");
    }

    public static void main(String[] args) {
        First[] nc= new First[5];
        nc[0]=new First("divya",101,98);
        nc[1]=new First("soni",102,98);
        nc[2]=new First("komal",103,98);
        nc[3]=new First("mahi",104,98);
        nc[4]=new First("unnati",105,98);

        for(int i = 0;i<nc.length;i++){
            nc[i].display();

        }
    }
}
