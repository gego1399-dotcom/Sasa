package i4;

import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4645c;

/* loaded from: classes3.dex */
public final class x implements InterfaceC4645c {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4645c f46937a;

    /* renamed from: b, reason: collision with root package name */
    public final long f46938b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C3680E f46939c;

    public x(C3680E c3680e, InterfaceC4645c delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f46939c = c3680e;
        this.f46937a = delegate;
        this.f46938b = kotlin.jvm.internal.j.u();
    }

    @Override // q4.InterfaceC4645c
    public final void H() {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            this.f46937a.H();
        } else {
            P4.y.J0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final String M1(int i10) {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            return this.f46937a.M1(i10);
        }
        P4.y.J0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // q4.InterfaceC4645c
    public final void Z(int i10, String value) {
        Intrinsics.d(value, "value");
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            this.f46937a.Z(i10, value);
        } else {
            P4.y.J0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            this.f46937a.close();
        } else {
            P4.y.J0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final byte[] getBlob(int i10) {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            return this.f46937a.getBlob(i10);
        }
        P4.y.J0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // q4.InterfaceC4645c
    public final int getColumnCount() {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            return this.f46937a.getColumnCount();
        }
        P4.y.J0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // q4.InterfaceC4645c
    public final String getColumnName(int i10) {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            return this.f46937a.getColumnName(i10);
        }
        P4.y.J0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // q4.InterfaceC4645c
    public final long getLong(int i10) {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            return this.f46937a.getLong(i10);
        }
        P4.y.J0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // q4.InterfaceC4645c
    public final boolean isNull(int i10) {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            return this.f46937a.isNull(i10);
        }
        P4.y.J0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // q4.InterfaceC4645c
    public final boolean l2() {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            return this.f46937a.l2();
        }
        P4.y.J0(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // q4.InterfaceC4645c
    public final void r(int i10, long j10) {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            this.f46937a.r(i10, j10);
        } else {
            P4.y.J0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final void reset() {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            this.f46937a.reset();
        } else {
            P4.y.J0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final void s(int i10, byte[] value) {
        Intrinsics.d(value, "value");
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            this.f46937a.s(i10, value);
        } else {
            P4.y.J0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final void t(int i10) {
        if (this.f46939c.f46858e) {
            P4.y.J0(21, "Statement is recycled");
            throw null;
        }
        if (this.f46938b == kotlin.jvm.internal.j.u()) {
            this.f46937a.t(i10);
        } else {
            P4.y.J0(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}
