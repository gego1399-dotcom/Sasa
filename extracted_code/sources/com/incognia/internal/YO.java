package com.incognia.internal;

import android.os.SystemClock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class YO extends Lambda implements Function0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Me f36783b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public YO(Me me2) {
        super(0);
        this.f36783b = me2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TCP tcp = this.f36783b.DOu.sVU;
        if (tcp != null) {
            tcp.f36438J.compareAndSet(false, true);
        }
        this.f36783b.sVU.f36614b.clear();
        Me me2 = this.f36783b;
        me2.IB = false;
        me2.f35941Y = null;
        me2.f35933E = false;
        me2.f35944n9 = false;
        me2.ar = null;
        me2.f35934H.clear();
        Me me3 = this.f36783b;
        me3.f35934H.addAll(me3.a2F);
        this.f36783b.a2F.clear();
        this.f36783b.f35935J.getClass();
        QHn.f36287f9.b(Me.Gw, Long.valueOf(SystemClock.elapsedRealtime()));
        Me me4 = this.f36783b;
        if (me4.Qs) {
            me4.Qs = false;
            me4.b((U91) null);
        }
        return Unit.INSTANCE;
    }
}
