package io.sentry;

/* loaded from: classes4.dex */
public final class TransactionOptions extends A6.c {

    /* renamed from: e, reason: collision with root package name */
    public boolean f48021e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f48022f;

    /* renamed from: g, reason: collision with root package name */
    public Long f48023g;

    /* renamed from: h, reason: collision with root package name */
    public Long f48024h;

    /* renamed from: i, reason: collision with root package name */
    public F1 f48025i;

    public TransactionOptions() {
        super(6);
        this.f48021e = false;
        this.f48022f = false;
        this.f48023g = null;
        this.f48024h = null;
        this.f48025i = null;
    }

    public final boolean X() {
        return this.f48021e;
    }

    public final boolean Y() {
        return B0.ON == ((B0) this.f656c);
    }

    public final void Z(boolean z5) {
        this.f48021e = z5;
    }

    public final void a0() {
        this.f656c = B0.OFF;
    }

    public final void b0(Long l10) {
        this.f48024h = l10;
    }

    public final void c0(Long l10) {
        this.f48023g = l10;
    }

    public final void d0(F1 f12) {
        this.f48025i = f12;
    }

    public final void e0() {
        this.f48022f = true;
    }
}
