package com.incognia.internal;

import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class ipc {

    /* renamed from: f9, reason: collision with root package name */
    public static final String f37431f9 = (String) wGk.NK.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final b8P f37432W;

    /* renamed from: b, reason: collision with root package name */
    public final wyZ f37433b;

    public ipc(U8s u8s, AWI awi, fP1 fp1, W6 w6, wyZ wyz) {
        this.f37433b = wyz;
        this.f37432W = new b8P(f37431f9, Vy1.f36607b, lFn.f37605b, fp1, w6, awi, u8s, 72);
    }

    public final void b(Am am2, br brVar, J0 j02) {
        P3H b7 = this.f37433b.b();
        this.f37432W.b(new j1D(am2 != null ? am2.f35169f9 : 0L, b7.f36175b, b7.f36176f9, b7.sVU, b7.gmP, b7.f36171J, b7.PqK, String.valueOf(b7.f36173V), b7.olU, b7.f36172R, b7.DOu), false, null, new dg.O(brVar), new dg.O(j02));
    }

    public static final void b(Function1 function1, JMS jms) {
        function1.invoke(jms);
    }

    public static final void b(Function1 function1, cQM cqm) {
        function1.invoke(cqm);
    }
}
