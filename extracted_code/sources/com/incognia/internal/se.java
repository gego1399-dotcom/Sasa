package com.incognia.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class se extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ k8E f38101b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se(k8E k8e) {
        super(0);
        this.f38101b = k8e;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(((Boolean) this.f38101b.gmP.getValue()).booleanValue() && k8E.b(this.f38101b, "com.google.android.gms.location.FusedLocationProviderClient"));
    }
}
