package com.itheima.myagent.modal.entity;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public class Report implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    String title;
    List<String> content;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public List<String> getContent() {
        return content;
    }

    public void setContent(List<String> content) {
        this.content = content;
    }

    @Override
    public String toString() {
        return "Report{" +
                "title='" + title + '\'' +
                ", content=" + content +
                '}';
    }
}
