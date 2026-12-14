package rk;

import Qk.AbstractC0722c;
import Qk.AbstractC0736q;
import Qk.AbstractC0738t;
import Qk.AbstractC0744z;
import Qk.C;
import Qk.F;
import Qk.InterfaceC0733n;
import Qk.M;
import Qk.c0;
import Qk.e0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rk.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4734f extends AbstractC0736q implements InterfaceC0733n {

    /* renamed from: b, reason: collision with root package name */
    public final F f54653b;

    public C4734f(F delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f54653b = delegate;
    }

    @Override // Qk.F, Qk.e0
    public final e0 E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return new C4734f(this.f54653b.E(newAttributes));
    }

    @Override // Qk.F
    /* renamed from: F */
    public final F B(boolean z5) {
        return z5 ? this.f54653b.B(true) : this;
    }

    @Override // Qk.F
    /* renamed from: G */
    public final F E(M newAttributes) {
        Intrinsics.d(newAttributes, "newAttributes");
        return new C4734f(this.f54653b.E(newAttributes));
    }

    @Override // Qk.AbstractC0736q
    public final F H() {
        return this.f54653b;
    }

    @Override // Qk.AbstractC0736q
    public final AbstractC0736q J(F f6) {
        return new C4734f(f6);
    }

    @Override // Qk.InterfaceC0733n
    public final e0 n(AbstractC0744z replacement) {
        Intrinsics.d(replacement, "replacement");
        e0 A9 = replacement.A();
        if (!c0.g(A9) && !c0.f(A9)) {
            return A9;
        }
        if (A9 instanceof F) {
            F f6 = (F) A9;
            F B10 = f6.B(false);
            return !c0.g(f6) ? B10 : new C4734f(B10);
        }
        if (!(A9 instanceof AbstractC0738t)) {
            throw new IllegalStateException(("Incorrect type: " + A9).toString());
        }
        AbstractC0738t abstractC0738t = (AbstractC0738t) A9;
        F f10 = abstractC0738t.f13054b;
        F B11 = f10.B(false);
        if (c0.g(f10)) {
            B11 = new C4734f(B11);
        }
        F f11 = abstractC0738t.f13055c;
        F B12 = f11.B(false);
        if (c0.g(f11)) {
            B12 = new C4734f(B12);
        }
        return AbstractC0722c.B(C.a(B11, B12), AbstractC0722c.f(A9));
    }

    @Override // Qk.InterfaceC0733n
    public final boolean r() {
        return true;
    }

    @Override // Qk.AbstractC0736q, Qk.AbstractC0744z
    public final boolean y() {
        return false;
    }
}
