package Na;

/* renamed from: Na.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0625v {

    /* renamed from: a, reason: collision with root package name */
    public String f10718a;

    /* renamed from: b, reason: collision with root package name */
    public String f10719b;

    public /* synthetic */ C0625v(String str, String str2) {
        this.f10718a = str;
        this.f10719b = str2;
    }

    public Rd.G a() {
        String str;
        String str2 = this.f10718a;
        if (str2 != null && (str = this.f10719b) != null) {
            return new Rd.G(str2, str);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f10718a == null) {
            sb2.append(" key");
        }
        if (this.f10719b == null) {
            sb2.append(" value");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }

    public String b() {
        return this.f10719b;
    }

    public String c() {
        return this.f10718a;
    }

    public String d() {
        return this.f10719b;
    }

    public String e() {
        return this.f10718a;
    }

    public void f(String str) {
        if (str == null) {
            throw new NullPointerException("Null key");
        }
        this.f10718a = str;
    }

    public void g(String str) {
        if (str == null) {
            throw new NullPointerException("Null value");
        }
        this.f10719b = str;
    }

    public C0625v() {
    }
}
