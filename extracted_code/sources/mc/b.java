package mc;

import android.os.Bundle;
import com.google.android.gms.common.internal.Preconditions;
import java.util.List;
import java.util.Map;
import nc.InterfaceC4422w0;
import nc.InterfaceC4424x0;
import nc.P0;

/* loaded from: classes.dex */
public final class b extends c {

    /* renamed from: a, reason: collision with root package name */
    public final P0 f51776a;

    public b(P0 p02) {
        Preconditions.checkNotNull(p02);
        this.f51776a = p02;
    }

    @Override // nc.P0
    public final String A() {
        return this.f51776a.A();
    }

    @Override // nc.P0
    public final String D() {
        return this.f51776a.D();
    }

    @Override // nc.P0
    public final String E() {
        return this.f51776a.E();
    }

    @Override // nc.P0
    public final void a(String str, String str2, Bundle bundle) {
        this.f51776a.a(str, str2, bundle);
    }

    @Override // nc.P0
    public final void b(Bundle bundle) {
        this.f51776a.b(bundle);
    }

    @Override // nc.P0
    public final void c(String str) {
        this.f51776a.c(str);
    }

    @Override // nc.P0
    public final void d(String str, String str2, Bundle bundle, long j10) {
        this.f51776a.d(str, str2, bundle, j10);
    }

    @Override // nc.P0
    public final void e(String str) {
        this.f51776a.e(str);
    }

    @Override // nc.P0
    public final void f(InterfaceC4424x0 interfaceC4424x0) {
        this.f51776a.f(interfaceC4424x0);
    }

    @Override // nc.P0
    public final void g(InterfaceC4424x0 interfaceC4424x0) {
        this.f51776a.g(interfaceC4424x0);
    }

    @Override // nc.P0
    public final int h(String str) {
        return this.f51776a.h(str);
    }

    @Override // nc.P0
    public final Object i(int i10) {
        return this.f51776a.i(i10);
    }

    @Override // nc.P0
    public final Map j(String str, String str2, boolean z5) {
        return this.f51776a.j(str, str2, z5);
    }

    @Override // nc.P0
    public final void k(InterfaceC4422w0 interfaceC4422w0) {
        this.f51776a.k(interfaceC4422w0);
    }

    @Override // nc.P0
    public final void l(String str, String str2, Bundle bundle) {
        this.f51776a.l(str, str2, bundle);
    }

    @Override // nc.P0
    public final List m(String str, String str2) {
        return this.f51776a.m(str, str2);
    }

    @Override // mc.c
    public final Map n(boolean z5) {
        return this.f51776a.j(null, null, z5);
    }

    @Override // mc.c
    public final Boolean o() {
        return (Boolean) this.f51776a.i(4);
    }

    @Override // mc.c
    public final Integer p() {
        return (Integer) this.f51776a.i(3);
    }

    @Override // mc.c
    public final String q() {
        return (String) this.f51776a.i(0);
    }

    @Override // mc.c
    public final Long r() {
        return (Long) this.f51776a.i(1);
    }

    @Override // mc.c
    public final Double s() {
        return (Double) this.f51776a.i(2);
    }

    @Override // nc.P0
    public final String x() {
        return this.f51776a.x();
    }

    @Override // nc.P0
    public final long z() {
        return this.f51776a.z();
    }
}
