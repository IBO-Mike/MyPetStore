package csu.web.mypetstore.service;

import javax.servlet.http.*;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LogService {
    // Session中存储浏览日志的键名
    private static final String USER_LOGS = "userLogs";
    private static final int MAX_LOG_SIZE = 100;

    //私有辅助方法
    private static void addToSessionLogs(HttpSession session, String logEntry) {
        @SuppressWarnings("unchecked")
        List<String> logs = (List<String>) session.getAttribute(USER_LOGS);
        if (logs == null) {
            logs = new ArrayList<>();
        }

        // 限制日志数量
        if (logs.size() >= MAX_LOG_SIZE) {
            logs.remove(0);
        }

        logs.add(logEntry);
        session.setAttribute(USER_LOGS,logs);
    }

    //记录浏览了日志
    public static void logView(HttpSession session, HttpServletRequest req,String pageTitle) {
        if (session == null || req == null) {
            return;
        }
        // 获取用户信息
        String userName = (String) session.getAttribute("loginUserId");
        String ipAddress = req.getRemoteAddr();
        // 格式化时间戳
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        // 构建浏览记录
        String browseRecord = String.format(
                "[%s] 用户：%s 访问了页面: %s | IP: %s ",
                timestamp,
                userName != null ? userName : "匿名用户",
                pageTitle,
                ipAddress
        );

        // 将浏览记录保存到session
        addToSessionLogs(session, browseRecord);
    }

    //记录浏览的类别
    public static void logCategoryView(HttpSession session, HttpServletRequest req,String productName) {
        if (session == null || req == null) {
            return;
        }

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String ipAddress = req.getRemoteAddr();
        String userName = (String) session.getAttribute("loginUserId");
        String productRecord = String.format(
                "[%s] 用户%s 浏览了分类: %s | IP: %s",
                timestamp,
                userName != null ? userName : "匿名用户",
                productName,
                ipAddress
        );
        addToSessionLogs(session, productRecord);
    }

    //记录浏览商品
    public static void logProductView(HttpSession session, HttpServletRequest req,String itemId) {
        if (session == null || req == null) {
            return;
        }

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String ipAddress = req.getRemoteAddr();
        String userName = (String) session.getAttribute("loginUserId");
        String productRecord = String.format(
                "[%s] 用户%s 浏览了商品: %s | IP: %s",
                timestamp,
                userName != null ? userName : "匿名用户",
                itemId,
                ipAddress
        );
        addToSessionLogs(session, productRecord);
    }

    //记录搜索
    public static void logSearch(HttpSession session, HttpServletRequest req,String keyword) {
        if (session == null || req == null) {
            return;
        }

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String userName = (String) session.getAttribute("loginUserId");
        String ipAddress = req.getRemoteAddr();
        String searchRecord = String.format(
                "[%s] 用户%s 搜索了关键词: \"%s\" | IP: %s",
                timestamp,
                userName != null ? userName : "匿名用户",
                keyword,
                ipAddress
        );
        addToSessionLogs(session, searchRecord);
    }

    //记录购物车操作（+ - update）
    public static void logCartAction1(HttpSession session, HttpServletRequest req,
                                     String action, String itemId, String itemName, int quantity) {
        if (session == null || req == null) {
            return;
        }

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String userName = (String) session.getAttribute("loginUserId");
        String ipAddress = req.getRemoteAddr();
        String cartRecord = String.format(
                "[%s] 用户%s %s了商品: %s (ID:%s) | 数量: %d | IP: %s",
                timestamp,
                userName != null ? userName : "匿名用户",
                action,
                itemName,
                itemId,
                quantity,
                ipAddress
        );
        addToSessionLogs(session, cartRecord);
    }

    public static void logCartAction2(HttpSession session, HttpServletRequest req,
                                     String action, String itemId, String itemName) {
        if (session == null || req == null) {
            return;
        }

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String userName = (String) session.getAttribute("loginUserId");
        String ipAddress = req.getRemoteAddr();
        String cartRecord = String.format(
                "[%s] 用户%s %s了商品: %s (ID:%s) | IP: %s",
                timestamp,
                userName != null ? userName : "匿名用户",
                action,
                itemName,
                itemId,
                ipAddress
        );
        addToSessionLogs(session, cartRecord);
    }

    public static void logCartAction3(HttpSession session, HttpServletRequest req,
                                      String action) {
        if (session == null || req == null) {
            return;
        }

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String userName = (String) session.getAttribute("loginUserId");
        String ipAddress = req.getRemoteAddr();
        String cartRecord = String.format(
                "[%s] 用户%s %s了商品 | IP: %s",
                timestamp,
                userName != null ? userName : "匿名用户",
                action,
                ipAddress
        );
        addToSessionLogs(session, cartRecord);
    }

    //提交订单
    public static void logOrder(HttpSession session, HttpServletRequest req) {
        if (session == null || req == null) {
            return;
        }

        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
        String userName = (String) session.getAttribute("loginUserId");
        String ipAddress = req.getRemoteAddr();
        String cartRecord = String.format(
                "[%s] 用户%s 提交了订单 | IP: %s",
                timestamp,
                userName != null ? userName : "匿名用户",
                ipAddress
        );
        addToSessionLogs(session, cartRecord);
    }

    public static List<String> getLogs(HttpSession session) {
        if (session != null) {
            @SuppressWarnings("unchecked")
            List<String> logs = (List<String>) session.getAttribute(USER_LOGS);
            if (logs != null) {
                // 返回倒序列表，最新的在前
                List<String> reversed = new ArrayList<>(logs);
                java.util.Collections.reverse(reversed);
                return reversed;
            }
        }
        return new ArrayList<>();
    }

    //清空日志
    public static void clearLogs(HttpSession session) {
        if (session != null) {
            session.removeAttribute(USER_LOGS);
        }
    }
}
