package nc;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.SystemClock;

/* renamed from: nc.K, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4363K extends AbstractC4354B {

    /* renamed from: f, reason: collision with root package name */
    public static final String[] f52360f = {"app_version", "ALTER TABLE messages ADD COLUMN app_version TEXT;", "app_version_int", "ALTER TABLE messages ADD COLUMN app_version_int INTEGER;"};

    /* renamed from: d, reason: collision with root package name */
    public final C4361I f52361d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f52362e;

    public C4363K(C4390i0 c4390i0) {
        super(c4390i0);
        this.f52361d = new C4361I(this, ((C4390i0) this.f50144b).f52668b);
    }

    @Override // nc.AbstractC4354B
    public final boolean E() {
        return false;
    }

    public final void F() {
        int delete;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        B();
        try {
            SQLiteDatabase H4 = H();
            if (H4 == null || (delete = H4.delete("messages", null, null)) <= 0) {
                return;
            }
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52434o.c(Integer.valueOf(delete), "Reset local analytics data. records");
        } catch (SQLiteException e10) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52428g.c(e10, "Error resetting local analytics data. error");
        }
    }

    public final void G() {
        int i10;
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        B();
        if (!this.f52362e && c4390i0.f52668b.getDatabasePath("google_app_measurement_local.db").exists()) {
            int i11 = 5;
            while (i10 < 5) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    try {
                        SQLiteDatabase H4 = H();
                        if (H4 == null) {
                            this.f52362e = true;
                            return;
                        }
                        H4.beginTransaction();
                        H4.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                        H4.setTransactionSuccessful();
                        H4.endTransaction();
                        H4.close();
                        return;
                    } catch (SQLiteException e10) {
                        if (0 != 0) {
                            try {
                                if (sQLiteDatabase.inTransaction()) {
                                    sQLiteDatabase.endTransaction();
                                }
                            } catch (Throwable th2) {
                                if (0 != 0) {
                                    sQLiteDatabase.close();
                                }
                                throw th2;
                            }
                        }
                        S s6 = c4390i0.f52673g;
                        C4390i0.m(s6);
                        s6.f52428g.c(e10, "Error deleting app launch break from local database");
                        this.f52362e = true;
                        if (0 != 0) {
                            sQLiteDatabase.close();
                        }
                    }
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i11);
                    i11 += 20;
                    i10 = 0 == 0 ? i10 + 1 : 0;
                    sQLiteDatabase.close();
                } catch (SQLiteFullException e11) {
                    S s10 = c4390i0.f52673g;
                    C4390i0.m(s10);
                    s10.f52428g.c(e11, "Error deleting app launch break from local database");
                    this.f52362e = true;
                    if (0 == 0) {
                    }
                    sQLiteDatabase.close();
                }
            }
            S s11 = c4390i0.f52673g;
            C4390i0.m(s11);
            s11.f52431j.b("Error deleting app launch break from local database in reasonable time");
        }
    }

    public final SQLiteDatabase H() {
        if (this.f52362e) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.f52361d.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.f52362e = true;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0120 A[Catch: all -> 0x0154, TRY_ENTER, TryCatch #10 {all -> 0x0154, blocks: (B:95:0x0088, B:97:0x008e, B:65:0x00ae, B:67:0x00cf, B:70:0x00d8, B:73:0x00de, B:74:0x00f8, B:42:0x0120, B:44:0x0126, B:45:0x0129, B:33:0x015b, B:21:0x0144), top: B:94:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean I(int r19, byte[] r20) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.C4363K.I(int, byte[]):boolean");
    }
}
