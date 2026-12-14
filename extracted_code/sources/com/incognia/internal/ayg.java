package com.incognia.internal;

import dg.C2979j;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class ayg extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Function1 f36923W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zZG f36924b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayg(zZG zzg, Function1 function1) {
        super(1);
        this.f36924b = zzg;
        this.f36923W = function1;
    }

    public final void b(Object obj) {
        zZG zzg = this.f36924b;
        zzg.f38752W.b(new C2979j(obj, zzg, this.f36923W, 5));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Result) obj).getValue());
        return Unit.INSTANCE;
    }

    public static final void b(Object obj, zZG zzg, Function1 function1) {
        WT wt;
        if (Result.m69exceptionOrNullimpl(obj) == null) {
            NnB nnB = (NnB) obj;
            ZJ zj2 = zzg.PqK;
            if (zj2 == null || !zj2.f36831W.compareAndSet(0, 3)) {
                return;
            }
            BGx bGx = zzg.f38750R;
            if (bGx != null) {
                wt = new WT(zZG.DOu, new jW(bGx, nnB));
            } else {
                wt = new WT(zZG.DOu, null);
            }
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(wt)));
            return;
        }
        ZJ zj3 = zzg.PqK;
        if (zj3 == null || !zj3.f36831W.compareAndSet(0, 3)) {
            return;
        }
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(zZG.b(zzg.f38750R, 2))));
    }
}
