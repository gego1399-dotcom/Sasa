package wm;

import java.util.AbstractList;
import rm.f;
import um.g;

/* loaded from: classes4.dex */
public final class e extends AbstractList {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractList f57302a;

    public e(long j10, f fVar, Rf.a aVar) {
        if (zm.b.c("moov/mvex/trex", fVar, false).isEmpty()) {
            this.f57302a = new b(j10, fVar, aVar);
        } else {
            this.f57302a = new d(j10, fVar, aVar);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (g) this.f57302a.get(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f57302a.size();
    }
}
