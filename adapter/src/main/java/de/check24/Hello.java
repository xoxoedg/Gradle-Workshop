package de.check24;

import org.apache.commons.io.FileUtils;

public class Hello {

    public static void main(String[] args) {
        System.out.println(FileUtils.getTempDirectory());
    }
}
