package day22interface;

public class Mysql implements Connection {
@Override
public void commit() {
	System.out.println("commit-Mysql");	
}
public void rollback() {
	System.out.println("rollback-Mysql");
}

}
