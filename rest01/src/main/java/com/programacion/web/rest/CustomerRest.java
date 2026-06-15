package com.programacion.web.rest;

import com.programacion.web.dto.Customer;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.Map;

@Produces({MediaType.APPLICATION_JSON})
@Consumes({MediaType.APPLICATION_JSON})
@Path("/customers")
public class CustomerRest {

    private static Map<Integer, Customer> customers = Map.of(
      1, Customer.builder().id(1).name("cliente1").direccion("dir1").build(),
      2, Customer.builder().id(2).name("cliente2").direccion("dir2").build(),
      3, Customer.builder().id(3).name("cliente3").direccion("dir3").build()
    );

//    @GET
//    @Path("/{id}")
//    @Produces("application/json")
//    public String findById(@PathParam("id") Integer id) {
//        var customer = CustomerRest.customers.get(id);
//        if (customer == null) {
//            return "Customer not found";
//        }
//        String json = """
//                {
//                    "id": %d,
//                    "name": "%s",
//                    "direccion": "%s"
//                }
//                 """.formatted(
//                            customer.getId(),
//                            customer.getName(),
//                            customer.getDireccion()
//                );
//
//return json;
//    }

    @GET
    @Path("/{id}")
    public Response findById(@PathParam("id") Integer id) {
        var obj = CustomerRest.customers.get(id);

        if (obj == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        return Response.ok(obj).header("cabecera", "123").build();
    }

    @POST
    public void save(@HeaderParam("Content-Type") String contentType, @Context HttpServletRequest request, Customer customer) {
        System.out.println(contentType);
        System.out.println(request.getHeader("Content-Type"));
        System.out.println(customer);
    }

}