<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.ArrayList" %>

<%
request.setCharacterEncoding("utf-8");

// 삭제할 인덱스
String indexParam = request.getParameter("index");

if (indexParam != null) {
    int index = Integer.parseInt(indexParam);

    ArrayList<String> msgs =
        (ArrayList<String>) application.getAttribute("msgs");

    if (msgs != null && index >= 0 && index < msgs.size()) {
        msgs.remove(index);
    }
}

// 다시 목록 페이지로 이동
response.sendRedirect("twitter_list.jsp");
%>