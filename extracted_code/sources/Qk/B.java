package Qk;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class B extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f12974c = 1;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Q f12975d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(Jk.o oVar, M m, Q q5, List list, boolean z5) {
        super(1);
        this.f12975d = q5;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i10 = this.f12974c;
        Q q5 = this.f12975d;
        switch (i10) {
            case 0:
                Rk.f refiner = (Rk.f) obj;
                Intrinsics.d(refiner, "refiner");
                int i11 = C.f12976a;
                q5.j();
                break;
            default:
                Rk.f kotlinTypeRefiner = (Rk.f) obj;
                Intrinsics.d(kotlinTypeRefiner, "kotlinTypeRefiner");
                int i12 = C.f12976a;
                q5.j();
                break;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(M m, Q q5, List list, boolean z5) {
        super(1);
        this.f12975d = q5;
    }
}
