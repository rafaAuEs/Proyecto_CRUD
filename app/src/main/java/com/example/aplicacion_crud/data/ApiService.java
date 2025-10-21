package com.example.aplicacion_crud.data;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.DELETE;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;

public interface ApiService {
    @GET("/contacts")
    Call<List<Contact>> getContacts();

    @POST("/contacts")
    Call<Contact> createContact(@Body Contact contact);

    @PUT("/contacts/{id}")
    Call<Contact> updateContact(@Path("id") String id, @Body Contact contact);

    @DELETE("/contacts/{id}")
    Call<Void> deleteContact(@Path("id") String id);
}


