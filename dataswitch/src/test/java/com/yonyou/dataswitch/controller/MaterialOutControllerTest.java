package com.yonyou.dataswitch.controller;

import com.yonyou.dataswitch.base.utils.JacksonUtils;
import lombok.extern.slf4j.Slf4j;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RunWith(SpringRunner.class)
@SpringBootTest
@Slf4j
public class MaterialOutControllerTest {

    @Resource
    private MaterialOutController materialOutController;


    @Test
    public void test_getMaterialOutInfo() throws Exception {
        //构造参数
        Map<String, Object> inputParams = new HashMap<>();
        Map<String,Object> indata = new HashMap<>();
        indata.put("sourcebillcode","CKSQ20260403000001");
        inputParams.put("indata", indata);

        try {
            String result = materialOutController.getMaterialOutInfo(inputParams);
        } catch (NullPointerException e) {
        }
    }
    @Test
    public void test_saveMaterialOutInfo() throws Exception {
        //构造参数
        Map<String, Object> inputParams = new HashMap<>();
//        Map<String,Object> indata = new HashMap<>();
//        indata.put("sourcebillcode","CKSQ20260806000001");
//        List<Map<String,Object>> productinfo = new ArrayList<>();
//        Map<String,Object> productinfo1 = new HashMap<>();
//        productinfo1.put("product","0002000002");
//        productinfo1.put("batchno","20260525");
//        productinfo1.put("qty",1);
//        productinfo.add(productinfo1);
////一次修改一单多个表体数据：
//        productinfo1 = new HashMap<>();
//        productinfo1.put("product","0002000002");
//        productinfo1.put("batchno","20260527");
//        productinfo1.put("qty",2);
//        productinfo.add(productinfo1);
////一次修改一单多个表体数据：
//        productinfo1 = new HashMap<>();
//        productinfo1.put("product","0001000002");
//        productinfo1.put("batchno","3456");
//        productinfo1.put("qty",3);
//        productinfo.add(productinfo1);
//        indata.put("productinfo", productinfo);
//        inputParams.put("indata", indata);
//        直接根据字符串转：
        String inputString="{\"indata\":{\"sourcebillcode\":\"CKSQ20260816000176\",\"productinfo\":[{\"product\":\"040100179\",\"batchno\":\"6216HS\",\"qty\":1520.3739},{\"product\":\"040100178\",\"batchno\":\"6216HS\",\"qty\":1401},{\"product\":\"030100009\",\"batchno\":\"5122GS/K25A035\",\"qty\":286.6},{\"product\":\"030100009\",\"batchno\":\"5123GS/K25A035\",\"qty\":13.1},{\"product\":\"010100002\",\"batchno\":\"25160\",\"qty\":29.95}]}}\n";
        inputParams=JacksonUtils.toMap(inputString);
        try {
            String result = materialOutController.saveMaterialOutInfo(inputParams);
        } catch (NullPointerException e) {
        }
    }
}