package P;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: P.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0658d0 implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f11788b;

    public /* synthetic */ C0658d0(i0 i0Var, int i10) {
        this.f11787a = i10;
        this.f11788b = i0Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f11787a) {
            case 0:
                this.f11788b.onStop();
                break;
            default:
                this.f11788b.onCancel();
                break;
        }
        return Unit.INSTANCE;
    }
}
