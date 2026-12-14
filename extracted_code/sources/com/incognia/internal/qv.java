package com.incognia.internal;

import bg.a;
import dg.C2971b;
import dg.C2981l;
import dg.C2993y;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* loaded from: classes.dex */
public final class qv implements Gg {

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f37970b;

    /* renamed from: W, reason: collision with root package name */
    public D5f f37969W = aNe.f36890b;

    /* renamed from: f9, reason: collision with root package name */
    public final XO f37971f9 = new C2993y(this, 1);

    public qv(pl2 pl2Var) {
        this.f37970b = pl2Var;
    }

    public static final void W(qv qvVar) {
        AtomicReference atomicReference = IZZ.f35697W;
        IZZ.b(qvVar.f37971f9);
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.f37969W = tOI.f38169b;
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f37970b;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.f37969W = b66.f36939b;
        njO.b(this, new a(22, this));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.f37969W;
    }

    public static final void W() {
        BA2.b();
    }

    public static final void b(qv qvVar) {
        njO.b(qvVar, new C2981l(1));
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        njO.b(this, new C2971b(28, this, cj0));
    }

    public static final void b(qv qvVar, Function0 function0) {
        AtomicReference atomicReference = IZZ.f35697W;
        IZZ.f9(qvVar.f37971f9);
        qvVar.f37969W = L4.f35829b;
        function0.invoke();
    }
}
