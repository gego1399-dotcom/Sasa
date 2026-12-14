package com.incognia.internal;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Ryv extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f36362b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ryv(ArrayList arrayList) {
        super(1);
        this.f36362b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((FM4) obj).f35488y = this.f36362b;
        return Unit.INSTANCE;
    }
}
