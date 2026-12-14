package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.api.internal.ListenerHolder;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.gms.internal.measurement.h5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2190h5 implements ListenerHolder.Notifier {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f30233a;

    public C2190h5(BinderC2210j5 binderC2210j5, byte[] bArr) {
        this.f30233a = bArr;
        Objects.requireNonNull(binderC2210j5);
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void notifyListener(Object obj) {
        boolean z5;
        boolean z6;
        R6 r6 = (R6) obj;
        try {
            byte[] bArr = this.f30233a;
            C2155e0 c2155e0 = C2155e0.f30189a;
            int i10 = O.f29847a;
            I6 t9 = I6.t(bArr, C2155e0.f30190b);
            Iterator it = r6.f29948b.f29966f.iterator();
            boolean z10 = false;
            while (it.hasNext()) {
                C6 c62 = (C6) it.next();
                List s6 = t9.s();
                c62.getClass();
                E0 e02 = G6.f29689i;
                e02.getClass();
                if (s6 == null || s6.isEmpty()) {
                    z5 = false;
                } else {
                    Iterator it2 = s6.iterator();
                    z5 = false;
                    while (it2.hasNext()) {
                        C2360y6 c2360y6 = (C2360y6) ((ConcurrentHashMap) e02.f29642a).get((String) it2.next());
                        if (c2360y6 != null) {
                            G6 g62 = c2360y6.f30509a;
                            if (g62.f29695e) {
                                Kl.e eVar = g62.f29691a;
                                if (eVar != null && (eVar.f9291a || ((C2132b7) eVar.f9295e).f30155a == 3 || g62.f29698h.b())) {
                                    synchronized (g62) {
                                        try {
                                            Kl.e eVar2 = g62.f29691a;
                                            if (eVar2 != null) {
                                                if (!eVar2.f9291a) {
                                                    if (!(((C2132b7) eVar2.f9295e).f30155a == 3)) {
                                                        if (g62.f29698h.b()) {
                                                        }
                                                    }
                                                }
                                                g62.f29691a = null;
                                                ((AtomicInteger) g62.f29697g.f29642a).incrementAndGet();
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            z5 |= z6;
                        }
                    }
                }
                if (z5 && !z10) {
                    r6.f29947a.b();
                    z10 = true;
                }
            }
        } catch (C2364z0 unused) {
            r6.getClass();
        }
    }

    @Override // com.google.android.gms.common.api.internal.ListenerHolder.Notifier
    public final void onNotifyListenerFailed() {
    }
}
