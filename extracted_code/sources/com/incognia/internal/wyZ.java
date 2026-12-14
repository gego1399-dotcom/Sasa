package com.incognia.internal;

import java.util.TimeZone;

/* loaded from: classes.dex */
public final class wyZ {

    /* renamed from: W, reason: collision with root package name */
    public final vY f38595W;

    /* renamed from: b, reason: collision with root package name */
    public final k8E f38596b;

    /* renamed from: f9, reason: collision with root package name */
    public final Ssq f38597f9;

    public wyZ(k8E k8e, vY vYVar, Ssq ssq, W6 w6) {
        this.f38596b = k8e;
        this.f38595W = vYVar;
        this.f38597f9 = ssq;
    }

    public final P3H b() {
        return new P3H(this.f38596b.W(), this.f38596b.b(), this.f38595W.f38348b, cxz.b(), CnH.f35267R, CnH.DOu, CnH.f35263E, CnH.IB, this.f38597f9.olU, System.currentTimeMillis(), TimeZone.getDefault().getID());
    }
}
