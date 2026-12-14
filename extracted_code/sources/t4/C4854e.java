package t4;

import P4.y;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4695a;

/* renamed from: t4.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4854e extends AbstractC4856g {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f55109d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final Object f55110e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4854e(InterfaceC4695a db2, String sql, EnumC4852c enumC4852c) {
        super(db2, sql);
        Intrinsics.d(db2, "db");
        Intrinsics.d(sql, "sql");
        this.f55110e = enumC4852c;
    }

    @Override // t4.AbstractC4856g, q4.InterfaceC4645c
    public void H() {
        switch (this.f55109d) {
            case 0:
                a();
                ((r4.f) this.f55110e).H();
                break;
            default:
                super.H();
                break;
        }
    }

    @Override // q4.InterfaceC4645c
    public final String M1(int i10) {
        switch (this.f55109d) {
            case 0:
                a();
                y.J0(21, "no row");
                throw null;
            default:
                a();
                y.J0(21, "no row");
                throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final void Z(int i10, String value) {
        switch (this.f55109d) {
            case 0:
                Intrinsics.d(value, "value");
                a();
                ((r4.f) this.f55110e).Z0(i10, value);
                return;
            default:
                Intrinsics.d(value, "value");
                a();
                y.J0(25, "column index out of range");
                throw null;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        switch (this.f55109d) {
            case 0:
                ((r4.f) this.f55110e).close();
                this.f55119c = true;
                break;
            default:
                this.f55119c = true;
                break;
        }
    }

    @Override // q4.InterfaceC4645c
    public final byte[] getBlob(int i10) {
        switch (this.f55109d) {
            case 0:
                a();
                y.J0(21, "no row");
                throw null;
            default:
                a();
                y.J0(21, "no row");
                throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final int getColumnCount() {
        switch (this.f55109d) {
            case 0:
                a();
                break;
            default:
                a();
                break;
        }
        return 0;
    }

    @Override // q4.InterfaceC4645c
    public final String getColumnName(int i10) {
        switch (this.f55109d) {
            case 0:
                a();
                y.J0(21, "no row");
                throw null;
            default:
                a();
                y.J0(21, "no row");
                throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final long getLong(int i10) {
        switch (this.f55109d) {
            case 0:
                a();
                y.J0(21, "no row");
                throw null;
            default:
                a();
                y.J0(21, "no row");
                throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final boolean isNull(int i10) {
        switch (this.f55109d) {
            case 0:
                a();
                y.J0(21, "no row");
                throw null;
            default:
                a();
                y.J0(21, "no row");
                throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final boolean l2() {
        switch (this.f55109d) {
            case 0:
                a();
                ((r4.f) this.f55110e).A();
                return false;
            default:
                int ordinal = ((EnumC4852c) this.f55110e).ordinal();
                InterfaceC4695a interfaceC4695a = this.f55117a;
                if (ordinal == 0) {
                    interfaceC4695a.f0();
                    interfaceC4695a.r0();
                    return false;
                }
                if (ordinal == 1) {
                    interfaceC4695a.r0();
                    return false;
                }
                if (ordinal == 2) {
                    interfaceC4695a.I();
                    return false;
                }
                if (ordinal == 3) {
                    interfaceC4695a.h0();
                    return false;
                }
                if (ordinal != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC4695a.m1();
                return false;
        }
    }

    @Override // q4.InterfaceC4645c
    public final void r(int i10, long j10) {
        switch (this.f55109d) {
            case 0:
                a();
                ((r4.f) this.f55110e).r(i10, j10);
                return;
            default:
                a();
                y.J0(25, "column index out of range");
                throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final void s(int i10, byte[] value) {
        switch (this.f55109d) {
            case 0:
                Intrinsics.d(value, "value");
                a();
                ((r4.f) this.f55110e).s(i10, value);
                return;
            default:
                Intrinsics.d(value, "value");
                a();
                y.J0(25, "column index out of range");
                throw null;
        }
    }

    @Override // q4.InterfaceC4645c
    public final void t(int i10) {
        switch (this.f55109d) {
            case 0:
                a();
                ((r4.f) this.f55110e).t(i10);
                return;
            default:
                a();
                y.J0(25, "column index out of range");
                throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4854e(InterfaceC4695a db2, String sql) {
        super(db2, sql);
        Intrinsics.d(db2, "db");
        Intrinsics.d(sql, "sql");
        this.f55110e = db2.d1(sql);
    }
}
