package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;

/* loaded from: classes.dex */
public final class FnB implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final fU f35522W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f35523b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f35524f9 = LazyKt.lazy(q0Q.f37906b);

    public FnB(pl2 pl2Var, fU fUVar) {
        this.f35523b = pl2Var;
        this.f35522W = fUVar;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f35524f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f35522W.b(new yi(this, wa2));
    }
}
