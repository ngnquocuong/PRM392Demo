# Android Starter Kit — SOLID Blueprint (Single File)

## 0) Mục tiêu
- Gom kiến thức Ch.1–8 của *Android How to Program (GE, 2nd)* vào một app.
- Tuân thủ **SOLID**:  
  **S**ingle Responsibility • **O**pen/Closed • **L**iskov • **I**nterface Segregation • **D**ependency Inversion.

## 1) Tổng quan kiến trúc (Clean-ish, tối giản)
- **ui/** (Activity/View) — chỉ xử lý hiển thị & event, gọi UseCase qua interface.
- **domain/** (UseCase + Entity + Repository Port) — luật nghiệp vụ, không phụ thuộc Android.
- **data/** (Repository Impl + DataSource) — SQLite/Prefs/Assets/MediaStore/Net.
- **core/** (DI “ServiceRegistry”, utils, Result, Threading).

> Mỗi feature (welcome, tip, search, quiz, cannon, doodlz, addressbook) lặp lại 3 vòng tròn trên.

```
app/
 ├─ core/
 ├─ ui/{home,welcome,tip,search,quiz,cannon,doodlz,addressbook}
 ├─ domain/{welcome,tip,search,quiz,cannon,doodlz,addressbook}
 └─ data/{...}
```

## 2) Quy ước chung
- **DI**: qua **constructor** + `ServiceRegistry` (tối giản, không thêm thư viện).
- **Kết quả**: dùng `Result<T>` (Success/Failure).
- **Luồng**: UI gọi UseCase trên main; UseCase có thể ủy thác I/O sang background (thread pool đơn giản).
- **LSP/ISP**: Repository interface hẹp theo từng use case; Activity chỉ biết ViewContract nhỏ.

(Full SOLID architecture content omitted for brevity...)
