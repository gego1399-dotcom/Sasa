package com.incognia.internal;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class pXB extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ cFV f37867W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f37868b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pXB(cFV cfv, boolean z5) {
        super(1);
        this.f37868b = z5;
        this.f37867W = cfv;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z5;
        BGx bGx = (BGx) obj;
        if (this.f37868b) {
            jk jkVar = this.f37867W.f37027J;
            BGx R5 = cFV.R();
            if (R5 != null && bGx != null && R5.gmP == bGx.gmP && R5.f35197b == bGx.f35197b && R5.f35196W == bGx.f35196W && R5.f35198f9 == bGx.f35198f9 && R5.sVU == bGx.sVU && Intrinsics.areEqual(R5.IB, bGx.IB)) {
                z5 = false;
                return Boolean.valueOf(z5);
            }
        }
        z5 = true;
        return Boolean.valueOf(z5);
    }
}
