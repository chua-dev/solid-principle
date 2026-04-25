package com.java.solid_principle.service.impl;

import com.java.solid_principle.service.ListService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ListServiceImpl implements ListService {

    @Override
    public List processArrayList(List arrayList) {
        List<String> converted = new ArrayList<>(arrayList);
        return converted.stream()
                .map(String::toUpperCase)
                .toList();
    }
}
