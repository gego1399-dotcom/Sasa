package com.incognia.internal;

import com.incognia.internal.xIr;
import com.incognia.internal.yE;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class yE extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ xIr f38674W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pl2 f38675b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ ArrayList f38676f9;
    public final /* synthetic */ kotlin.jvm.internal.i gmP;
    public final /* synthetic */ Ref.ObjectRef sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public yE(pl2 pl2Var, xIr xir, ArrayList arrayList, Ref.ObjectRef objectRef, Function1 function1) {
        super(1);
        this.f38675b = pl2Var;
        this.f38674W = xir;
        this.f38676f9 = arrayList;
        this.sVU = objectRef;
        this.gmP = (kotlin.jvm.internal.i) function1;
    }

    public static final void b(xIr xir, List list, Ref.ObjectRef objectRef, G1 g12, Function1 function1) {
        Boolean bool;
        if (xir.f38614f9.b(list)) {
            L7E l7e = xir.f38614f9;
            boolean b7 = l7e.b();
            AI b8 = l7e.f35830W.b(l7e.f35831b);
            AxM axM = new AxM(g12, new FYk(b7, (b8 == null || (bool = b8.f35135W) == null) ? false : bool.booleanValue(), l7e.W(list)), new r4(l7e));
            objectRef.f50892a = axM;
            function1.invoke(axM);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((G1) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.i] */
    public final void b(final G1 g12) {
        pl2 pl2Var = this.f38675b;
        final xIr xir = this.f38674W;
        final ArrayList arrayList = this.f38676f9;
        final Ref.ObjectRef objectRef = this.sVU;
        final ?? r6 = this.gmP;
        pl2Var.b(new d7p() { // from class: dg.Z
            @Override // com.incognia.internal.d7p
            public final void run() {
                yE.b(xIr.this, arrayList, objectRef, g12, r6);
            }
        });
    }
}
