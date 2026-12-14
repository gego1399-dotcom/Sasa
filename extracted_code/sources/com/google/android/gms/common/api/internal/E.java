package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.internal.ListenerHolder;
import tc.C4874j;

/* loaded from: classes3.dex */
public final class E extends C {

    /* renamed from: c, reason: collision with root package name */
    public final x f28786c;

    public E(x xVar, C4874j c4874j) {
        super(3, c4874j);
        this.f28786c = xVar;
    }

    @Override // com.google.android.gms.common.api.internal.H
    public final /* bridge */ /* synthetic */ void c(C2032d c2032d, boolean z5) {
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final Feature[] f(C2040l c2040l) {
        return this.f28786c.f28926a.getRequiredFeatures();
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final boolean g(C2040l c2040l) {
        return this.f28786c.f28926a.f28857c;
    }

    @Override // com.google.android.gms.common.api.internal.v
    public final int h(C2040l c2040l) {
        return this.f28786c.f28926a.f28858d;
    }

    @Override // com.google.android.gms.common.api.internal.C
    public final void i(C2040l c2040l) {
        x xVar = this.f28786c;
        RegisterListenerMethod registerListenerMethod = xVar.f28926a;
        registerListenerMethod.registerListener(c2040l.f28890b, this.f28783b);
        ListenerHolder.ListenerKey listenerKey = registerListenerMethod.getListenerKey();
        if (listenerKey != null) {
            c2040l.f28894t.put(listenerKey, xVar);
        }
    }
}
