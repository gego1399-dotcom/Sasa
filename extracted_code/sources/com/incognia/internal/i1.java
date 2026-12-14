package com.incognia.internal;

import dg.C2975f;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class i1 extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Function1 f37391W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ hm f37392b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(hm hmVar, Function1 function1) {
        super(1);
        this.f37392b = hmVar;
        this.f37391W = function1;
    }

    public final void b(Object obj) {
        hm hmVar = this.f37392b;
        hmVar.f37358W.b(new C2975f(obj, (P0) hmVar, this.f37391W, 3));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Result) obj).getValue());
        return Unit.INSTANCE;
    }

    public static final void b(Object obj, hm hmVar, Function1 function1) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl == null) {
            SO so = (SO) obj;
            ZJ zj2 = hmVar.gmP;
            if (zj2 == null || !zj2.f36831W.compareAndSet(0, 3)) {
                return;
            }
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new L((String) hmVar.sVU.getValue(), so))));
            return;
        }
        ZJ zj3 = hmVar.gmP;
        if (zj3 == null || !zj3.f36831W.compareAndSet(0, 3)) {
            return;
        }
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(m69exceptionOrNullimpl))));
    }
}
