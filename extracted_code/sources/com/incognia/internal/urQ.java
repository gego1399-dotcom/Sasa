package com.incognia.internal;

import android.os.SystemClock;
import bg.a;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public final class urQ implements Gg {

    /* renamed from: J, reason: collision with root package name */
    public D5f f38298J = aNe.f36890b;
    public final y6C PqK;

    /* renamed from: V, reason: collision with root package name */
    public boolean f38299V;

    /* renamed from: W, reason: collision with root package name */
    public final S0A f38300W;

    /* renamed from: b, reason: collision with root package name */
    public final ipc f38301b;

    /* renamed from: f9, reason: collision with root package name */
    public final pl2 f38302f9;
    public final List gmP;
    public final XuT sVU;
    public static final long olU = TimeUnit.DAYS.toMillis(1);

    /* renamed from: R, reason: collision with root package name */
    public static final String f38297R = (String) wGk.f38493a.getValue();
    public static final String DOu = (String) wGk.Bu.getValue();

    public urQ(xIA xia, ipc ipcVar, S0A s0a, pl2 pl2Var, W6 w6, XuT xuT, List list) {
        this.f38301b = ipcVar;
        this.f38300W = s0a;
        this.f38302f9 = pl2Var;
        this.sVU = xuT;
        this.gmP = list;
        this.PqK = new y6C(f38297R, pl2Var, new QZg(this));
    }

    @Override // com.incognia.internal.Gg
    public final void J() {
        this.f38298J = tOI.f38169b;
        this.sVU.b(xkS.class, this.PqK);
        pl2 pl2Var = BA2.f35187b;
        BA2.b(new sD(DOu, olU));
    }

    @Override // com.incognia.internal.Gg
    public final pl2 b() {
        return this.f38302f9;
    }

    @Override // com.incognia.internal.Gg
    public final void f9() {
        this.f38298J = b66.f36939b;
        njO.b(this, new a(24, this));
    }

    @Override // com.incognia.internal.Gg
    public final D5f sVU() {
        return this.f38298J;
    }

    @Override // com.incognia.internal.Gg
    public final void b(Cj0 cj0) {
        this.f38298J = L4.f35829b;
        cj0.invoke();
    }

    public static final void b(urQ urq) {
        urq.getClass();
        String str = xIA.f38610b;
        kT kTVar = QHn.f36285W;
        String str2 = xIA.f38610b;
        rtW rtw = rtW.f38037b;
        Am am2 = (Am) kTVar.b(rtw, str2);
        if (am2 != null) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            long j10 = am2.f35167W;
            if (elapsedRealtime - j10 < olU && elapsedRealtime >= j10) {
                return;
            }
        }
        if (urq.f38299V) {
            return;
        }
        urq.f38299V = true;
        urq.f38301b.b((Am) kTVar.b(rtw, str2), new br(urq, null), new J0(urq, null));
    }
}
