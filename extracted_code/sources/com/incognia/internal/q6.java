package com.incognia.internal;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q6 extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V2 f37915b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(V2 v22) {
        super(0);
        this.f37915b = v22;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(((Boolean) this.f37915b.gmP.f37531V.getValue()).booleanValue() && ((JSONObject) this.f37915b.f36547W.f36368b.get()).optBoolean(V2.f36543E, true));
    }
}
