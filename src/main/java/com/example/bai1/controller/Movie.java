package com.example.bai1.controller;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Movie {
    private String movieId;
    private String title;
    private String genre;
    private double rating;
}
