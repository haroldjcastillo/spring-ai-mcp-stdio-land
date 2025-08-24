package com.github.haroldjcastillo.springai.mcp.stdio;

public record Session(
    String day, String time, String title, String type, String[] speakers, String room) {}
