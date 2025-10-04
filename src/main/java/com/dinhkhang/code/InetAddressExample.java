package com.dinhkhang.code;


import java.net.InetAddress;
import java.net.UnknownHostException;

public class InetAddressExample {

    public static void main(String[] args) throws UnknownHostException {

        InetAddress ip = InetAddress.getLocalHost();
        System.out.println("Host Name: " + ip.getHostName());
        System.out.println("IP Address: " + ip.getHostAddress());

        ip = InetAddress.getByName("www.studytonight.com");
        System.out.println("\nHost Name: " + ip.getHostName());
        System.out.println("IP Address: " + ip.getHostAddress());

        System.out.println("\nAll address of google: ");
        InetAddress sw[] = InetAddress.getAllByName("www.google.com");
        for (int i = 0; i < sw.length; i++) {
            System.out.println(sw[i]);
        }
    }
}
//1. Lập trình mạng trong Java là gì?
//Là việc viết ứng dụng cho phép các tiến trình giao tiếp qua mạng.
//Java hỗ trợ qua socket và gói java.net.
//
//2. Các khái niệm cốt lõi trong giao tiếp mạng:
//
//Port: xác định ứng dụng (0–65535, ví dụ 80 = HTTP).
//
//IP Address: định danh duy nhất một máy trên mạng.
//
//MAC Address: định danh phần cứng (NIC).
//
//Protocol: bộ quy tắc giao tiếp (TCP, UDP, HTTP…).
//
//3. TCP vs UDP:
//
//TCP: hướng kết nối, tin cậy, chậm hơn → dùng cho truyền file, web.
//
//UDP: không kết nối, nhanh, không tin cậy → dùng cho truyền video/voice.
//
//4. Ba lớp cốt lõi trong java.net:
//
//URL: biểu diễn địa chỉ tài nguyên (http, ftp…), có các method getProtocol(), getHost(), openConnection().
//
//URLConnection: tương tác với tài nguyên (đọc/ghi stream).
//



//InetAddress: đại diện cho IP, tạo qua getLocalHost(), getByName().