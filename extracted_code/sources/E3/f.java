package E3;

import K2.C0541f;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public boolean f3796a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f3797b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f3798c;

    public f() {
    }

    public C0541f b() {
        if (this.f3796a || !(this.f3797b || this.f3798c)) {
            return new C0541f(this);
        }
        throw new IllegalStateException("Secondary offload attribute fields are true but primary isFormatSupported is false");
    }

    public boolean c() {
        return (this.f3798c || this.f3797b) && this.f3796a;
    }

    public void d(boolean z5) {
        this.f3796a = z5;
    }

    public void e(boolean z5) {
        this.f3797b = z5;
    }

    public void f(boolean z5) {
        this.f3798c = z5;
    }

    public f(boolean z5, boolean z6, boolean z10) {
        this.f3796a = z5;
        this.f3797b = z6;
        this.f3798c = z10;
    }
}
