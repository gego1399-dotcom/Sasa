package com.incognia.internal;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class RZF extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final RZF f36346b = new RZF();

    public RZF() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return Boolean.valueOf(((WDG) ((Map.Entry) obj).getValue()).f36635f9 != null);
    }
}
