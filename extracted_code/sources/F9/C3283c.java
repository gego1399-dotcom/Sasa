package f9;

import gl.InterfaceC3448j;
import gl.l0;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: f9.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3283c implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44632a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C3285e f44633b;

    public /* synthetic */ C3283c(C3285e c3285e, int i10) {
        this.f44632a = i10;
        this.f44633b = c3285e;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f44632a) {
            case 0:
                C3285e c3285e = this.f44633b;
                l0 l0Var = c3285e.f44638B;
                Z8.c a2 = C3285e.a((String) obj, (List) c3285e.f44640y.f15674f.f45566a.getValue());
                l0Var.getClass();
                l0Var.j(null, a2);
                break;
            default:
                C3285e c3285e2 = this.f44633b;
                l0 l0Var2 = c3285e2.f44638B;
                Z8.c a10 = C3285e.a((String) c3285e2.f44640y.f15670b.f45566a.getValue(), (List) obj);
                l0Var2.getClass();
                l0Var2.j(null, a10);
                break;
        }
        return Unit.INSTANCE;
    }
}
