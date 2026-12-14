package I;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: I.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C0482z implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6911a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q0.b0 f6912b;

    public /* synthetic */ C0482z(Q0.b0 b0Var, int i10) {
        this.f6911a = i10;
        this.f6912b = b0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Q0.a0 a0Var = (Q0.a0) obj;
        switch (this.f6911a) {
            case 0:
                Q0.a0.i(a0Var, this.f6912b, 0, 0);
                break;
            case 1:
                q1.t c2 = a0Var.c();
                q1.t tVar = q1.t.f54259a;
                Q0.b0 b0Var = this.f6912b;
                if (c2 == tVar || a0Var.e() == 0) {
                    Q0.a0.a(a0Var, b0Var);
                    b0Var.Z(q1.n.c(0L, b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, null);
                } else {
                    long e10 = ((a0Var.e() - b0Var.f12597a) - r1) << 32;
                    Q0.a0.a(a0Var, b0Var);
                    b0Var.Z(q1.n.c((((int) 0) & 4294967295L) | e10, b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, null);
                }
                break;
            case 2:
                Q0.a0.i(a0Var, this.f6912b, 0, 0);
                break;
            case 3:
                Q0.a0.i(a0Var, this.f6912b, 0, 0);
                break;
            case 4:
                Q0.a0.f(a0Var, this.f6912b, 0, 0);
                break;
            case 5:
                Q0.a0.i(a0Var, this.f6912b, 0, 0);
                break;
            case 6:
                Q0.a0.f(a0Var, this.f6912b, 0, 0);
                break;
            default:
                Q0.a0.f(a0Var, this.f6912b, 0, 0);
                break;
        }
        return Unit.INSTANCE;
    }
}
