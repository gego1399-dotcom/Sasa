package il;

import h1.AbstractC3533l;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f47214a = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_next$volatile");

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f47215b = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public c(s sVar) {
        this._prev$volatile = sVar;
    }

    public final void b() {
        f47215b.set(this, null);
    }

    public final c c() {
        Object obj = f47214a.get(this);
        if (obj == AbstractC3773b.f47213a) {
            return null;
        }
        return (c) obj;
    }

    public abstract boolean d();

    public final void e() {
        Object obj;
        c c2;
        if (c() == null) {
            return;
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f47215b;
            c cVar = (c) atomicReferenceFieldUpdater.get(this);
            while (cVar != null && cVar.d()) {
                cVar = (c) atomicReferenceFieldUpdater.get(cVar);
            }
            c c4 = c();
            Intrinsics.checkNotNull(c4);
            while (c4.d() && (c2 = c4.c()) != null) {
                c4 = c2;
            }
            do {
                obj = atomicReferenceFieldUpdater.get(c4);
            } while (!AbstractC3533l.t(atomicReferenceFieldUpdater, c4, obj, ((c) obj) == null ? null : cVar));
            if (cVar != null) {
                f47214a.set(cVar, c4);
            }
            if (!c4.d() || c4.c() == null) {
                if (cVar == null || !cVar.d()) {
                    return;
                }
            }
        }
    }
}
