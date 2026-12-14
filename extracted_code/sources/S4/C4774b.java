package s4;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.os.CancellationSignal;
import android.text.TextUtils;
import dc.C2912h0;
import java.lang.reflect.Method;
import kotlin.LazyKt;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import pi.AbstractC4599j;
import r4.InterfaceC4695a;
import r4.InterfaceC4699e;

/* renamed from: s4.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4774b implements InterfaceC4695a {

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f54743b = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f54744c = new String[0];

    /* renamed from: d, reason: collision with root package name */
    public static final Object f54745d;

    /* renamed from: e, reason: collision with root package name */
    public static final Object f54746e;

    /* renamed from: a, reason: collision with root package name */
    public final SQLiteDatabase f54747a;

    static {
        j jVar = j.f50883a;
        f54745d = LazyKt.a(jVar, new com.deliveryhero.perseus.di.a(26));
        f54746e = LazyKt.a(jVar, new com.deliveryhero.perseus.di.a(27));
    }

    public C4774b(SQLiteDatabase delegate) {
        Intrinsics.d(delegate, "delegate");
        this.f54747a = delegate;
    }

    @Override // r4.InterfaceC4695a
    public final Cursor D1(InterfaceC4699e interfaceC4699e) {
        Cursor rawQueryWithFactory = this.f54747a.rawQueryWithFactory(new nh.c(1, new eh.h(1, interfaceC4699e)), interfaceC4699e.e(), f54744c, null);
        Intrinsics.c(rawQueryWithFactory, "rawQueryWithFactory(...)");
        return rawQueryWithFactory;
    }

    @Override // r4.InterfaceC4695a
    public final Cursor F1(String query) {
        Intrinsics.d(query, "query");
        return D1(new C2912h0(query, 22));
    }

    @Override // r4.InterfaceC4695a
    public final boolean G() {
        return this.f54747a.inTransaction();
    }

    @Override // r4.InterfaceC4695a
    public final void I() {
        this.f54747a.beginTransaction();
    }

    @Override // r4.InterfaceC4695a
    public final void K() {
        this.f54747a.disableWriteAheadLogging();
    }

    @Override // r4.InterfaceC4695a
    public final void L(String sql) {
        Intrinsics.d(sql, "sql");
        this.f54747a.execSQL(sql);
    }

    @Override // r4.InterfaceC4695a
    public final boolean a2() {
        return this.f54747a.isWriteAheadLoggingEnabled();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f54747a.close();
    }

    @Override // r4.InterfaceC4695a
    public final boolean d0() {
        return this.f54747a.enableWriteAheadLogging();
    }

    @Override // r4.InterfaceC4695a
    public final r4.f d1(String sql) {
        Intrinsics.d(sql, "sql");
        SQLiteStatement compileStatement = this.f54747a.compileStatement(sql);
        Intrinsics.c(compileStatement, "compileStatement(...)");
        return new C4781i(compileStatement);
    }

    @Override // r4.InterfaceC4695a
    public final Cursor e1(final InterfaceC4699e interfaceC4699e, CancellationSignal cancellationSignal) {
        SQLiteDatabase.CursorFactory cursorFactory = new SQLiteDatabase.CursorFactory() { // from class: s4.a
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                Intrinsics.checkNotNull(sQLiteQuery);
                InterfaceC4699e.this.c(new C4780h(sQLiteQuery));
                return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
            }
        };
        String e10 = interfaceC4699e.e();
        Intrinsics.checkNotNull(cancellationSignal);
        Cursor rawQueryWithFactory = this.f54747a.rawQueryWithFactory(cursorFactory, e10, f54744c, null, cancellationSignal);
        Intrinsics.c(rawQueryWithFactory, "rawQueryWithFactory(...)");
        return rawQueryWithFactory;
    }

    @Override // r4.InterfaceC4695a
    public final void f0() {
        this.f54747a.setTransactionSuccessful();
    }

    @Override // r4.InterfaceC4695a
    public final void h0() {
        this.f54747a.beginTransactionNonExclusive();
    }

    @Override // r4.InterfaceC4695a
    public final boolean isOpen() {
        return this.f54747a.isOpen();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // r4.InterfaceC4695a
    public final void m1() {
        ?? r12 = f54746e;
        if (((Method) r12.getValue()) != null) {
            ?? r22 = f54745d;
            if (((Method) r22.getValue()) != null) {
                Method method = (Method) r12.getValue();
                Intrinsics.checkNotNull(method);
                Method method2 = (Method) r22.getValue();
                Intrinsics.checkNotNull(method2);
                Object invoke = method2.invoke(this.f54747a, null);
                if (invoke == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                method.invoke(invoke, 0, null, 0, null);
                return;
            }
        }
        I();
    }

    @Override // r4.InterfaceC4695a
    public final int m2(ContentValues contentValues, Object[] objArr) {
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb2 = new StringBuilder("UPDATE ");
        sb2.append(f54743b[3]);
        sb2.append("WorkSpec SET ");
        int i10 = 0;
        for (String str : contentValues.keySet()) {
            sb2.append(i10 > 0 ? "," : "");
            sb2.append(str);
            objArr2[i10] = contentValues.get(str);
            sb2.append("=?");
            i10++;
        }
        for (int i11 = size; i11 < length; i11++) {
            objArr2[i11] = objArr[i11 - size];
        }
        if (!TextUtils.isEmpty("last_enqueue_time = 0 AND interval_duration <> 0 ")) {
            sb2.append(" WHERE last_enqueue_time = 0 AND interval_duration <> 0 ");
        }
        r4.f d12 = d1(sb2.toString());
        AbstractC4599j.b(d12, objArr2);
        return ((C4781i) d12).f54774b.executeUpdateDelete();
    }

    @Override // r4.InterfaceC4695a
    public final void r0() {
        this.f54747a.endTransaction();
    }

    @Override // r4.InterfaceC4695a
    public final void x1(Object[] objArr) {
        this.f54747a.execSQL("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", objArr);
    }
}
