<%@include file="../common/top.jsp"%>
<%@ page import="java.util.List" %>
<%@ page import="csu.web.mypetstore.service.LogService" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<div id="Catalog">
<h2>用户浏览日志</h2>

<%
    // 获取日志列表
    List<String> logs = LogService.getLogs(session);
%>

    <a href="viewLog" class="Button">刷新日志</a>
    <a href="clearLog" class="Button">清空日志</a>
    <a href="mainForm" class="Button">返回主页</a>

<div class="stats">
    <%
        int searches = 0;
        int cartActions = 0;

        if (logs != null) {
            for (String log : logs) {
                if (log.contains("搜索了关键词")) searches++;
                if (log.contains("商品") && (log.contains("添加") || log.contains("移除") || log.contains("更新") || log.contains("结算"))) cartActions++;
            }
        }
    %>
    <p>日志统计:
        总记录数: <%= logs != null ? logs.size() : 0 %> |
        搜索记录: <%= searches %> |
        购物车操作: <%= cartActions %>
    </p>
</div>

<%
    if (logs == null || logs.isEmpty()) {
%>
<div class="empty-message">
    暂无浏览日志记录。
</div>
<%
} else {
%>
<table>
    <thead>
    <tr>
        <th class="timestamp">时间</th>
        <th class="details">详细信息</th>
        <th class="ip">IP地址</th>
    </tr>
    </thead>
    <tbody>
    <%
        // 倒序显示，最新的在最上面
        for (int i = 0; i < logs.size() ; i++) {
            String log = logs.get(i);

            // 解析日志内容以更好地显示
            String timestamp = "";
            String details = "";
            String ip = "";

            try {
                if (log.startsWith("[")) {
                    int endIndex = log.indexOf("]");
                    if (endIndex > 0) {
                        timestamp = log.substring(1, endIndex);
                        log = log.substring(endIndex + 2);
                    }
                }

                // 提取IP地址
                if (log.contains("IP:")) {
                    int ipStart = log.indexOf("IP:") + 3;
                    String temp = log.substring(ipStart).trim();
                    if (temp.contains(" ")) {
                        ip = temp.substring(0, temp.indexOf(" "));
                    } else {
                        ip = temp;
                    }
                    details = log.substring(0,ipStart-5);
                }

            } catch (Exception e) {
                details = log; // 如果解析失败，显示原始日志
            }
    %>
            <tr>
                <td class="timestamp"><%= timestamp %></td>
                <td class="details"><%= details %></td>
                <td class="ip"><%= ip %></td>
            </tr>
<%
    }
%>
    </tbody>
</table>
<%
    }
%>
</div>
<%@include file="../common/bottom.jsp"%>