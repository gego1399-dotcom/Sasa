package B;

import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class J0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1028a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I0 f1029b;

    public /* synthetic */ J0(I0 i02, int i10) {
        this.f1028a = i10;
        this.f1029b = i02;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f1028a) {
            case 0:
                return new M0(this.f1029b, 0);
            default:
                return new M0(this.f1029b, 1);
        }
    }
}
