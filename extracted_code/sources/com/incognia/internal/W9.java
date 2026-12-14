package com.incognia.internal;

import G0.H;
import java.net.NetworkInterface;
import java.util.Enumeration;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes.dex */
public final class W9 implements P0 {

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f36627b = LazyKt.lazy(JMg.f35737b);

    public W9(WbQ wbQ) {
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.f36627b.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    @Override // com.incognia.internal.P0
    public final void b(yE yEVar, WA wa2) {
        Object m66constructorimpl;
        String str;
        List list;
        Enumeration<NetworkInterface> networkInterfaces;
        try {
            Result.Companion companion = Result.INSTANCE;
            str = (String) this.f36627b.getValue();
            try {
                networkInterfaces = NetworkInterface.getNetworkInterfaces();
            } catch (Throwable unused) {
            }
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (networkInterfaces != null) {
            list = al.m.p2(al.m.n2(al.m.a2(new H(networkInterfaces)), wYG.f38577b));
            m66constructorimpl = Result.m66constructorimpl(new rJ(str, list));
            Bo7.b(m66constructorimpl, wa2);
            Unit unit = Unit.INSTANCE;
        }
        list = null;
        m66constructorimpl = Result.m66constructorimpl(new rJ(str, list));
        Bo7.b(m66constructorimpl, wa2);
        Unit unit2 = Unit.INSTANCE;
    }
}
