package com.wipro.sindhu.Prallel_Streams;
import java.util.*;

public class Parallel_Stream {
    public static void main(String[] args) {
        List<Integer> nums = Arrays.asList(3, 4, 5, 6, 8, 7, 3);

        nums.parallelStream()
            .forEach(n -> System.out.println(n + " --- " + Thread.currentThread().getName()));
    }
}
