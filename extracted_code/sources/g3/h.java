package g3;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f45165a;

    /* renamed from: b, reason: collision with root package name */
    public final int f45166b;

    /* renamed from: c, reason: collision with root package name */
    public final int f45167c;

    /* renamed from: d, reason: collision with root package name */
    public final int f45168d;

    public h(int i10, int i11, int i12, int i13) {
        this.f45165a = i10;
        this.f45166b = i11;
        this.f45167c = i12;
        this.f45168d = i13;
    }

    public final boolean a(int i10) {
        if (i10 == 1) {
            if (this.f45165a - this.f45166b <= 1) {
                return false;
            }
        } else if (this.f45167c - this.f45168d <= 1) {
            return false;
        }
        return true;
    }
}
