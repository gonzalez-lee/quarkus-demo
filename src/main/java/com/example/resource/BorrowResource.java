package com.example.resource;

import com.example.entity.Book;
import com.example.entity.Student;
import com.example.entity.Borrow;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.time.LocalDate;

@Path("/api/borrows")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BorrowResource {

    @GET
    public Response getAllBorrows() {
        return Response.ok(Borrow.listAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response getBorrow(@PathParam("id") Long id) {
        Borrow borrow = Borrow.findById(id);
        if (borrow == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(borrow).build();
    }

    @POST
    public Response createBorrow(Borrow borrow) {
        // 验证图书是否存在且可用
        Book book = Book.findById(borrow.book.id);
        if (book == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Book not found").build();
        }
        if (!book.available) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Book is not available").build();
        }

        // 验证学生是否存在
        Student student = Student.findById(borrow.student.id);
        if (student == null) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Student not found").build();
        }

        // 创建借阅记录
        borrow.book = book;
        borrow.student = student;
        borrow.borrowDate = LocalDate.now();
        borrow.returnDate = null;
        borrow.returned = false;
        borrow.persist();

        // 更新图书状态为不可用
        book.available = false;

        return Response.status(Response.Status.CREATED).entity(borrow).build();
    }

    @PUT
    @Path("/{id}/return")
    public Response returnBook(@PathParam("id") Long id) {
        Borrow borrow = Borrow.findById(id);
        if (borrow == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        if (borrow.returned) {
            return Response.status(Response.Status.BAD_REQUEST).entity("Book already returned").build();
        }

        // 更新借阅记录
        borrow.returnDate = LocalDate.now();
        borrow.returned = true;

        // 更新图书状态为可用
        borrow.book.available = true;

        return Response.ok(borrow).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteBorrow(@PathParam("id") Long id) {
        Borrow borrow = Borrow.findById(id);
        if (borrow == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        // 如果图书未归还，恢复可用状态
        if (!borrow.returned) {
            borrow.book.available = true;
        }

        boolean deleted = Borrow.deleteById(id);
        if (deleted) {
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}
