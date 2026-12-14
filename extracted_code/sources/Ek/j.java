package Ek;

import Qk.AbstractC0744z;
import ak.InterfaceC1206y;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class j extends g {

    /* renamed from: b, reason: collision with root package name */
    public final String f4301b;

    public j(String str) {
        super(Unit.INSTANCE);
        this.f4301b = str;
    }

    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        Intrinsics.d(module, "module");
        return Sk.i.c(Sk.h.ERROR_CONSTANT_VALUE, this.f4301b);
    }

    @Override // Ek.g
    public final Object b() {
        throw new UnsupportedOperationException();
    }

    @Override // Ek.g
    public final String toString() {
        return this.f4301b;
    }
}
