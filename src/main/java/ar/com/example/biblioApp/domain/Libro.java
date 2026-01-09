package ar.com.example.biblioApp.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;
    private String dueno;
    private boolean fuePrestado;

    @ManyToOne
    @JoinColumn(name = "nombre_autor")
    private Autor autor;
    
    @ManyToOne
    @JoinColumn(name = "nombre_categoria")
    private Categoria categoria;

}
