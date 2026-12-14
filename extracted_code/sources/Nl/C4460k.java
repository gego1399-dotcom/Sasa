package nl;

import il.s;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* renamed from: nl.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4460k extends s {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f53310e;

    public C4460k(long j10, C4460k c4460k, int i10) {
        super(j10, c4460k, i10);
        this.f53310e = new AtomicReferenceArray(AbstractC4459j.f53309f);
    }

    @Override // il.s
    public final int g() {
        return AbstractC4459j.f53309f;
    }

    @Override // il.s
    public final void h(int i10, Aj.k kVar) {
        this.f53310e.set(i10, AbstractC4459j.f53308e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.f47253c + ", hashCode=" + hashCode() + ']';
    }
}
