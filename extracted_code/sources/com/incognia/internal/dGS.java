package com.incognia.internal;

import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public final class dGS {
    public static final String sVU = (String) wGk.TC.getValue();

    /* renamed from: W, reason: collision with root package name */
    public final boolean f37096W;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicReference f37097b = new AtomicReference(QHn.f36286b.W(sVU));

    /* renamed from: f9, reason: collision with root package name */
    public final CopyOnWriteArraySet f37098f9 = new CopyOnWriteArraySet();

    public dGS(vY vYVar) {
        this.f37096W = vYVar.f38349f9;
    }

    public final boolean b() {
        Boolean bool = (Boolean) this.f37097b.get();
        return bool != null ? bool.booleanValue() : this.f37096W;
    }
}
