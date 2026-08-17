package com.tka.mapper;

import com.tka.model.Operator;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OperatorMapper {

    public static Operator map(
            Map<String, String> data) {
    	

        List<String> connectMethods =
                Arrays.stream(
                        data.getOrDefault("Prefered Way to Connect","")
                                .split(","))
                        .map(String::trim)
                        .filter(s -> !s.isBlank())
                        .collect(Collectors.toList());

        return new Operator(
                data.get("ID"),
                data.get("Person"),
                data.get("For"),
                connectMethods,
                data.get("Contact"),
                data.get("Timings")
        );
    }
}