package com.backend.ticojobs.DTO;

public class UbicacionDTO {
    String provincia;
    String canton;
    String districto;
    String detalles;
    String coordenadas;

    public UbicacionDTO(String coordenadas, String detalles, String districto, String canton, String provincia) {
        this.coordenadas = coordenadas;
        this.detalles = detalles;
        this.districto = districto;
        this.canton = canton;
        this.provincia = provincia;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getCanton() {
        return canton;
    }

    public void setCanton(String canton) {
        this.canton = canton;
    }

    public String getDetalles() {
        return detalles;
    }

    public String getDistricto() {
        return districto;
    }

    public void setDistricto(String districto) {
        this.districto = districto;
    }

    public void setDetalles(String detalles) {
        this.detalles = detalles;
    }

    public String getCoordenadas() {
        return coordenadas;
    }

    public void setCoordenadas(String coordenadas) {
        this.coordenadas = coordenadas;
    }
}
