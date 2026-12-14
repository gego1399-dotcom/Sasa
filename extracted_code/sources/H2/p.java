package h2;

/* loaded from: classes3.dex */
public final class p implements o {

    /* renamed from: a, reason: collision with root package name */
    public final int f46099a;

    /* renamed from: b, reason: collision with root package name */
    public int f46100b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f46101c = -1;

    public p(int i10) {
        this.f46099a = i10;
    }

    @Override // h2.o
    public final boolean g(CharSequence charSequence, int i10, int i11, v vVar) {
        int i12 = this.f46099a;
        if (i10 > i12 || i12 >= i11) {
            return i11 <= i12;
        }
        this.f46100b = i10;
        this.f46101c = i11;
        return false;
    }

    @Override // h2.o
    public final Object i() {
        return this;
    }
}
