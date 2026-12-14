package com.incognia.internal;

import android.location.Location;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class fmh extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ tNn f37228W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kVL f37229b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmh(kVL kvl, tNn tnn) {
        super(1);
        this.f37229b = kvl;
        this.f37228W = tnn;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Location location = (Location) obj;
        if (location == null) {
            this.f37229b.b(null);
        } else {
            this.f37229b.b(this.f37228W.olU.b(new Pair(location, this.f37228W.gmP.b(location))));
        }
        return Unit.INSTANCE;
    }
}
