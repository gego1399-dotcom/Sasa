package s4;

import android.database.sqlite.SQLiteProgram;
import kotlin.jvm.internal.Intrinsics;
import r4.InterfaceC4698d;

/* renamed from: s4.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C4780h implements InterfaceC4698d {

    /* renamed from: a, reason: collision with root package name */
    public final SQLiteProgram f54773a;

    public C4780h(SQLiteProgram delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f54773a = delegate;
    }

    @Override // r4.InterfaceC4698d
    public final void H() {
        this.f54773a.clearBindings();
    }

    @Override // r4.InterfaceC4698d
    public final void Q(int i10, double d7) {
        this.f54773a.bindDouble(i10, d7);
    }

    @Override // r4.InterfaceC4698d
    public final void Z0(int i10, String value) {
        Intrinsics.d(value, "value");
        this.f54773a.bindString(i10, value);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f54773a.close();
    }

    @Override // r4.InterfaceC4698d
    public final void r(int i10, long j10) {
        this.f54773a.bindLong(i10, j10);
    }

    @Override // r4.InterfaceC4698d
    public final void s(int i10, byte[] value) {
        Intrinsics.d(value, "value");
        this.f54773a.bindBlob(i10, value);
    }

    @Override // r4.InterfaceC4698d
    public final void t(int i10) {
        this.f54773a.bindNull(i10);
    }
}
