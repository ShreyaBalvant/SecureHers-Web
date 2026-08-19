package com.securehers.data;
import jakarta.persistence.*; import java.time.Instant;
@Entity @Table(name="feedback") public class FeedbackEntity { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(optional=false) private EdgeEntity edge; private int rating; private Instant createdAt=Instant.now(); protected FeedbackEntity(){} public FeedbackEntity(EdgeEntity e,int r){edge=e;rating=r;} public EdgeEntity getEdge(){return edge;} public int getRating(){return rating;} }
