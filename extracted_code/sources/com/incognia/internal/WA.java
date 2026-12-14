package com.incognia.internal;

import com.incognia.internal.WA;
import com.incognia.internal.xIr;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public final class WA extends Lambda implements Function1 {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.i f36628J;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ pl2 f36629W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.u f36630b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ xIr f36631f9;
    public final /* synthetic */ Ref.ObjectRef gmP;
    public final /* synthetic */ ArrayList sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WA(kotlin.jvm.internal.u uVar, pl2 pl2Var, xIr xir, ArrayList arrayList, Ref.ObjectRef objectRef, Function1 function1) {
        super(1);
        this.f36630b = uVar;
        this.f36629W = pl2Var;
        this.f36631f9 = xir;
        this.sVU = arrayList;
        this.gmP = objectRef;
        this.f36628J = (kotlin.jvm.internal.i) function1;
    }

    public static final void b(xIr xir, Object obj, List list, Ref.ObjectRef objectRef, Function1 function1) {
        Boolean bool;
        boolean z5 = false;
        xir.sVU = false;
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl != null) {
            Object obj2 = objectRef.f50892a;
            if (obj2 == null) {
                function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(m69exceptionOrNullimpl))));
                return;
            } else {
                function1.invoke(Result.m65boximpl(Result.m66constructorimpl(obj2)));
                return;
            }
        }
        G1 g12 = (G1) obj;
        if (!xir.f38614f9.b(list) && objectRef.f50892a == null) {
            function1.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(new TYz(xir.f38613b.W())))));
            return;
        }
        L7E l7e = xir.f38614f9;
        boolean b7 = l7e.b();
        AI b8 = l7e.f35830W.b(l7e.f35831b);
        if (b8 != null && (bool = b8.f35135W) != null) {
            z5 = bool.booleanValue();
        }
        AxM axM = new AxM(g12, new FYk(b7, z5, l7e.W(list)), new r4(l7e));
        objectRef.f50892a = axM;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(axM)));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b(((Result) obj).getValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.i] */
    public final void b(final Object obj) {
        pl2 pl2Var = mXi.f37696b;
        mXi.f9(this.f36630b.f50900a);
        pl2 pl2Var2 = this.f36629W;
        final xIr xir = this.f36631f9;
        final ArrayList arrayList = this.sVU;
        final Ref.ObjectRef objectRef = this.gmP;
        final ?? r6 = this.f36628J;
        pl2Var2.b(new d7p() { // from class: dg.A
            @Override // com.incognia.internal.d7p
            public final void run() {
                WA.b(xIr.this, obj, arrayList, objectRef, r6);
            }
        });
    }
}
