package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;

/* loaded from: classes.dex */
public abstract class H5 {

    /* renamed from: a, reason: collision with root package name */
    public static final E0 f29725a;

    static {
        AbstractC2146d1 abstractC2146d1;
        ((C2194i) AbstractC2144d.f30180a).getClass();
        AtomicReference atomicReference = C2234m.f30312f;
        String str = "Phlogger";
        if (atomicReference.get() != null) {
            C2254o c2254o = (C2254o) atomicReference.get();
            abstractC2146d1 = new C2274q(str, c2254o.f30331a, c2254o.f30332b, c2254o.f30333c);
        } else {
            int i10 = 7;
            while (true) {
                if (i10 >= 0) {
                    char charAt = "Phlogger".charAt(i10);
                    if (charAt != '$') {
                        if (charAt == '.') {
                            break;
                        } else {
                            i10--;
                        }
                    } else {
                        str = "Phlogger".replace('$', '.');
                        break;
                    }
                } else {
                    break;
                }
            }
            C2234m c2234m = new C2234m(str);
            if (C2234m.f30309c || C2234m.f30310d) {
                c2234m.f30315b = new C2264p(str);
            } else if (C2234m.f30311e) {
                C2254o c2254o2 = C2274q.f30369h;
                c2234m.f30315b = new C2274q(str, Level.OFF, c2254o2.f30332b, c2254o2.f30333c);
            } else {
                c2234m.f30315b = null;
            }
            ConcurrentLinkedQueue concurrentLinkedQueue = AbstractC2214k.f30283a;
            concurrentLinkedQueue.offer(c2234m);
            abstractC2146d1 = c2234m;
            if (atomicReference.get() != null) {
                while (true) {
                    C2234m c2234m2 = (C2234m) concurrentLinkedQueue.poll();
                    if (c2234m2 == null) {
                        break;
                    }
                    C2254o c2254o3 = (C2254o) atomicReference.get();
                    c2234m2.f30315b = new C2274q((String) c2234m2.f30181a, c2254o3.f30331a, c2254o3.f30332b, c2254o3.f30333c);
                }
                C2234m.k();
                abstractC2146d1 = c2234m;
            }
        }
        f29725a = new E0(abstractC2146d1);
    }
}
