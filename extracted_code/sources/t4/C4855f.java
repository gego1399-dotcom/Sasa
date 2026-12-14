package t4;

import P4.y;
import android.database.Cursor;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import nc.J0;
import r4.InterfaceC4695a;

/* renamed from: t4.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4855f extends AbstractC4856g {

    /* renamed from: d, reason: collision with root package name */
    public int[] f55111d;

    /* renamed from: e, reason: collision with root package name */
    public long[] f55112e;

    /* renamed from: f, reason: collision with root package name */
    public double[] f55113f;

    /* renamed from: g, reason: collision with root package name */
    public String[] f55114g;

    /* renamed from: h, reason: collision with root package name */
    public byte[][] f55115h;

    /* renamed from: i, reason: collision with root package name */
    public Cursor f55116i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4855f(InterfaceC4695a db2, String sql) {
        super(db2, sql);
        Intrinsics.d(db2, "db");
        Intrinsics.d(sql, "sql");
        this.f55111d = new int[0];
        this.f55112e = new long[0];
        this.f55113f = new double[0];
        this.f55114g = new String[0];
        this.f55115h = new byte[0][];
    }

    public static void d(Cursor cursor, int i10) {
        if (i10 < 0 || i10 >= cursor.getColumnCount()) {
            y.J0(25, "column index out of range");
            throw null;
        }
    }

    @Override // t4.AbstractC4856g, q4.InterfaceC4645c
    public final void H() {
        a();
        this.f55111d = new int[0];
        this.f55112e = new long[0];
        this.f55113f = new double[0];
        this.f55114g = new String[0];
        this.f55115h = new byte[0][];
    }

    @Override // q4.InterfaceC4645c
    public final String M1(int i10) {
        a();
        Cursor e10 = e();
        d(e10, i10);
        String string = e10.getString(i10);
        Intrinsics.c(string, "getString(...)");
        return string;
    }

    @Override // q4.InterfaceC4645c
    public final void Z(int i10, String value) {
        Intrinsics.d(value, "value");
        a();
        b(3, i10);
        this.f55111d[i10] = 3;
        this.f55114g[i10] = value;
    }

    public final void b(int i10, int i11) {
        int i12 = i11 + 1;
        int[] iArr = this.f55111d;
        if (iArr.length < i12) {
            int[] copyOf = Arrays.copyOf(iArr, i12);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f55111d = copyOf;
        }
        if (i10 == 1) {
            long[] jArr = this.f55112e;
            if (jArr.length < i12) {
                long[] copyOf2 = Arrays.copyOf(jArr, i12);
                Intrinsics.c(copyOf2, "copyOf(...)");
                this.f55112e = copyOf2;
                return;
            }
            return;
        }
        if (i10 == 2) {
            double[] dArr = this.f55113f;
            if (dArr.length < i12) {
                double[] copyOf3 = Arrays.copyOf(dArr, i12);
                Intrinsics.c(copyOf3, "copyOf(...)");
                this.f55113f = copyOf3;
                return;
            }
            return;
        }
        if (i10 == 3) {
            String[] strArr = this.f55114g;
            if (strArr.length < i12) {
                Object[] copyOf4 = Arrays.copyOf(strArr, i12);
                Intrinsics.c(copyOf4, "copyOf(...)");
                this.f55114g = (String[]) copyOf4;
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        byte[][] bArr = this.f55115h;
        if (bArr.length < i12) {
            Object[] copyOf5 = Arrays.copyOf(bArr, i12);
            Intrinsics.c(copyOf5, "copyOf(...)");
            this.f55115h = (byte[][]) copyOf5;
        }
    }

    public final void c() {
        if (this.f55116i == null) {
            this.f55116i = this.f55117a.D1(new J0(8, this));
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.f55119c) {
            H();
            reset();
        }
        this.f55119c = true;
    }

    public final Cursor e() {
        Cursor cursor = this.f55116i;
        if (cursor != null) {
            return cursor;
        }
        y.J0(21, "no row");
        throw null;
    }

    @Override // q4.InterfaceC4645c
    public final byte[] getBlob(int i10) {
        a();
        Cursor e10 = e();
        d(e10, i10);
        byte[] blob = e10.getBlob(i10);
        Intrinsics.c(blob, "getBlob(...)");
        return blob;
    }

    @Override // q4.InterfaceC4645c
    public final int getColumnCount() {
        a();
        c();
        Cursor cursor = this.f55116i;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // q4.InterfaceC4645c
    public final String getColumnName(int i10) {
        a();
        c();
        Cursor cursor = this.f55116i;
        if (cursor == null) {
            throw new IllegalStateException("Required value was null.");
        }
        d(cursor, i10);
        String columnName = cursor.getColumnName(i10);
        Intrinsics.c(columnName, "getColumnName(...)");
        return columnName;
    }

    @Override // q4.InterfaceC4645c
    public final long getLong(int i10) {
        a();
        Cursor e10 = e();
        d(e10, i10);
        return e10.getLong(i10);
    }

    @Override // q4.InterfaceC4645c
    public final boolean isNull(int i10) {
        a();
        Cursor e10 = e();
        d(e10, i10);
        return e10.isNull(i10);
    }

    @Override // q4.InterfaceC4645c
    public final boolean l2() {
        a();
        c();
        Cursor cursor = this.f55116i;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // q4.InterfaceC4645c
    public final void r(int i10, long j10) {
        a();
        b(1, i10);
        this.f55111d[i10] = 1;
        this.f55112e[i10] = j10;
    }

    @Override // t4.AbstractC4856g, q4.InterfaceC4645c
    public final void reset() {
        a();
        Cursor cursor = this.f55116i;
        if (cursor != null) {
            cursor.close();
        }
        this.f55116i = null;
    }

    @Override // q4.InterfaceC4645c
    public final void s(int i10, byte[] value) {
        Intrinsics.d(value, "value");
        a();
        b(4, i10);
        this.f55111d[i10] = 4;
        this.f55115h[i10] = value;
    }

    @Override // q4.InterfaceC4645c
    public final void t(int i10) {
        a();
        b(5, i10);
        this.f55111d[i10] = 5;
    }
}
