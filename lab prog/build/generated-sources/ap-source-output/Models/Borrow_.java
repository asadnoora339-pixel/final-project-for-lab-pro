package Models;

import Models.Book;
import Models.Student;
import java.time.LocalDate;
import javax.annotation.processing.Generated;
import javax.persistence.metamodel.SingularAttribute;
import javax.persistence.metamodel.StaticMetamodel;

@Generated(value="org.eclipse.persistence.internal.jpa.modelgen.CanonicalModelProcessor", date="2026-05-11T19:20:53", comments="EclipseLink-2.7.12.v20230209-rNA")
@StaticMetamodel(Borrow.class)
public class Borrow_ { 

    public static volatile SingularAttribute<Borrow, LocalDate> returnDate;
    public static volatile SingularAttribute<Borrow, Student> student;
    public static volatile SingularAttribute<Borrow, Book> book;
    public static volatile SingularAttribute<Borrow, Integer> borrowId;
    public static volatile SingularAttribute<Borrow, LocalDate> borrowDate;
    public static volatile SingularAttribute<Borrow, Boolean> status;

}