package w3;

import C2.y;
import Rh.C;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import z2.C5372A;
import z2.E;
import z2.InterfaceC5374C;

/* renamed from: w3.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5085a implements InterfaceC5374C {

    /* renamed from: a, reason: collision with root package name */
    public final int f56928a;

    /* renamed from: b, reason: collision with root package name */
    public final String f56929b;

    /* renamed from: c, reason: collision with root package name */
    public final String f56930c;

    /* renamed from: d, reason: collision with root package name */
    public final int f56931d;

    /* renamed from: e, reason: collision with root package name */
    public final int f56932e;

    /* renamed from: f, reason: collision with root package name */
    public final int f56933f;

    /* renamed from: g, reason: collision with root package name */
    public final int f56934g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[] f56935h;

    public C5085a(int i10, String str, String str2, int i11, int i12, int i13, int i14, byte[] bArr) {
        this.f56928a = i10;
        this.f56929b = str;
        this.f56930c = str2;
        this.f56931d = i11;
        this.f56932e = i12;
        this.f56933f = i13;
        this.f56934g = i14;
        this.f56935h = bArr;
    }

    public static C5085a d(y yVar) {
        int m = yVar.m();
        String p10 = E.p(yVar.x(yVar.m(), StandardCharsets.US_ASCII));
        String x10 = yVar.x(yVar.m(), StandardCharsets.UTF_8);
        int m6 = yVar.m();
        int m8 = yVar.m();
        int m10 = yVar.m();
        int m11 = yVar.m();
        int m12 = yVar.m();
        byte[] bArr = new byte[m12];
        yVar.k(0, m12, bArr);
        return new C5085a(m, p10, x10, m6, m8, m10, m11, bArr);
    }

    @Override // z2.InterfaceC5374C
    public final void b(C5372A c5372a) {
        c5372a.a(this.f56928a, this.f56935h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C5085a.class == obj.getClass()) {
            C5085a c5085a = (C5085a) obj;
            if (this.f56928a == c5085a.f56928a && this.f56929b.equals(c5085a.f56929b) && this.f56930c.equals(c5085a.f56930c) && this.f56931d == c5085a.f56931d && this.f56932e == c5085a.f56932e && this.f56933f == c5085a.f56933f && this.f56934g == c5085a.f56934g && Arrays.equals(this.f56935h, c5085a.f56935h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f56935h) + ((((((((C.e(C.e((527 + this.f56928a) * 31, 31, this.f56929b), 31, this.f56930c) + this.f56931d) * 31) + this.f56932e) * 31) + this.f56933f) * 31) + this.f56934g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f56929b + ", description=" + this.f56930c;
    }
}
