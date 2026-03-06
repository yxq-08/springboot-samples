package org.example.springboothello.vo;

public class ResultVO<T> {
    private Integer code;
    private String msg;
    private T data;

    // 已有的 success 方法（保持不变）
    public static <T> ResultVO<T> success(T data) {
        ResultVO<T> vo = new ResultVO<>();
        vo.setCode(200);
        vo.setMsg("success");
        vo.setData(data);
        return vo;
    }

    // ✅ 新增：error 静态方法，供全局异常处理器使用
    public static <T> ResultVO<T> error(Integer code, String msg) {
        ResultVO<T> vo = new ResultVO<>();
        vo.setCode(code);
        vo.setMsg(msg);
        vo.setData(null); // 错误时 data 置空
        return vo;
    }

    // Getter & Setter（保持不变）
    public Integer getCode() { return code; }
    public void setCode(Integer code) { this.code = code; }
    public String getMsg() { return msg; }
    public void setMsg(String msg) { this.msg = msg; }
    public T getData() { return data; }
    public void setData(T data) { this.data = data; }
}