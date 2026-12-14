package com.braze.triggers.managers;

import Rh.C;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.w;

/* loaded from: classes3.dex */
public final class g implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public static final g f25451a = new g();

    public static String a() {
        return C.p("Unsupported type for map deserialization: ", w.f50902a.b(Long.class).v());
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Object invoke() {
        return a();
    }
}
