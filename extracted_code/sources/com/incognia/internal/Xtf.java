package com.incognia.internal;

import kotlin.Lazy;
import kotlin.LazyKt;

/* loaded from: classes.dex */
public final class Xtf implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final fU f36755W;

    /* renamed from: b, reason: collision with root package name */
    public final pl2 f36756b;

    /* renamed from: f9, reason: collision with root package name */
    public final Lazy f36757f9 = LazyKt.lazy(PQ.f36213b);

    public Xtf(pl2 pl2Var, fU fUVar) {
        this.f36756b = pl2Var;
        this.f36755W = fUVar;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36757f9.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return false;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        this.f36755W.b(new FmN(this, wa2));
    }
}
