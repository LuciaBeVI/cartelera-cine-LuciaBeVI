package com.tonolandia.demo.mapper;

import com.tonolandia.demo.domain.Pelicula;
import com.tonolandia.demo.dto.PeliculaRequest;
import com.tonolandia.demo.dto.PeliculaResponse;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-12T23:48:15-0400",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.16 (Amazon.com Inc.)"
)
@Component
public class PeliculaMapperImpl implements PeliculaMapper {

    @Override
    public Pelicula toEntity(PeliculaRequest req) {
        if ( req == null ) {
            return null;
        }

        Pelicula.PeliculaBuilder pelicula = Pelicula.builder();

        pelicula.titulo( req.getTitulo() );
        pelicula.duracionMin( req.getDuracionMin() );

        return pelicula.build();
    }

    @Override
    public PeliculaResponse toResponse(Pelicula entity) {
        if ( entity == null ) {
            return null;
        }

        PeliculaResponse.PeliculaResponseBuilder peliculaResponse = PeliculaResponse.builder();

        peliculaResponse.id( entity.getId() );
        peliculaResponse.titulo( entity.getTitulo() );
        peliculaResponse.duracionMin( entity.getDuracionMin() );

        return peliculaResponse.build();
    }
}
