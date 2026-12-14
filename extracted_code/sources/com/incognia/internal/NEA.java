package com.incognia.internal;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class NEA extends Lambda implements Function2 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Czx f35980b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NEA(Czx czx) {
        super(2);
        this.f35980b = czx;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        List list = (List) obj2;
        Czx czx = this.f35980b;
        if (czx != null) {
            czx.b(booleanValue, list);
        }
        return Unit.INSTANCE;
    }
}
