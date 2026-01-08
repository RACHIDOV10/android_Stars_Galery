package com.example.starsgallery.service;

import com.example.starsgallery.beans.Star;
import com.example.starsgallery.dao.IDao;

import java.util.ArrayList;
import java.util.List;

public class StarService implements IDao<Star> {
    private List<Star> stars;
    private  static  StarService instance;

    private StarService() {
        stars = new ArrayList<>();
        seed();
    }

    public static StarService getInstance() {
        if (instance == null) {
            synchronized (StarService.class) {
                if (instance == null) instance = new StarService();
            }
        }
        return instance;
    }

    private void seed() {
        stars.add(new Star("Cristiano Ronaldo", "https://img.uefa.com/imgml/TP/players/17/2026/324x324/63706.jpg", 4.5f));
        stars.add(new Star("Lionel Messi", "https://img.uefa.com/imgml/TP/players/2020/2022/324x324/95803.jpg", 4.2f));
        stars.add(new Star("Jude Bellingham", "https://img.uefa.com/imgml/TP/players/17/2026/324x324/250128377.jpg", 4f));
        stars.add(new Star("Kylian Mbappe", "https://img.uefa.com/imgml/TP/players/17/2026/324x324/250076574.jpg", 4.8f));
        stars.add(new Star("Fede Valverde", "https://img.uefa.com/imgml/TP/players/1/2026/324x324/250101284.jpg", 4.5f));
        stars.add(new Star("Lamine Yamal", "https://img.uefa.com/imgml/TP/players/1/2026/324x324/250176450.jpg", 4.5f));
        stars.add(new Star("Arda Guller", "https://img.uefa.com/imgml/TP/players/17/2026/324x324/250161881.jpg", 3.5f));
        stars.add(new Star("Vinicuis Junior", "https://img.uefa.com/imgml/TP/players/1/2026/324x324/250121533.jpg", 4.5f));
        stars.add(new Star("Kevine De Bruyne", "https://img.uefa.com/imgml/TP/players/17/2026/324x324/250008901.jpg", 3f));

    }

    @Override public boolean create(Star o) { return stars.add(o); }
    @Override public boolean update(Star o) {
        for (Star s : stars) {
            if (s.getId() == o.getId()) {
                s.setName(o.getName());
                s.setImg(o.getImg());
                s.setRating(o.getRating());
                return true;
            }
        }
        return false;
    }
    @Override public boolean delete(Star o) { return stars.remove(o); }
    @Override public Star findById(int id) {
        for (Star s : stars) if (s.getId() == id) return s;
        return null;
    }
    @Override public List<Star> findAll() { return stars; }
}


