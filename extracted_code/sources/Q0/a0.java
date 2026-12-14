package Q0;

import S0.InterfaceC0865e0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function1;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public abstract class a0 implements InterfaceC4633e {

    /* renamed from: a, reason: collision with root package name */
    public boolean f12595a;

    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(a0 a0Var, b0 b0Var) {
        a0Var.getClass();
        if (b0Var instanceof InterfaceC0865e0) {
            ((InterfaceC0865e0) b0Var).o(a0Var.f12595a);
        }
    }

    public static void f(a0 a0Var, b0 b0Var, int i10, int i11) {
        a0Var.getClass();
        a(a0Var, b0Var);
        b0Var.Z(q1.n.c((i11 & 4294967295L) | (i10 << 32), b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, null);
    }

    public static void g(a0 a0Var, b0 b0Var, long j10) {
        a0Var.getClass();
        a(a0Var, b0Var);
        b0Var.Z(q1.n.c(j10, b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, null);
    }

    public static void i(a0 a0Var, b0 b0Var, int i10, int i11) {
        long j10 = (i10 << 32) | (i11 & 4294967295L);
        if (a0Var.c() == q1.t.f54259a || a0Var.e() == 0) {
            a(a0Var, b0Var);
            b0Var.Z(q1.n.c(j10, b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, null);
        } else {
            int e10 = (a0Var.e() - b0Var.f12597a) - ((int) (j10 >> 32));
            a(a0Var, b0Var);
            b0Var.Z(q1.n.c((e10 << 32) | (((int) (j10 & 4294967295L)) & 4294967295L), b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, null);
        }
    }

    public static void j(a0 a0Var, b0 b0Var, int i10, int i11) {
        c0 c0Var = d0.f12607a;
        long j10 = (i10 << 32) | (i11 & 4294967295L);
        if (a0Var.c() == q1.t.f54259a || a0Var.e() == 0) {
            a(a0Var, b0Var);
            b0Var.Z(q1.n.c(j10, b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, c0Var);
        } else {
            int e10 = (a0Var.e() - b0Var.f12597a) - ((int) (j10 >> 32));
            a(a0Var, b0Var);
            b0Var.Z(q1.n.c((e10 << 32) | (((int) (j10 & 4294967295L)) & 4294967295L), b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, c0Var);
        }
    }

    public static void o(a0 a0Var, b0 b0Var, int i10, int i11, Function1 function1, int i12) {
        if ((i12 & 8) != 0) {
            function1 = d0.f12607a;
        }
        a0Var.getClass();
        a(a0Var, b0Var);
        b0Var.Z(q1.n.c((i11 & 4294967295L) | (i10 << 32), b0Var.f12601e), BitmapDescriptorFactory.HUE_RED, function1);
    }

    public float b(C0709o c0709o) {
        return Float.NaN;
    }

    public abstract q1.t c();

    public abstract int e();
}
