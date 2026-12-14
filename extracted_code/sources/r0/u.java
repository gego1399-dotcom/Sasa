package r0;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import l0.AbstractC4122c;

/* loaded from: classes3.dex */
public final class u extends x {

    /* renamed from: c, reason: collision with root package name */
    public AbstractC4122c f54493c;

    /* renamed from: d, reason: collision with root package name */
    public int f54494d;

    /* renamed from: e, reason: collision with root package name */
    public int f54495e;

    public u(long j10, AbstractC4122c abstractC4122c) {
        super(j10);
        this.f54493c = abstractC4122c;
    }

    @Override // r0.x
    public final void a(x xVar) {
        synchronized (q.f54470a) {
            Intrinsics.b(xVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.StateListStateRecord>");
            this.f54493c = ((u) xVar).f54493c;
            this.f54494d = ((u) xVar).f54494d;
            this.f54495e = ((u) xVar).f54495e;
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // r0.x
    public final x b(long j10) {
        return new u(j10, this.f54493c);
    }
}
