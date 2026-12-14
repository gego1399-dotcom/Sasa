package A;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import t0.InterfaceC4824e;

/* loaded from: classes3.dex */
public final class b0 extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f99c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f100d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f101e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b0(d0 d0Var, long j10, int i10) {
        super(1);
        this.f99c = i10;
        this.f100d = d0Var;
        this.f101e = j10;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Function1 function1;
        Function1 function12;
        long j10;
        int ordinal;
        switch (this.f99c) {
            case 0:
                int ordinal2 = ((T) obj).ordinal();
                d0 d0Var = this.f100d;
                long j11 = this.f101e;
                if (ordinal2 == 0) {
                    O o3 = d0Var.f109r.f117a.f204b;
                    if (o3 != null && (function1 = o3.f61b) != null) {
                        j11 = ((q1.r) function1.invoke(new q1.r(j11))).f54258a;
                    }
                } else if (ordinal2 != 1) {
                    if (ordinal2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    O o10 = d0Var.f110s.f129a.f204b;
                    if (o10 != null && (function12 = o10.f61b) != null) {
                        j11 = ((q1.r) function12.invoke(new q1.r(j11))).f54258a;
                    }
                }
                return new q1.r(j11);
            default:
                T t9 = (T) obj;
                d0 d0Var2 = this.f100d;
                if (d0Var2.f113w != null && d0Var2.K0() != null && !Intrinsics.areEqual(d0Var2.f113w, d0Var2.K0()) && (ordinal = t9.ordinal()) != 0 && ordinal != 1) {
                    if (ordinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    O o11 = d0Var2.f110s.f129a.f204b;
                    if (o11 != null) {
                        Function1 function13 = o11.f61b;
                        long j12 = this.f101e;
                        long j13 = ((q1.r) function13.invoke(new q1.r(j12))).f54258a;
                        InterfaceC4824e K02 = d0Var2.K0();
                        Intrinsics.checkNotNull(K02);
                        q1.t tVar = q1.t.f54259a;
                        long a2 = K02.a(j12, j13, tVar);
                        InterfaceC4824e interfaceC4824e = d0Var2.f113w;
                        Intrinsics.checkNotNull(interfaceC4824e);
                        j10 = q1.n.b(a2, interfaceC4824e.a(j12, j13, tVar));
                        return new q1.n(j10);
                    }
                }
                j10 = 0;
                return new q1.n(j10);
        }
    }
}
