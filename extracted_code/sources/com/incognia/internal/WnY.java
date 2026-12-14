package com.incognia.internal;

import bg.a;
import dg.C2971b;
import dg.C2978i;
import dg.C2987s;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class WnY implements Gg {

    /* renamed from: J, reason: collision with root package name */
    public static final String f36666J = (String) wGk.yv.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final XuT f36667W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f36668b;

    /* renamed from: f9, reason: collision with root package name */
    public final Oqz f36669f9;
    public D5f sVU = aNe.f36890b;
    public final a11 gmP = new C2987s(this, 1);

    public WnY(pl2 pl2Var, XuT xuT, Oqz oqz) {
        this.f36668b = pl2Var;
        this.f36667W = xuT;
        this.f36669f9 = oqz;
    }

    public static final void W(WnY wnY) {
        wnY.W();
    }

    public static final void f9(WnY wnY) {
        AtomicReference atomicReference = IZZ.f35697W;
        IZZ.b(wnY.gmP);
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.sVU = tOI.f38169b;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f36668b;
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.sVU;
    }

    public final void W() {
        njO.W(this, new C2978i(7, this));
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(13, this, cj0));
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.sVU = b66.f36939b;
        njO.b(this, new a(12, this));
    }

    public static final void b(WnY wnY, Function0 function0) {
        AtomicReference atomicReference = IZZ.f35697W;
        IZZ.f9(wnY.gmP);
        wnY.sVU = L4.f35829b;
        function0.invoke();
    }

    public static final void b(WnY wnY) {
        boolean b7 = wnY.f36669f9.b();
        kT kTVar = QHn.f36286b;
        String str = f36666J;
        if (Intrinsics.areEqual(kTVar.W(str), Boolean.valueOf(b7))) {
            return;
        }
        kTVar.b(str, Boolean.valueOf(b7));
        wnY.f36667W.b(new Nh(oeI.f37818W));
    }
}
