package com.github.mathews.dependency;

import lombok.Data;

/**
 * @author github.com/Mboscolo1
 */
@Data
public class DownloadResponse {
    private final boolean success;
    private final byte[] content;
}