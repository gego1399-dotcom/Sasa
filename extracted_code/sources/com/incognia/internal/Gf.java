package com.incognia.internal;

import dg.C2972c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class Gf extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jp f35592b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gf(jp jpVar) {
        super(1);
        this.f35592b = jpVar;
    }

    public static final void b(Ri ri2, jp jpVar) {
        if (Intrinsics.areEqual(ri2.f36354b, Cc5.f35252f9)) {
            W6 w6 = jpVar.sVU;
            QHn.f36287f9.b(jp.f37505n9, Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Ri) obj);
        return Unit.INSTANCE;
    }

    public final void b(Ri ri2) {
        jp jpVar = this.f35592b;
        njO.b(jpVar, new C2972c(2, ri2, jpVar));
    }
}
