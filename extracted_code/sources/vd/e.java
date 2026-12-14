package vd;

import Ad.X;
import Ad.r0;
import od.AbstractC4497b;

/* loaded from: classes.dex */
public final class e extends AbstractC4497b {

    /* renamed from: b, reason: collision with root package name */
    public final l f56798b;

    public e(l lVar) {
        if (((X) lVar.f56809d).ordinal() != 1) {
        }
        this.f56798b = lVar;
    }

    @Override // od.AbstractC4497b
    public final AbstractC4497b b() {
        l lVar = this.f56798b;
        return new d((String) lVar.f56806a, (r0) lVar.f56810e);
    }
}
