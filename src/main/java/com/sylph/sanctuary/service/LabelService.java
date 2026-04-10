package com.sylph.sanctuary.service;

import com.sylph.sanctuary.model.Label;
import org.springframework.stereotype.Service;

import java.util.List;


public interface LabelService {
    List<Label> selectAll();

}
