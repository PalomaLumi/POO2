//package br.edu.ifrs.osorio.tads.palomalumi.model;
//
//import jakarta.persistence.*;
//import java.io.Serializable;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Objects;
//
//@Entity
//@Table(name = "leituras_instantaneas")
//public class LeituraInstantanea implements Serializable {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private int seq;
//
////    @Column(nullable = false)
////    private String especie;
////
////    @Column(nullable = false)
////    private int contagem;
////
//    @Column
//    private TipoCenso tipoCenso;
//
//    @ManyToOne
//    @JoinColumn(name = "censo_id")
//    private Censo censo;
//
//    @Column
//    @OneToMany( mappedBy ="id_leitura" )
//    private List<Leitura> leituras = new ArrayList<>();
//
//    public LeituraInstantanea(int seq, TipoCenso tipoCenso, Censo censo) {
//        //this.id = id;
//        this.seq = seq;
//        this.tipoCenso = tipoCenso;
//        this.censo = censo;
//        //this.leituras = leituras;
//    }
//
////public LeituraInstantanea(String especie, int contagem) {
//      // this.especie = especie;
//     // this.contagem = contagem;
////this.
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public Censo getCenso() {
//        return censo;
//    }
//
//    public void setCenso(Censo censo) {
//        this.censo = censo;
//    }
//
//    @Override
//    public boolean equals(Object o) {
//        if (this == o) return true;
//        if (o == null || getClass() != o.getClass()) return false;
//        LeituraInstantanea that = (LeituraInstantanea) o;
//        return Objects.equals(id, that.id);
//    }
//
//    @Override
//    public int hashCode() {
//        return Objects.hash(id);
//    }
//
//    @Override
//    public String toString() {
//        return "LeituraInstantanea{" +
//                "id=" + id +
//                '}';
//    }
//
//}
//
//

