package com.java.solid_principle.web;

import com.java.solid_principle.object.request.ArrayListRequest;
import com.java.solid_principle.service.ListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("v1/list")
public class ListController {

    @Autowired
    private ListService listService;

    @PostMapping(value = "/arrayList")
    public List arrayList(@RequestBody ArrayListRequest arrayListRequest) {
        return listService.processArrayList(arrayListRequest.getItem());
    }

}
