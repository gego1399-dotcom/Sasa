package P;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class u0 implements F.z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F.z0 f11964a;

    /* renamed from: b, reason: collision with root package name */
    public final h0.F f11965b;

    /* renamed from: c, reason: collision with root package name */
    public final h0.F f11966c;

    public u0(F.z0 z0Var, final w0 w0Var) {
        this.f11964a = z0Var;
        final int i10 = 0;
        this.f11965b = androidx.compose.runtime.d.e(new Function0() { // from class: P.t0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        w0 w0Var2 = w0Var;
                        return Boolean.valueOf(w0Var2.a() < w0Var2.f11978b.e());
                    default:
                        return Boolean.valueOf(w0Var.a() > BitmapDescriptorFactory.HUE_RED);
                }
            }
        });
        final int i11 = 1;
        this.f11966c = androidx.compose.runtime.d.e(new Function0() { // from class: P.t0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                switch (i11) {
                    case 0:
                        w0 w0Var2 = w0Var;
                        return Boolean.valueOf(w0Var2.a() < w0Var2.f11978b.e());
                    default:
                        return Boolean.valueOf(w0Var.a() > BitmapDescriptorFactory.HUE_RED);
                }
            }
        });
    }

    @Override // F.z0
    public final Object a(D.f0 f0Var, Function2 function2, Cj.c cVar) {
        return this.f11964a.a(f0Var, function2, cVar);
    }

    @Override // F.z0
    public final boolean b() {
        return this.f11964a.b();
    }

    @Override // F.z0
    public final boolean c() {
        return ((Boolean) this.f11966c.getValue()).booleanValue();
    }

    @Override // F.z0
    public final boolean d() {
        return ((Boolean) this.f11965b.getValue()).booleanValue();
    }

    @Override // F.z0
    public final float e(float f6) {
        return this.f11964a.e(f6);
    }
}
