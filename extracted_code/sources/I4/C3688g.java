package i4;

import kotlin.jvm.internal.Intrinsics;
import q4.InterfaceC4645c;

/* renamed from: i4.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3688g implements InterfaceC4645c {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC4645c f46882a;

    public C3688g(InterfaceC4645c delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f46882a = delegate;
    }

    @Override // q4.InterfaceC4645c
    public final void H() {
        this.f46882a.H();
    }

    @Override // q4.InterfaceC4645c
    public final String M1(int i10) {
        return this.f46882a.M1(i10);
    }

    @Override // q4.InterfaceC4645c
    public final void Z(int i10, String value) {
        Intrinsics.d(value, "value");
        this.f46882a.Z(i10, value);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        InterfaceC4645c interfaceC4645c = this.f46882a;
        interfaceC4645c.reset();
        interfaceC4645c.H();
    }

    @Override // q4.InterfaceC4645c
    public final byte[] getBlob(int i10) {
        return this.f46882a.getBlob(i10);
    }

    @Override // q4.InterfaceC4645c
    public final int getColumnCount() {
        return this.f46882a.getColumnCount();
    }

    @Override // q4.InterfaceC4645c
    public final String getColumnName(int i10) {
        return this.f46882a.getColumnName(i10);
    }

    @Override // q4.InterfaceC4645c
    public final long getLong(int i10) {
        return this.f46882a.getLong(i10);
    }

    @Override // q4.InterfaceC4645c
    public final boolean isNull(int i10) {
        return this.f46882a.isNull(i10);
    }

    @Override // q4.InterfaceC4645c
    public final boolean l2() {
        return this.f46882a.l2();
    }

    @Override // q4.InterfaceC4645c
    public final void r(int i10, long j10) {
        this.f46882a.r(i10, j10);
    }

    @Override // q4.InterfaceC4645c
    public final void reset() {
        this.f46882a.reset();
    }

    @Override // q4.InterfaceC4645c
    public final void s(int i10, byte[] value) {
        Intrinsics.d(value, "value");
        this.f46882a.s(i10, value);
    }

    @Override // q4.InterfaceC4645c
    public final void t(int i10) {
        this.f46882a.t(i10);
    }

    @Override // q4.InterfaceC4645c
    public final boolean v1() {
        return this.f46882a.v1();
    }
}
