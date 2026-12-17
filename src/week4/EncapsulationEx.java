package week4;
class Student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }
    public void setSid(int sid) {
        if (sid > 0) {
            this.sid = sid;
        }
    }




    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }


}

public class EncapsulationEx {
    public static void main(String[] args) {
        Student obj=new Student();
        obj.sname="prasanna";
        obj.sid=89;
        System.out.println();
    }
}
/*
encapsulation
blinding data & methods together in an single entity
(to protect data through methods)
keep variable private,
access variables through methods(which are public)
 */
