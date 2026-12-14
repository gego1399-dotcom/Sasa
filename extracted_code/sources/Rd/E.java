package Rd;

/* loaded from: classes3.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public String f13972a;

    /* renamed from: b, reason: collision with root package name */
    public String f13973b;

    /* renamed from: c, reason: collision with root package name */
    public String f13974c;

    public E(String str, String str2, String str3) {
        this.f13972a = str;
        this.f13973b = str2;
        this.f13974c = str3;
    }

    public F a() {
        String str;
        String str2;
        String str3 = this.f13972a;
        if (str3 != null && (str = this.f13973b) != null && (str2 = this.f13974c) != null) {
            return new F(str3, str, str2);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f13972a == null) {
            sb2.append(" arch");
        }
        if (this.f13973b == null) {
            sb2.append(" libraryName");
        }
        if (this.f13974c == null) {
            sb2.append(" buildId");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public String b() {
        return this.f13974c;
    }

    public String c() {
        return this.f13973b;
    }

    public String d() {
        return this.f13972a;
    }

    public void e(String str) {
        if (str == null) {
            throw new NullPointerException("Null arch");
        }
        this.f13972a = str;
    }

    public void f(String str) {
        if (str == null) {
            throw new NullPointerException("Null buildId");
        }
        this.f13974c = str;
    }

    public void g(String str) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f13973b = str;
    }

    public E() {
    }
}
