package com.klu.calculator;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class CalcController {

    @GetMapping("/add/{a}/{b}")
    public Map<String, Integer> add(@PathVariable int a,
                                    @PathVariable int b) {

        Map<String, Integer> res = new HashMap<>();
        res.put("A", a);
        res.put("B", b);
        res.put("result", a + b);

        return res;
    }
}
