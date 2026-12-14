package al;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: al.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1208a implements k {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f20058a;

    public C1208a(k kVar) {
        this.f20058a = new AtomicReference(kVar);
    }

    @Override // al.k
    public final Iterator iterator() {
        k kVar = (k) this.f20058a.getAndSet(null);
        if (kVar != null) {
            return kVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
