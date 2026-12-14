package Rd;

import java.util.List;

/* loaded from: classes3.dex */
public final class C {

    /* renamed from: a, reason: collision with root package name */
    public int f13953a;

    /* renamed from: b, reason: collision with root package name */
    public String f13954b;

    /* renamed from: c, reason: collision with root package name */
    public int f13955c;

    /* renamed from: d, reason: collision with root package name */
    public int f13956d;

    /* renamed from: e, reason: collision with root package name */
    public long f13957e;

    /* renamed from: f, reason: collision with root package name */
    public long f13958f;

    /* renamed from: g, reason: collision with root package name */
    public long f13959g;

    /* renamed from: h, reason: collision with root package name */
    public String f13960h;

    /* renamed from: i, reason: collision with root package name */
    public List f13961i;

    /* renamed from: j, reason: collision with root package name */
    public byte f13962j;

    public final D a() {
        String str;
        if (this.f13962j == 63 && (str = this.f13954b) != null) {
            return new D(this.f13953a, str, this.f13955c, this.f13956d, this.f13957e, this.f13958f, this.f13959g, this.f13960h, this.f13961i);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f13962j & 1) == 0) {
            sb2.append(" pid");
        }
        if (this.f13954b == null) {
            sb2.append(" processName");
        }
        if ((this.f13962j & 2) == 0) {
            sb2.append(" reasonCode");
        }
        if ((this.f13962j & 4) == 0) {
            sb2.append(" importance");
        }
        if ((this.f13962j & 8) == 0) {
            sb2.append(" pss");
        }
        if ((this.f13962j & 16) == 0) {
            sb2.append(" rss");
        }
        if ((this.f13962j & 32) == 0) {
            sb2.append(" timestamp");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public final void b(List list) {
        this.f13961i = list;
    }

    public final void c(int i10) {
        this.f13956d = i10;
        this.f13962j = (byte) (this.f13962j | 4);
    }

    public final void d(int i10) {
        this.f13953a = i10;
        this.f13962j = (byte) (this.f13962j | 1);
    }

    public final void e(String str) {
        if (str == null) {
            throw new NullPointerException("Null processName");
        }
        this.f13954b = str;
    }

    public final void f(long j10) {
        this.f13957e = j10;
        this.f13962j = (byte) (this.f13962j | 8);
    }

    public final void g(int i10) {
        this.f13955c = i10;
        this.f13962j = (byte) (this.f13962j | 2);
    }

    public final void h(long j10) {
        this.f13958f = j10;
        this.f13962j = (byte) (this.f13962j | 16);
    }

    public final void i(long j10) {
        this.f13959g = j10;
        this.f13962j = (byte) (this.f13962j | 32);
    }

    public final void j(String str) {
        this.f13960h = str;
    }
}
