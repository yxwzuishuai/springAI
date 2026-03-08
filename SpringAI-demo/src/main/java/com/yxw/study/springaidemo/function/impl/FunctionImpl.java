package com.yxw.study.springaidemo.function.impl;

import com.yxw.study.springaidemo.function.MyFunction;

public class FunctionImpl {






    public void testFunction(MyFunction function){

        String key = "666";

        String excute = function.excute(key);


        System.out.println(excute);
    }


    public static void main(String[] args) {
        FunctionImpl function = new FunctionImpl();

        function.testFunction(item -> item + "666");
    }
}
