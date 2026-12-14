package h0;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class F0 extends r0.x {

    /* renamed from: c, reason: collision with root package name */
    public long f45723c;

    public F0(long j10, long j11) {
        super(j10);
        this.f45723c = j11;
    }

    @Override // r0.x
    public final void a(r0.x xVar) {
        Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord");
        this.f45723c = ((F0) xVar).f45723c;
    }

    @Override // r0.x
    public final r0.x b(long j10) {
        return new F0(j10, this.f45723c);
    }
}
