package h0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class D0 extends r0.x {

    /* renamed from: c, reason: collision with root package name */
    public int f45711c;

    public D0(long j10, int i10) {
        super(j10);
        this.f45711c = i10;
    }

    @Override // r0.x
    public final void a(r0.x xVar) {
        Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.f45711c = ((D0) xVar).f45711c;
    }

    @Override // r0.x
    public final r0.x b(long j10) {
        return new D0(j10, this.f45711c);
    }
}
