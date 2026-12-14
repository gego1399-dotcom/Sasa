package h0;

/* renamed from: h0.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3472a {

    /* renamed from: a, reason: collision with root package name */
    public int f45780a;

    public C3472a(int i10) {
        this.f45780a = i10;
    }

    public final boolean a() {
        return this.f45780a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{ location = ");
        return Rh.C.k(this.f45780a, " }", sb2);
    }
}
