package io.github.mangi.eta.agent.model

import org.json.JSONArray
import org.json.JSONObject

internal object AgentBrowserToolCatalog {
    fun appendTo(tools: JSONArray) {
        tools.put(
            AgentToolSchema.function(
                name = "browser_use",
                description = "操作 Fta 共享的离屏 Agent 浏览器，不会切换到外部浏览器。一次调用只执行一个 action；网页浏览通常先 navigate，再用 get_readable 提取正文，或用 find_elements 查找可交互元素。需要把 URI 显式交给外部应用时使用 open_uri。",
                parameters = JSONObject()
                    .put("type", "object")
                    .put(
                        "properties",
                        JSONObject()
                            .put(
                                "action",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "本次唯一执行的浏览器动作。")
                                    .put(
                                        "enum",
                                        JSONArray()
                                            .put("navigate")
                                            .put("get_readable")
                                            .put("get_text")
                                            .put("find_elements")
                                            .put("click")
                                            .put("type")
                                            .put("scroll")
                                            .put("screenshot")
                                            .put("get_page_info")
                                            .put("go_back")
                                            .put("go_forward")
                                            .put("reload")
                                            .put("wait_for_selector")
                                            .put("evaluate")
                                            .put("select_option")
                                            .put("hover")
                                            .put("press_key")
                                            .put("page_style")
                                            .put("wait_for_load")
                                            .put("click_text")
                                            .put("cookie")
                                            .put("tab")
                                    )
                            )
                            .put(
                                "url",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "navigate 要访问的 URL。")
                            )
                            .put(
                                "desktop_mode",
                                JSONObject()
                                    .put("type", "boolean")
                                    .put("description", "navigate 时是否切换为 PC 桌面版 User-Agent 与宽视口。遇到小红书、微博、知乎等在移动端引导打开 App 的网页时建议设为 true。")
                            )
                            .put(
                                "ua",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "navigate 时的 User-Agent 档位：default（WebView 默认）/ desktop / iphone / android。默认 desktop_mode 仍可用。")
                                    .put("enum", JSONArray().put("default").put("desktop").put("iphone").put("android"))
                            )
                            .put(
                                "selector",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "click、type、get_text、find_elements 或 wait_for_selector 使用的 CSS selector。")
                            )
                            .put(
                                "text",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "type 要输入的文本。只会发送给工具，不会显示在运行摘要中。")
                            )
                            .put(
                                "submit",
                                JSONObject()
                                    .put("type", "boolean")
                                    .put("description", "type 输入后是否提交所在表单，默认 false。")
                            )
                            .put(
                                "coordinate_x",
                                JSONObject()
                                    .put("type", "integer")
                                    .put("description", "click 或 type 的视口 X 坐标，和 coordinate_y 一起使用。")
                            )
                            .put(
                                "coordinate_y",
                                JSONObject()
                                    .put("type", "integer")
                                    .put("description", "click 或 type 的视口 Y 坐标，和 coordinate_x 一起使用。")
                            )
                            .put(
                                "amount",
                                JSONObject()
                                    .put("type", "integer")
                                    .put("description", "scroll 的滚动像素量。")
                            )
                            .put(
                                "direction",
                                JSONObject()
                                    .put("type", "string")
                                    .put("enum", JSONArray().put("up").put("down"))
                                    .put("description", "scroll 的滚动方向。")
                            )
                            .put(
                                "offset",
                                JSONObject()
                                    .put("type", "integer")
                                    .put("description", "get_readable 或 get_text 的文本起始偏移，默认 0。")
                            )
                            .put(
                                "max_chars",
                                JSONObject()
                                    .put("type", "integer")
                                    .put("description", "get_readable 或 get_text 最多返回的文本字符数。")
                            )
                            .put(
                                "read_image",
                                JSONObject()
                                    .put("type", "boolean")
                                    .put("description", "screenshot 时是否把截图附给模型直接查看，默认 true。")
                            )
                            .put(
                                "script",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "evaluate：要执行的 JS 函数体，需要用 return 返回结果（可返回字符串/数字/对象/数组）。执行环境是页面的 window 上下文。")
                            )
                            .put(
                                "value",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "select_option：按 <option> 的 value 选中。")
                            )
                            .put(
                                "label",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "select_option：按 <option> 的可见文字选中。")
                            )
                            .put(
                                "key",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "press_key：要发送的按键名，如 Enter、Escape、Tab、ArrowDown、Backspace、Space、PageDown。")
                            )
                            .put(
                                "text_zoom",
                                JSONObject()
                                    .put("type", "integer")
                                    .put("description", "page_style：页面文字缩放百分比 50~200。")
                            )
                            .put(
                                "dark_mode",
                                JSONObject()
                                    .put("type", "boolean")
                                    .put("description", "page_style：强制深色（纯 CSS 注入，不改网页自身样式）。")
                            )
                            .put(
                                "state",
                                JSONObject()
                                    .put("type", "string")
                                    .put("enum", JSONArray().put("visible").put("hidden"))
                                    .put("description", "wait_for_selector：等元素出现（visible，默认）还是等它隐藏/消失（hidden）。")
                            )
                            .put(
                                "nth",
                                JSONObject()
                                    .put("type", "integer")
                                    .put("description", "click_text：多個文本匹配时选第几个，从 0 开始，默认 0。")
                            )
                            .put(
                                "pierce",
                                JSONObject()
                                    .put("type", "boolean")
                                    .put("description", "find_elements：是否穿透 shadow DOM 与同源 iframe，默认 false。")
                            )
                            .put(
                                "full_page",
                                JSONObject()
                                    .put("type", "boolean")
                                    .put("description", "screenshot：是否截整页（capturePicture），默认 false 只截视口。")
                            )
                            .put(
                                "op",
                                JSONObject()
                                    .put("type", "string")
                                    .put("enum", JSONArray().put("list").put("new").put("switch").put("close"))
                                    .put("description", "tab：操作类型，list / new / switch / close。")
                            )
                            .put(
                                "index",
                                JSONObject()
                                    .put("type", "integer")
                                    .put("description", "tab 的 switch/close：目标 tab 索引（从 0 开始）。")
                            )
                            .put(
                                "cookies",
                                JSONObject()
                                    .put("type", "string")
                                    .put("description", "cookie：要写入的 cookie，格式 a=1; b=2。留空则读当前 url 的 cookie。")
                            )
                            .put(
                                "block_images",
                                JSONObject()
                                    .put("type", "boolean")
                                    .put("description", "page_style：是否拦截图片请求（省流量，默认 false）。")
                            )
                            .put(
                                "timeout_ms",
                                JSONObject()
                                    .put("type", "integer")
                                    .put("description", "navigate 或 wait_for_selector 的超时毫秒数。")
                            )
                    )
                    .put("required", JSONArray().put("action"))
            )
        )
    }

}
