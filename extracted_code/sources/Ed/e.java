package Ed;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.BinderC2118a3;
import com.google.android.gms.internal.measurement.C2278q3;
import com.google.android.gms.internal.measurement.C2287r3;
import com.google.android.gms.internal.measurement.C2347x3;
import com.google.android.gms.internal.measurement.C2367z3;
import com.google.android.gms.internal.measurement.D3;
import com.google.android.gms.internal.measurement.F3;
import com.google.android.gms.internal.measurement.M3;
import java.util.List;
import java.util.Map;
import nc.InterfaceC4422w0;
import nc.InterfaceC4424x0;
import nc.P0;

/* loaded from: classes.dex */
public final class e implements P0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M3 f4240a;

    public e(M3 m32) {
        this.f4240a = m32;
    }

    @Override // nc.P0
    public final String A() {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f4240a;
        m32.c(new C2367z3(m32, binderC2118a3, 4));
        return binderC2118a3.F0(500L);
    }

    @Override // nc.P0
    public final String D() {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f4240a;
        m32.c(new C2367z3(m32, binderC2118a3, 1));
        return binderC2118a3.F0(50L);
    }

    @Override // nc.P0
    public final String E() {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f4240a;
        m32.c(new C2367z3(m32, binderC2118a3, 0));
        return binderC2118a3.F0(500L);
    }

    @Override // nc.P0
    public final void a(String str, String str2, Bundle bundle) {
        M3 m32 = this.f4240a;
        m32.c(new F3(m32, null, null, str, str2, bundle, true, true));
    }

    @Override // nc.P0
    public final void b(Bundle bundle) {
        M3 m32 = this.f4240a;
        m32.c(new C2278q3(m32, bundle, 0));
    }

    @Override // nc.P0
    public final void c(String str) {
        M3 m32 = this.f4240a;
        m32.c(new C2347x3(m32, str, 1));
    }

    @Override // nc.P0
    public final void d(String str, String str2, Bundle bundle, long j10) {
        Long valueOf = Long.valueOf(j10);
        M3 m32 = this.f4240a;
        m32.c(new F3(m32, valueOf, 0L, str, str2, bundle, true, false));
    }

    @Override // nc.P0
    public final void e(String str) {
        M3 m32 = this.f4240a;
        m32.c(new C2347x3(m32, str, 0));
    }

    @Override // nc.P0
    public final void f(InterfaceC4424x0 interfaceC4424x0) {
        this.f4240a.g(interfaceC4424x0);
    }

    @Override // nc.P0
    public final void g(InterfaceC4424x0 interfaceC4424x0) {
        this.f4240a.h(interfaceC4424x0);
    }

    @Override // nc.P0
    public final int h(String str) {
        return this.f4240a.b(str);
    }

    @Override // nc.P0
    public final Object i(int i10) {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f4240a;
        m32.c(new D3(m32, binderC2118a3, i10));
        return BinderC2118a3.I0(Object.class, binderC2118a3.H0(15000L));
    }

    @Override // nc.P0
    public final Map j(String str, String str2, boolean z5) {
        return this.f4240a.a(str, str2, z5);
    }

    @Override // nc.P0
    public final void k(InterfaceC4422w0 interfaceC4422w0) {
        this.f4240a.f(interfaceC4422w0);
    }

    @Override // nc.P0
    public final void l(String str, String str2, Bundle bundle) {
        M3 m32 = this.f4240a;
        m32.c(new C2287r3(m32, str, str2, bundle));
    }

    @Override // nc.P0
    public final List m(String str, String str2) {
        return this.f4240a.i(str, str2);
    }

    @Override // nc.P0
    public final String x() {
        BinderC2118a3 binderC2118a3 = new BinderC2118a3();
        M3 m32 = this.f4240a;
        m32.c(new C2367z3(m32, binderC2118a3, 3));
        return binderC2118a3.F0(500L);
    }

    @Override // nc.P0
    public final long z() {
        return this.f4240a.j();
    }
}
