package Rd;

/* renamed from: Rd.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0818o0 {

    /* renamed from: a, reason: collision with root package name */
    public int f14242a;

    /* renamed from: b, reason: collision with root package name */
    public String f14243b;

    /* renamed from: c, reason: collision with root package name */
    public String f14244c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f14245d;

    /* renamed from: e, reason: collision with root package name */
    public byte f14246e;

    public final C0820p0 a() {
        String str;
        String str2;
        if (this.f14246e == 3 && (str = this.f14243b) != null && (str2 = this.f14244c) != null) {
            return new C0820p0(str, this.f14242a, str2, this.f14245d);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f14246e & 1) == 0) {
            sb2.append(" platform");
        }
        if (this.f14243b == null) {
            sb2.append(" version");
        }
        if (this.f14244c == null) {
            sb2.append(" buildVersion");
        }
        if ((this.f14246e & 2) == 0) {
            sb2.append(" jailbroken");
        }
        throw new IllegalStateException(A.B.p(sb2, "Missing required properties:"));
    }
}
