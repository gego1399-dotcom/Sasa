package com.incognia.internal;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class mf2 extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f37703b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf2(ArrayList arrayList) {
        super(1);
        this.f37703b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).pTL = this.f37703b;
        return Unit.INSTANCE;
    }
}
