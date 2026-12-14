package Vl;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class s extends M {

    /* renamed from: e, reason: collision with root package name */
    public M f17182e;

    public s(M delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f17182e = delegate;
    }

    @Override // Vl.M
    public final M a() {
        return this.f17182e.a();
    }

    @Override // Vl.M
    public final M b() {
        return this.f17182e.b();
    }

    @Override // Vl.M
    public final long c() {
        return this.f17182e.c();
    }

    @Override // Vl.M
    public final M d(long j10) {
        return this.f17182e.d(j10);
    }

    @Override // Vl.M
    public final boolean e() {
        return this.f17182e.e();
    }

    @Override // Vl.M
    public final void f() {
        this.f17182e.f();
    }

    @Override // Vl.M
    public final M g(long j10, TimeUnit unit) {
        Intrinsics.d(unit, "unit");
        return this.f17182e.g(j10, unit);
    }

    @Override // Vl.M
    public final long h() {
        return this.f17182e.h();
    }
}
