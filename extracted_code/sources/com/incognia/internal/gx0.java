package com.incognia.internal;

import bg.a;
import dg.C2971b;
import dg.C2978i;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class gx0 implements Gg {

    /* renamed from: W, reason: collision with root package name */
    public final XuT f37300W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f37301b;

    /* renamed from: f9, reason: collision with root package name */
    public final dGS f37302f9;
    public D5f sVU = aNe.f36890b;
    public final YKm gmP = new dg.F(this, 2);

    public gx0(pl2 pl2Var, XuT xuT, dGS dgs) {
        this.f37301b = pl2Var;
        this.f37300W = xuT;
        this.f37302f9 = dgs;
    }

    public static final void W(gx0 gx0Var) {
        dGS dgs = gx0Var.f37302f9;
        dgs.f37098f9.add(gx0Var.gmP);
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.sVU = tOI.f38169b;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37301b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.sVU = b66.f36939b;
        njO.b(this, new a(18, this));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.sVU;
    }

    public static final void b(gx0 gx0Var, boolean z5) {
        gx0Var.W();
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(22, this, cj0));
    }

    public static final void b(gx0 gx0Var, Function0 function0) {
        dGS dgs = gx0Var.f37302f9;
        dgs.f37098f9.remove(gx0Var.gmP);
        gx0Var.sVU = L4.f35829b;
        function0.invoke();
    }

    public final void W() {
        njO.b(this, new C2978i(8, this));
    }

    public static final void b(gx0 gx0Var) {
        gx0Var.f37300W.b(new Nh(cq.f37057W));
    }
}
