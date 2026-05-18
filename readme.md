# Phân tích logic

Client nhận về:

```text
[Movie@3a1b2c3d, Movie@4f2e1a0b]
```

thay vì JSON vì method `getMovies()` đang trả về kiểu `String` và sử dụng:

```java
return movies.toString();
```

`movies` là `List<Movie>`, khi gọi `toString()` Java sẽ gọi `toString()` của từng object `Movie`. Tuy nhiên class `Movie` không override phương thức `toString()`, nên Java dùng `toString()` mặc định của class `Object` với định dạng:

```text
ClassName@HashCode
```

Ví dụ:

```text
Movie@3a1b2c3d
```

Do đó API trả về chuỗi text thay vì JSON hợp lệ, khiến frontend không thể parse dữ liệu.

Trong Spring Boot, cần trả về `List<Movie>` thay vì `String` để framework tự động convert object sang JSON bằng Jackson.