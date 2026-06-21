package org.example.picturecloudbackend.manager.websocket.model.enums;

import lombok.Getter;

@Getter
public enum PictureEditMessageTypeEnum {
    INFO();
    private String text;
    private String value;
}
