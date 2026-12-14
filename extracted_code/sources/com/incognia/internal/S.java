package com.incognia.internal;

import dg.C2971b;
import dg.C2972c;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final class S implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f36365W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f36366b;

    /* renamed from: f9, reason: collision with root package name */
    public final AtomicReference f36367f9;

    public S(pl2 pl2Var) {
        this.f36366b = pl2Var;
        Lazy lazy = LazyKt.lazy(gP.f37269b);
        this.f36365W = lazy;
        this.f36367f9 = new AtomicReference(QHn.sVU.W((String) lazy.getValue()));
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36365W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f36366b.b(new C2972c(7, this, wa2));
    }

    public static final void b(S s6, Function1 function1) {
        String str = (String) s6.f36367f9.get();
        Result.Companion companion = Result.INSTANCE;
        function1.invoke(Result.m65boximpl(Result.m66constructorimpl(new P7R((String) s6.f36365W.getValue(), (String) s6.f36367f9.get(), new Hnm(new IOg(str))))));
    }

    public final void b(String str) {
        this.f36366b.b(new C2971b(10, this, str));
    }

    public static final void b(S s6, String str) {
        s6.f36367f9.set(str);
        QHn.sVU.b((String) s6.f36365W.getValue(), str);
    }
}
