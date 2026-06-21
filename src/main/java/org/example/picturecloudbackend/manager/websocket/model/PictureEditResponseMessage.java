package org.example.picturecloudbackend.manager.websocket.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.picturecloudbackend.model.vo.user.UserVO;

/**
 * 图片编辑响应请求
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PictureEditResponseMessage {
    /**
     * 消息类型: INFO、ERROR、ENTER_EDIT、EXIT_EDIT、EDIT_ACTION
     */
    private String type;
    /**
     * 消息
     */
    private String message;
    /**
     * 执行编辑动作
     */
    private String editAction;
    /**
     * 用户信息
     */
    private UserVO user;
}
