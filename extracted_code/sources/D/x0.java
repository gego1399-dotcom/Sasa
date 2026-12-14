package D;

import B.C0157q0;
import F.C0347n;
import com.google.android.recaptcha.internal.I7;
import h0.E0;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class x0 implements F.z0 {

    /* renamed from: i, reason: collision with root package name */
    public static final I7 f3024i = new I7(new Aj.c(1, 0), new C0157q0(27));

    /* renamed from: a, reason: collision with root package name */
    public final E0 f3025a;

    /* renamed from: e, reason: collision with root package name */
    public float f3029e;

    /* renamed from: g, reason: collision with root package name */
    public final h0.F f3031g;

    /* renamed from: h, reason: collision with root package name */
    public final h0.F f3032h;

    /* renamed from: b, reason: collision with root package name */
    public final E0 f3026b = androidx.compose.runtime.d.g(0);

    /* renamed from: c, reason: collision with root package name */
    public final G.j f3027c = new G.j();

    /* renamed from: d, reason: collision with root package name */
    public final E0 f3028d = androidx.compose.runtime.d.g(Integer.MAX_VALUE);

    /* renamed from: f, reason: collision with root package name */
    public final C0347n f3030f = new C0347n(new B9.e(6, this));

    public x0(int i10) {
        this.f3025a = androidx.compose.runtime.d.g(i10);
        final int i11 = 0;
        this.f3031g = androidx.compose.runtime.d.e(new Function0(this) { // from class: D.w0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ x0 f3022b;

            {
                this.f3022b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        x0 x0Var = this.f3022b;
                        return Boolean.valueOf(x0Var.f() < x0Var.f3028d.e());
                    default:
                        return Boolean.valueOf(this.f3022b.f() > 0);
                }
            }
        });
        final int i12 = 1;
        this.f3032h = androidx.compose.runtime.d.e(new Function0(this) { // from class: D.w0

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ x0 f3022b;

            {
                this.f3022b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i12) {
                    case 0:
                        x0 x0Var = this.f3022b;
                        return Boolean.valueOf(x0Var.f() < x0Var.f3028d.e());
                    default:
                        return Boolean.valueOf(this.f3022b.f() > 0);
                }
            }
        });
    }

    @Override // F.z0
    public final Object a(f0 f0Var, Function2 function2, Cj.c cVar) {
        Object a2 = this.f3030f.a(f0Var, function2, cVar);
        return a2 == Bj.h.getCOROUTINE_SUSPENDED() ? a2 : Unit.INSTANCE;
    }

    @Override // F.z0
    public final boolean b() {
        return this.f3030f.b();
    }

    @Override // F.z0
    public final boolean c() {
        return ((Boolean) this.f3032h.getValue()).booleanValue();
    }

    @Override // F.z0
    public final boolean d() {
        return ((Boolean) this.f3031g.getValue()).booleanValue();
    }

    @Override // F.z0
    public final float e(float f6) {
        return this.f3030f.e(f6);
    }

    public final int f() {
        return this.f3025a.e();
    }
}
