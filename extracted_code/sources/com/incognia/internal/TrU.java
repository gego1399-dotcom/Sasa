package com.incognia.internal;

import android.util.Log;
import dg.C2972c;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class TrU extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ bs8 f36479b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrU(bs8 bs8Var) {
        super(1);
        this.f36479b = bs8Var;
    }

    public final void b(Ri ri2) {
        bs8 bs8Var = this.f36479b;
        njO.b(bs8Var, new C2972c(8, bs8Var, ri2));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Ri) obj);
        return Unit.INSTANCE;
    }

    public static final void b(bs8 bs8Var, Ri ri2) {
        int i10;
        bs8Var.getClass();
        kT kTVar = QHn.f36286b;
        String str = bs8.f36999R;
        Integer f92 = kTVar.f9(str);
        if (f92 != null) {
            i10 = f92.intValue();
        } else {
            IG ig2 = IG.f35680f9;
            i10 = 0;
        }
        Cc5 cc5 = Cc5.f35252f9;
        if (i10 != 1) {
            kTVar.b(str, Integer.valueOf(ri2.f36354b.f37724b));
        }
        if (Intrinsics.areEqual(ri2.f36354b, cc5)) {
            eSs.f37155b.get();
        } else if (eSs.f37155b.get()) {
            Log.w("Incognia", "Failed to send data.");
        }
    }
}
