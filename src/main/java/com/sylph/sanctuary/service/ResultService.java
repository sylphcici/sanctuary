package com.sylph.sanctuary.service;

import com.sylph.sanctuary.model.Result;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

public interface ResultService {
    boolean insert(Result testResult);

    List<Result> selectByKeyWord(int page, int limit, String keyWord1);

    int count();

    List<Result> selectAll(int page, int limit);

    boolean deleteById(Integer id);
}
