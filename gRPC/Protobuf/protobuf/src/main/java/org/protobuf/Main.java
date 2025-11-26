package org.protobuf;

import com.google.protobuf.InvalidProtocolBufferException;
import com.proto.proto.Student;
import com.proto.proto.Students;

public class Main {
    public static void main(String[] args) throws InvalidProtocolBufferException {

        byte[] dataTosend=sender();
        receiver(dataTosend);

    }

    private static void receiver(byte[] dataTosend) throws InvalidProtocolBufferException {
        System.out.println("Data received by receiver");
        for (int i=1;i<dataTosend.length;i++){
            System.out.print(dataTosend[i]+" ");
        }
        System.out.println();

        Students students = Students.parseFrom(dataTosend);
        System.out.println(students.getStudentsList().size());
        System.out.println(students.getStudents(0).getName()+" "+ students.getStudents(0).getAge());
        System.out.println(students.getStudents(1).getName()+" "+ students.getStudents(1).getAge());
    }

    private static byte[] sender() {
        Student student1= Student.newBuilder().setAge(10).setName("Anubhav").build();
        Student student2= Student.newBuilder().setAge(11).setName("Arun").build();

        Students students=Students.newBuilder().addStudents(student1).addStudents(student2).build();
        byte[] arrayTosend = students.toByteArray();
        for (int i=1;i<arrayTosend.length;i++){
            System.out.print(arrayTosend[i]+" ");
        }
        System.out.println();
        System.out.println(arrayTosend.length);
        return arrayTosend;
    }
}
//./protoc -I=proto --java_out=src/main/java proto/Student.proto