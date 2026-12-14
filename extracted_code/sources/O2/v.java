package o2;

/* loaded from: classes3.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    public final int f53390a;

    /* renamed from: b, reason: collision with root package name */
    public final String f53391b;

    public v(int i10, String str) {
        this.f53390a = i10;
        this.f53391b = str;
    }

    public final C4483h a() {
        int i10 = this.f53390a;
        return i10 != 2 ? i10 != 3 ? new C4483h(toString()) : new s(toString()) : new t(toString());
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        int i10 = this.f53390a;
        sb2.append(i10 != 1 ? i10 != 2 ? i10 != 3 ? j0.f.f(i10, "unknown error code ") : "memory limit exceeded" : "sandbox dead" : "unknown error");
        sb2.append(": ");
        sb2.append(this.f53391b);
        return sb2.toString();
    }
}
