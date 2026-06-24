package com.victor.apicurso.Models;

import java.util.ArrayList;
import java.util.List;

public class VideoClubModel {

    private String id;

    private List<MovieModel> listaPelisAlqiladas;


    public VideoClubModel(String id, List<MovieModel> listaPelisAlqiladas) {
        this.id = id;
        this.listaPelisAlqiladas = listaPelisAlqiladas;
    }

    public VideoClubModel() {
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<MovieModel> getListaPelisAlqiladas() {
        return listaPelisAlqiladas;
    }

    public void setListaPelisAlqiladas(List<MovieModel> listaPelisAlqiladas) {
        this.listaPelisAlqiladas = listaPelisAlqiladas;
    }


}
