package com.incognia.internal;

import android.os.SystemClock;
import dg.C2984o;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class br extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ urQ f36997W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ oBS f36998b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(urQ urq, oBS obs) {
        super(1);
        this.f36998b = obs;
        this.f36997W = urq;
    }

    public final void b(JMS jms) {
        JSONObject jSONObject;
        if (jms != null && (jSONObject = jms.f35735b) != null) {
            urQ urq = this.f36997W;
            njO.b(urq, new C2984o(urq, jSONObject, jms, this.f36998b, 3));
        } else if (this.f36998b != null) {
            oBS.b(urQ.DOu);
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((JMS) obj);
        return Unit.INSTANCE;
    }

    public static final void b(urQ urq, JSONObject jSONObject, JMS jms, Function1 function1) {
        urq.f38299V = false;
        urq.f38300W.f36368b.set(jSONObject);
        Iterator it = urq.gmP.iterator();
        while (it.hasNext()) {
            ((sX) it.next()).b(urq.f38300W);
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        Long l10 = jms.f35734W;
        QHn.f36285W.b(xIA.f38610b, new Am(jSONObject, elapsedRealtime, l10 != null ? l10.longValue() : 0L), jSM.f37478b);
        if (function1 != null) {
            function1.invoke(urQ.DOu);
        }
    }
}
