package P;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import z0.C5364b;

/* renamed from: P.c0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0656c0 implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11784a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f11785b;

    public /* synthetic */ C0656c0(i0 i0Var, int i10) {
        this.f11784a = i10;
        this.f11785b = i0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f11784a) {
            case 0:
                this.f11785b.b(((C5364b) obj).f58658a);
                break;
            default:
                M0.w wVar = (M0.w) obj;
                this.f11785b.d(M0.v.g(wVar, false));
                wVar.a();
                break;
        }
        return Unit.INSTANCE;
    }
}
