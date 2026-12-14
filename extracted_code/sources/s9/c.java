package S9;

import h0.H0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15061a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f15062b;

    public /* synthetic */ c(f fVar, int i10) {
        this.f15061a = i10;
        this.f15062b = fVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f15061a) {
            case 0:
                ((H0) this.f15062b.f15069a).setValue(Boolean.FALSE);
                break;
            default:
                ((H0) this.f15062b.f15069a).setValue(Boolean.TRUE);
                break;
        }
        return Unit.INSTANCE;
    }
}
