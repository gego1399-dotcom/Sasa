package com.incognia.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Yz extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k8E f36811b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Yz(k8E k8e) {
        super(0);
        this.f36811b = k8e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(((Boolean) this.f36811b.gmP.getValue()).booleanValue() && k8E.b(this.f36811b, "com.google.android.gms.ads.identifier.AdvertisingIdClient"));
    }
}
