package com.incognia.internal;

import dg.C2972c;
import java.net.BindException;
import java.net.ServerSocket;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class sZ implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final frU f38092W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f38093b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f38094f9 = LazyKt.lazy(M6h.f35888b);

    public sZ(pl2 pl2Var, frU fru) {
        this.f38093b = pl2Var;
        this.f38092W = fru;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f38094f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f38093b.b(new C2972c(wa2, this, 18));
    }

    public static final void b(Function1 function1, sZ sZVar) {
        Object m66constructorimpl;
        boolean z5;
        try {
            Result.Companion companion = Result.INSTANCE;
            synchronized (sZVar.f38092W) {
                try {
                    new ServerSocket(27042).close();
                } catch (BindException unused) {
                    z5 = false;
                }
            }
            z5 = true;
            boolean z6 = !z5;
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) sZVar.f38094f9.getValue(), Boolean.valueOf(z6), new pFh(new Q7(z6))));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        function1.invoke(Result.m65boximpl(m66constructorimpl));
    }
}
