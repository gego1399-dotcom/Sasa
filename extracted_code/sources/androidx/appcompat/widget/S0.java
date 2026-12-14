package androidx.appcompat.widget;

/* loaded from: classes3.dex */
public final class S0 {

    /* renamed from: a, reason: collision with root package name */
    public int f20439a;

    /* renamed from: b, reason: collision with root package name */
    public int f20440b;

    /* renamed from: c, reason: collision with root package name */
    public int f20441c;

    /* renamed from: d, reason: collision with root package name */
    public int f20442d;

    /* renamed from: e, reason: collision with root package name */
    public int f20443e;

    /* renamed from: f, reason: collision with root package name */
    public int f20444f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f20445g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f20446h;

    public final void a(int i10, int i11) {
        this.f20441c = i10;
        this.f20442d = i11;
        this.f20446h = true;
        if (this.f20445g) {
            if (i11 != Integer.MIN_VALUE) {
                this.f20439a = i11;
            }
            if (i10 != Integer.MIN_VALUE) {
                this.f20440b = i10;
                return;
            }
            return;
        }
        if (i10 != Integer.MIN_VALUE) {
            this.f20439a = i10;
        }
        if (i11 != Integer.MIN_VALUE) {
            this.f20440b = i11;
        }
    }
}
