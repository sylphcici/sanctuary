package com.sylph.sanctuary.controller.teacher;

import com.sylph.sanctuary.model.Label;
import com.sylph.sanctuary.service.LabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class LabelController {
    @Autowired
    private LabelService labelService;

    @RequestMapping("/teacher/label/list")
    public List<Label> list() {
        List<Label> labels = labelService.selectAll();
        return labels;
    }
}
