package dc;

import android.content.BroadcastReceiver;
import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import nc.E1;

/* renamed from: dc.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2946z extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42311a = 0;

    /* renamed from: b, reason: collision with root package name */
    public boolean f42312b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f42313c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f42314d;

    public C2946z(C2907f c2907f) {
        Preconditions.checkNotNull(c2907f);
        this.f42314d = c2907f;
    }

    public void a() {
        C2907f c2907f = (C2907f) this.f42314d;
        if (this.f42312b) {
            C2944y c2944y = (C2944y) c2907f.f42080e;
            C2907f.a(c2944y);
            c2944y.Y2("Unregistering connectivity change receiver");
            this.f42312b = false;
            this.f42313c = false;
            try {
                ((Context) c2907f.f42076a).unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                C2944y c2944y2 = (C2944y) c2907f.f42080e;
                C2907f.a(c2944y2);
                c2944y2.X2(e10, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    public void b() {
        E1 e12 = (E1) this.f42314d;
        e12.m0();
        e12.c().B();
        e12.c().B();
        if (this.f42312b) {
            e12.b().f52434o.b("Unregistering connectivity change receiver");
            this.f42312b = false;
            this.f42313c = false;
            try {
                e12.m.f52668b.unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                e12.b().f52428g.c(e10, "Failed to unregister the network broadcast receiver");
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008b, code lost:
    
        if (r7.isConnected() != false) goto L20;
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceive(android.content.Context r7, android.content.Intent r8) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2946z.onReceive(android.content.Context, android.content.Intent):void");
    }

    public C2946z(E1 e12) {
        Preconditions.checkNotNull(e12);
        this.f42314d = e12;
    }
}
