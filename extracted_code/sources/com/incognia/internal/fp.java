package com.incognia.internal;

import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class fp implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public static final String f37231W = UUID.randomUUID().toString();

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f37232b = LazyKt.lazy(W1.f36611b);

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37232b.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(new P7R((String) this.f37232b.getValue(), f37231W, new Hnm(kgB.f37566b)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
