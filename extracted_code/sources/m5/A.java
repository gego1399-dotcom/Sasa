package M5;

import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class A implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10146a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.models.n f10147b;

    public /* synthetic */ A(com.braze.models.n nVar, int i10) {
        this.f10146a = i10;
        this.f10147b = nVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f10146a) {
            case 0:
                return com.braze.managers.w.e(this.f10147b);
            case 1:
                return com.braze.managers.w.f(this.f10147b);
            case 2:
                return com.braze.managers.w.a(this.f10147b);
            default:
                return com.braze.managers.w.b(this.f10147b);
        }
    }
}
