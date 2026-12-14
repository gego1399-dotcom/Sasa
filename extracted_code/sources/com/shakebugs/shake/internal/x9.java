package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class x9 implements Gl.v {
    private final Gl.D a(Gl.u uVar) {
        Gl.C b7 = ((Ll.f) uVar).f9903e.b();
        String a2 = AbstractC2792t0.a();
        Intrinsics.c(a2, "getApiKey()");
        b7.a("X-API-KEY", a2);
        return b7.b();
    }

    @Override // Gl.v
    public Gl.I intercept(Gl.u chain) {
        Intrinsics.d(chain, "chain");
        return ((Ll.f) chain).b(a(chain));
    }
}
