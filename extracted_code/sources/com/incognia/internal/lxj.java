package com.incognia.internal;

import android.app.ActivityManager;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class lxj implements P0 {

    /* renamed from: W, reason: collision with root package name */
    public final Lazy f37655W = LazyKt.lazy(EVy.f35406b);

    /* renamed from: b, reason: collision with root package name */
    public final g f37656b;

    public lxj(g gVar) {
        this.f37656b = gVar;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f37655W.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        hCR hcr;
        try {
            Result.Companion companion = Result.INSTANCE;
            String str = (String) this.f37655W.getValue();
            g gVar = this.f37656b;
            gVar.getClass();
            try {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                gVar.f37246f9.getMemoryInfo(memoryInfo);
                gVar.sVU.getClass();
                hcr = Kn5.b(memoryInfo);
            } catch (Throwable unused) {
                hcr = null;
            }
            m66constructorimpl = Result.m66constructorimpl(new h7(str, hcr));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Bo7.b(m66constructorimpl, wa2);
        Unit unit = Unit.INSTANCE;
    }
}
