package Cm;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;

/* loaded from: classes4.dex */
public final class i implements Am.a {

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f2797a = false;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f2798b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public final LinkedBlockingQueue f2799c = new LinkedBlockingQueue();

    @Override // Am.a
    public final synchronized Am.b a(String str) {
        h hVar;
        hVar = (h) this.f2798b.get(str);
        if (hVar == null) {
            hVar = new h(str, this.f2799c, this.f2797a);
            this.f2798b.put(str, hVar);
        }
        return hVar;
    }
}
