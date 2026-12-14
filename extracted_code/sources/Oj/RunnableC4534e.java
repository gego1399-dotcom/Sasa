package oj;

import android.util.Log;
import com.google.android.gms.stats.WakeLock;
import g3.n;
import java.util.logging.Logger;
import o2.C4479d;
import tc.C4879o;
import tc.InterfaceC4869e;
import uj.C4979a;

/* renamed from: oj.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC4534e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f53572a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f53573b;

    public /* synthetic */ RunnableC4534e(int i10, Object obj) {
        this.f53572a = i10;
        this.f53573b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f53572a) {
            case 0:
                ((n) ((nj.g) this.f53573b).f53131b).run();
                return;
            case 1:
                h hVar = (h) ((C4479d) this.f53573b).f53358b;
                Logger logger = h.f53583p;
                hVar.f53189k = 3;
                hVar.a("close", new Object[0]);
                return;
            case 2:
                h hVar2 = (h) ((RunnableC4534e) this.f53573b).f53573b;
                hVar2.f53180b = true;
                hVar2.a("drain", new Object[0]);
                return;
            case 3:
                C4979a.b(new RunnableC4534e(2, this));
                return;
            case 4:
                WakeLock wakeLock = (WakeLock) this.f53573b;
                synchronized (wakeLock.f30913a) {
                    try {
                        if (wakeLock.isHeld()) {
                            Log.e("WakeLock", String.valueOf(wakeLock.f30922j).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                            wakeLock.a();
                            if (wakeLock.isHeld()) {
                                wakeLock.f30915c = 1;
                                wakeLock.b();
                                return;
                            }
                            return;
                        }
                        return;
                    } finally {
                    }
                }
            default:
                C4879o c4879o = (C4879o) this.f53573b;
                synchronized (c4879o.f55165c) {
                    try {
                        InterfaceC4869e interfaceC4869e = (InterfaceC4869e) c4879o.f55166d;
                        if (interfaceC4869e != null) {
                            interfaceC4869e.b();
                        }
                    } finally {
                    }
                }
                return;
        }
    }
}
