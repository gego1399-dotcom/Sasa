package Rd;

import java.util.List;

/* renamed from: Rd.b0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0792b0 {

    /* renamed from: a, reason: collision with root package name */
    public String f14108a;

    /* renamed from: b, reason: collision with root package name */
    public int f14109b;

    /* renamed from: c, reason: collision with root package name */
    public List f14110c;

    /* renamed from: d, reason: collision with root package name */
    public byte f14111d;

    public final C0794c0 a() {
        String str;
        List list;
        if (this.f14111d == 1 && (str = this.f14108a) != null && (list = this.f14110c) != null) {
            return new C0794c0(str, this.f14109b, list);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f14108a == null) {
            sb2.append(" name");
        }
        if ((1 & this.f14111d) == 0) {
            sb2.append(" importance");
        }
        if (this.f14110c == null) {
            sb2.append(" frames");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(List list) {
        if (list == null) {
            throw new NullPointerException("Null frames");
        }
        this.f14110c = list;
    }

    public final void c(int i10) {
        this.f14109b = i10;
        this.f14111d = (byte) (this.f14111d | 1);
    }

    public final void d(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f14108a = str;
    }
}
