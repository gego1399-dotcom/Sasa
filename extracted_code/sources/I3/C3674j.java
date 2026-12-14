package i3;

import C2.P;
import I2.C0493k;
import K2.C0557w;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import z2.c0;

/* renamed from: i3.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3674j implements Handler.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final Handler f46723a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3675k f46724b;

    public C3674j(C3675k c3675k, T2.l lVar) {
        this.f46724b = c3675k;
        Handler q5 = P.q(this);
        this.f46723a = q5;
        lVar.l(this, q5);
    }

    public final void a(long j10) {
        Surface surface;
        C3675k c3675k = this.f46724b;
        C0557w c0557w = c3675k.f46762x1;
        if (this != c3675k.f46754h2 || c3675k.f15587N == null) {
            return;
        }
        if (j10 == Long.MAX_VALUE) {
            c3675k.f15618i1 = true;
            return;
        }
        try {
            c3675k.C0(j10);
            c0 c0Var = c3675k.c2;
            if (!c0Var.equals(c0.f58876d) && !c0Var.equals(c3675k.f46750d2)) {
                c3675k.f46750d2 = c0Var;
                c0557w.b(c0Var);
            }
            c3675k.f15620k1.f7177e++;
            u uVar = c3675k.f46728A1;
            boolean z5 = uVar.f46806e != 3;
            uVar.f46806e = 3;
            uVar.f46813l.getClass();
            uVar.f46808g = P.Q(SystemClock.elapsedRealtime());
            if (z5 && (surface = c3675k.M1) != null) {
                Handler handler = c0557w.f9055a;
                if (handler != null) {
                    handler.post(new Od.m(c0557w, surface, SystemClock.elapsedRealtime()));
                }
                c3675k.f46740P1 = true;
            }
            c3675k.h0(j10);
        } catch (C0493k e10) {
            c3675k.f15619j1 = e10;
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i10 = message.arg1;
        int i11 = message.arg2;
        String str = P.f2293a;
        a(((i10 & 4294967295L) << 32) | (4294967295L & i11));
        return true;
    }
}
