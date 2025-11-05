package com.example.resource;

import com.example.entity.Student;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/api/students")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class StudentResource {

    @GET
    public Response getAllStudents() {
        return Response.ok(Student.listAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response getStudent(@PathParam("id") Long id) {
        Student student = Student.findById(id);
        if (student == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(student).build();
    }

    @POST
    public Response createStudent(Student student) {
        student.persist();
        return Response.status(Response.Status.CREATED).entity(student).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateStudent(@PathParam("id") Long id, Student updatedStudent) {
        Student student = Student.findById(id);
        if (student == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        student.name = updatedStudent.name;
        student.studentId = updatedStudent.studentId;
        student.email = updatedStudent.email;
        return Response.ok(student).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteStudent(@PathParam("id") Long id) {
        boolean deleted = Student.deleteById(id);
        if (deleted) {
            return Response.noContent().build();
        } else {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
    }
}
