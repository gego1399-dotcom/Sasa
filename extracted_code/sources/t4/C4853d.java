package t4;

import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4695a;

/* renamed from: t4.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4853d extends AbstractC4856g {

    /* renamed from: d, reason: collision with root package name */
    public final C4855f f55108d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4853d(InterfaceC4695a db2, String sql, C4855f c4855f) {
        super(db2, sql);
        Intrinsics.d(db2, "db");
        Intrinsics.d(sql, "sql");
        this.f55108d = c4855f;
    }

    @Override // t4.AbstractC4856g, q4.InterfaceC4645c
    public final void H() {
        this.f55108d.H();
    }

    @Override // q4.InterfaceC4645c
    public final String M1(int i10) {
        return this.f55108d.M1(i10);
    }

    @Override // q4.InterfaceC4645c
    public final void Z(int i10, String value) {
        Intrinsics.d(value, "value");
        this.f55108d.Z(i10, value);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.f55108d.close();
    }

    @Override // q4.InterfaceC4645c
    public final byte[] getBlob(int i10) {
        return this.f55108d.getBlob(i10);
    }

    @Override // q4.InterfaceC4645c
    public final int getColumnCount() {
        return this.f55108d.getColumnCount();
    }

    @Override // q4.InterfaceC4645c
    public final String getColumnName(int i10) {
        return this.f55108d.getColumnName(i10);
    }

    @Override // q4.InterfaceC4645c
    public final long getLong(int i10) {
        return this.f55108d.getLong(i10);
    }

    @Override // q4.InterfaceC4645c
    public final boolean isNull(int i10) {
        return this.f55108d.isNull(i10);
    }

    @Override // q4.InterfaceC4645c
    public final boolean l2() {
        C4855f c4855f = this.f55108d;
        boolean l22 = c4855f.l2();
        boolean equalsIgnoreCase = c4855f.M1(0).equalsIgnoreCase("wal");
        InterfaceC4695a interfaceC4695a = this.f55117a;
        if (equalsIgnoreCase) {
            interfaceC4695a.d0();
            return l22;
        }
        interfaceC4695a.K();
        return l22;
    }

    @Override // q4.InterfaceC4645c
    public final void r(int i10, long j10) {
        this.f55108d.r(i10, j10);
    }

    @Override // t4.AbstractC4856g, q4.InterfaceC4645c
    public final void reset() {
        this.f55108d.reset();
    }

    @Override // q4.InterfaceC4645c
    public final void s(int i10, byte[] value) {
        Intrinsics.d(value, "value");
        this.f55108d.s(i10, value);
    }

    @Override // q4.InterfaceC4645c
    public final void t(int i10) {
        this.f55108d.t(i10);
    }

    @Override // q4.InterfaceC4645c
    public final boolean v1() {
        return this.f55108d.v1();
    }
}
