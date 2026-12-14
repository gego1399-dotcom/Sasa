package P;

import d1.C2836g;
import h0.H0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: P.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0670n implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11872a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ A0 f11873b;

    public /* synthetic */ C0670n(A0 a02, int i10) {
        this.f11872a = i10;
        this.f11873b = a02;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        d1.I i10;
        switch (this.f11872a) {
            case 0:
                A0 a02 = this.f11873b;
                return Boolean.valueOf(a02 != null ? ((Boolean) new C0670n(a02, 2).invoke()).booleanValue() : false);
            case 1:
                A0 a03 = this.f11873b;
                return Boolean.valueOf(a03 != null ? ((Boolean) new C0670n(a03, 2).invoke()).booleanValue() : false);
            default:
                A0 a04 = this.f11873b;
                C2836g c2836g = a04.f11594b;
                d1.J j10 = (d1.J) ((H0) a04.f11593a).getValue();
                return Boolean.valueOf(Intrinsics.areEqual(c2836g, (j10 == null || (i10 = j10.f41635a) == null) ? null : i10.f41625a));
        }
    }
}
