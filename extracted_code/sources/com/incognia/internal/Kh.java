package com.incognia.internal;

import dg.C2971b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Kh extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Me f35806b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Kh(Me me2) {
        super(1);
        this.f35806b = me2;
    }

    public static final void b(Me me2, Nh nh2) {
        U91 u91 = nh2.f36033b;
        String str = Me.f35928K;
        me2.b(u91);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Nh) obj);
        return Unit.INSTANCE;
    }

    public final void b(Nh nh2) {
        Me me2 = this.f35806b;
        njO.b(me2, new C2971b(4, me2, nh2));
    }
}
