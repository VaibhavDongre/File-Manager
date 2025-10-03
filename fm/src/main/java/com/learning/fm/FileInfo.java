package com.learning.fm;

import java.util.Date;

public class FileInfo {
    private String name;
    private long size;
    private Date lastModified;

    public FileInfo(String name, long size, Date lastModified) {
        this.name = name;
        this.size = size;
        this.lastModified = lastModified;
    }

    public String getName() {
        return name;
    }

    public long getSize() {
        return size;
    }

    public Date getLastModified() {
        return lastModified;
    }
}
