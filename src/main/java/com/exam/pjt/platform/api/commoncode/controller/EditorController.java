package com.exam.pjt.platform.api.commoncode.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class EditorController {

    @GetMapping("/editor")
    public String editor() {
        return "editor";  // src/main/resources/templates/editor.html 반환
    }

    @PostMapping("/submit")
    @ResponseBody
    public String submitContent(@RequestParam("content") String content) {
        // 전송된 CKEditor 내용 출력 또는 처리
        System.out.println("CKEditor에서 전송된 내용: " + content);
        return "전송 완료: " + content;
    }
}