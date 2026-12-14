package com.braze;

import B5.Z;
import Rh.C;
import com.braze.managers.j1;
import com.braze.support.BrazeLogger;
import dl.G;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class h extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f24550a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Braze f24551b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f24552c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Braze braze, String str, Continuation continuation) {
        super(2, continuation);
        this.f24551b = braze;
        this.f24552c = str;
    }

    public static final String a(String str) {
        return C.p("Getting Banner for ", str);
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        h hVar = new h(this.f24551b, this.f24552c, continuation);
        hVar.f24550a = obj;
        return hVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((h) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bj.h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, this.f24550a, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Z(this.f24552c, 6), 7, (Object) null);
        return ((j1) this.f24551b.getUdm$android_sdk_base_release()).f24692C.a(this.f24552c);
    }
}
