package com.sylph.sanctuary.service.impl;

import com.sylph.sanctuary.mapper.LabelMapper;
import com.sylph.sanctuary.model.Label;
import com.sylph.sanctuary.service.LabelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LabelServiceImpl implements LabelService {
    @Autowired
    private LabelMapper labelMapper;

    @Override
    public List<Label> selectAll() {
        return labelMapper.selectAll();
    }
}
