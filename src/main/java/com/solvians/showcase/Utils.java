package com.solvians.showcase;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Utils {

    public static List<Integer> processToSingleDigits(List<Integer> originalList) {
        return originalList.stream()
                .flatMap(n -> n > 9 ? Stream.of(n/10, n%10) : Stream.of(n))
                .collect(Collectors.toList());
    }
}
