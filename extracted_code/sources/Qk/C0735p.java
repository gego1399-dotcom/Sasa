package Qk;

import ak.InterfaceC1173Q;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Qk.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0735p extends AbstractC0736q implements InterfaceC0733n, Tk.d {

    /* renamed from: b, reason: collision with root package name */
    public final F f13049b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f13050c;

    public C0735p(F f6, boolean z5) {
        this.f13049b = f6;
        this.f13050c = z5;
    }

    @Override // Qk.F
    /* renamed from: F */
    public final F B(boolean z5) {
        return z5 ? this.f13049b.B(z5) : this;
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return new C0735p(this.f13049b.E(newAttributes), this.f13050c);
    }

    @Override // Qk.AbstractC0736q
    public final F H() {
        return this.f13049b;
    }

    @Override // Qk.AbstractC0736q
    public final AbstractC0736q J(F f6) {
        return new C0735p(f6, this.f13050c);
    }

    @Override // Qk.InterfaceC0733n
    public final e0 n(AbstractC0744z replacement) {
        Intrinsics.d(replacement, "replacement");
        return AbstractC0722c.m(replacement.A(), this.f13050c);
    }

    @Override // Qk.InterfaceC0733n
    public final boolean r() {
        F f6 = this.f13049b;
        f6.x();
        return f6.x().j() instanceof InterfaceC1173Q;
    }

    @Override // Qk.F
    public final String toString() {
        return this.f13049b + " & Any";
    }

    @Override // Qk.AbstractC0736q, Qk.AbstractC0744z
    public final boolean y() {
        return false;
    }
}
