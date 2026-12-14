package com.incognia.internal;

import android.util.Log;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class zC {
    public final f4 DOu;

    /* renamed from: E, reason: collision with root package name */
    public final wEe f38717E;
    public final Yfc IB;

    /* renamed from: J, reason: collision with root package name */
    public final j8d f38718J;
    public final IW PqK;
    public final yW7 Qs;

    /* renamed from: R, reason: collision with root package name */
    public final l66 f38719R;

    /* renamed from: V, reason: collision with root package name */
    public final CN1 f38720V;

    /* renamed from: W, reason: collision with root package name */
    public final S f38721W;

    /* renamed from: b, reason: collision with root package name */
    public final XuT f38722b;

    /* renamed from: f9, reason: collision with root package name */
    public final fy f38723f9;
    public final f9I gmP;

    /* renamed from: n9, reason: collision with root package name */
    public final FWo f38724n9;
    public final Uu olU = new Uu();
    public final lr sVU;

    public zC(XuT xuT, S s6, fy fyVar, lr lrVar, f9I f9i, j8d j8dVar, IW iw, CN1 cn1) {
        this.f38722b = xuT;
        this.f38721W = s6;
        this.f38723f9 = fyVar;
        this.sVU = lrVar;
        this.gmP = f9i;
        this.f38718J = j8dVar;
        this.PqK = iw;
        this.f38720V = cn1;
        l66 l66Var = new l66();
        this.f38719R = l66Var;
        this.DOu = new f4();
        this.IB = new Yfc(l66Var);
        this.Qs = new yW7();
        this.f38717E = new wEe();
        this.f38724n9 = new FWo();
    }

    public final void b(U91 u91, Function0 function0) {
        if (this.f38720V.b()) {
            function0.invoke();
            this.f38722b.b(new Nh(u91));
        } else if (eSs.f37155b.get()) {
            Log.w("Incognia", (String) wGk.DP.getValue());
        }
    }
}
