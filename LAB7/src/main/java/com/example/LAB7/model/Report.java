package com.example.LAB7.model;

import java.io.Serializable;

public interface Report {
    Serializable getGroup(); // Trả về đối tượng Category

    Double getSum();

    Long getCount();
}