package com.incognia.internal;

import dg.C2984o;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class UZb extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Function1 f36508W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zZG f36509b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ Function1 f36510f9;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UZb(zZG zzg, Function1 function1, Function1 function12) {
        super(1);
        this.f36509b = zzg;
        this.f36508W = function1;
        this.f36510f9 = function12;
    }

    public final void b(Object obj) {
        zZG zzg = this.f36509b;
        zzg.f38752W.b(new C2984o(obj, zzg, this.f36508W, this.f36510f9, 2));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Result) obj).getValue());
        return Unit.INSTANCE;
    }

    public static final void b(Object obj, zZG zzg, Function1 function1, Function1 function12) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl == null) {
            BGx bGx = (BGx) obj;
            ZJ zj2 = zzg.PqK;
            if (zj2 == null || zj2.f36831W.get() == 2) {
                return;
            }
            ZJ zj3 = zzg.f38751V;
            if (zj3 != null) {
                zj3.f36831W.compareAndSet(0, 3);
            }
            if (bGx == null) {
                ZJ zj4 = zzg.PqK;
                if (zj4 != null) {
                    zj4.f36831W.compareAndSet(0, 3);
                }
                function12.invoke(Result.m65boximpl(Result.m66constructorimpl(zZG.b((BGx) null, 3))));
                return;
            }
            if (bGx.gmP) {
                ZJ zj5 = zzg.PqK;
                if (zj5 != null) {
                    zj5.f36831W.compareAndSet(0, 3);
                }
                function12.invoke(Result.m65boximpl(Result.m66constructorimpl(zZG.b(bGx, 2))));
                return;
            }
            if (!zzg.olU) {
                ZJ zj6 = zzg.PqK;
                if (zj6 != null) {
                    zj6.f36831W.compareAndSet(0, 3);
                }
                function12.invoke(Result.m65boximpl(Result.m66constructorimpl(zZG.b(bGx, 2))));
                return;
            }
            zzg.f38750R = bGx;
            function1.invoke(zZG.b(bGx, 2));
            zzg.f38754f9.b(bGx, new ayg(zzg, function12));
            return;
        }
        ZJ zj7 = zzg.PqK;
        if (zj7 == null || !zj7.f36831W.compareAndSet(0, 3)) {
            return;
        }
        ZJ zj8 = zzg.f38751V;
        if (zj8 != null) {
            zj8.f36831W.compareAndSet(0, 3);
        }
        function12.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(m69exceptionOrNullimpl))));
    }
}
