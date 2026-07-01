public class kha2 {
    public static void main(String[] args) {
        int iterations = 1000000; // 1 triệu lần theo yêu cầu đề bài

        long startTimeString = System.currentTimeMillis();
        String str = "Hello";

        for (int i = 0; i < iterations; i++) {
            str += " World";
        }
        long endTimeString = System.currentTimeMillis();
        long durationString = endTimeString - startTimeString;
        System.out.println("Thời gian thực hiện với String: " + durationString + " ms");


        long startTimeBuilder = System.currentTimeMillis();
        StringBuilder sbBuilder = new StringBuilder("Hello");
        for (int i = 0; i < iterations; i++) {
            sbBuilder.append(" World");
        }
        long endTimeBuilder = System.currentTimeMillis();
        long durationBuilder = endTimeBuilder - startTimeBuilder;
        System.out.println("Thời gian thực hiện với StringBuilder: " + durationBuilder + " ms");

        long startTimeBuffer = System.currentTimeMillis();
        StringBuffer sbBuffer = new StringBuffer("Hello");
        for (int i = 0; i < iterations; i++) {
            sbBuffer.append(" World");
        }
        long endTimeBuffer = System.currentTimeMillis();
        long durationBuffer = endTimeBuffer - startTimeBuffer;
        System.out.println("Thời gian thực hiện với StringBuffer: " + durationBuffer + " ms");


        System.out.println("\nNhận xét:");
        System.out.println("- String: Không hiệu quả cho phép nối chuỗi nhiều lần do tạo ra nhiều đối tượng mới trong bộ nhớ heap.");
        System.out.println("- StringBuilder: Hiệu quả và nhanh chóng, thích hợp cho nhiều thao tác nối chuỗi trong một luồng (Single-thread).");
        System.out.println("- StringBuffer: Tương tự như StringBuilder nhưng an toàn với đa luồng (Multi-thread), có thể chậm hơn một chút do cơ chế đồng bộ hóa (synchronized).");
    }
}
