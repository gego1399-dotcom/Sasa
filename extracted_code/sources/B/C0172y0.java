package B;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.y0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0172y0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1317a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I0 f1318b;

    public /* synthetic */ C0172y0(I0 i02, int i10) {
        this.f1317a = i10;
        this.f1318b = i02;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z5;
        switch (this.f1317a) {
            case 0:
                I0 i02 = this.f1318b;
                if (Intrinsics.areEqual(((h0.H0) i02.f1018d).getValue(), i02.f1015a.C2())) {
                    h0.E0 e02 = i02.f1021g;
                    if (((h0.F0) r0.n.t((h0.F0) e02.f45719c, e02)).f45723c == Long.MIN_VALUE && !((Boolean) ((h0.H0) i02.f1022h).getValue()).booleanValue()) {
                        z5 = false;
                        return Boolean.valueOf(z5);
                    }
                }
                z5 = true;
                return Boolean.valueOf(z5);
            default:
                return Long.valueOf(this.f1318b.b());
        }
    }
}
