package nc;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.internal.measurement.X2;

/* renamed from: nc.I, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4361I extends X2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C4363K f52345a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4361I(C4363K c4363k, Context context) {
        super(context, "google_app_measurement_local.db");
        this.f52345a = c4363k;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final SQLiteDatabase getWritableDatabase() {
        try {
            return super.getWritableDatabase();
        } catch (SQLiteDatabaseLockedException e10) {
            throw e10;
        } catch (SQLiteException unused) {
            C4363K c4363k = this.f52345a;
            C4390i0 c4390i0 = (C4390i0) c4363k.f50144b;
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52428g.b("Opening the local database failed, dropping and recreating it");
            if (!c4390i0.f52668b.getDatabasePath("google_app_measurement_local.db").delete()) {
                S s10 = c4390i0.f52673g;
                C4390i0.m(s10);
                s10.f52428g.c("google_app_measurement_local.db", "Failed to delete corrupted local db file");
            }
            try {
                return super.getWritableDatabase();
            } catch (SQLiteException e11) {
                S s11 = ((C4390i0) c4363k.f50144b).f52673g;
                C4390i0.m(s11);
                s11.f52428g.c(e11, "Failed to open local database. Events will bypass local storage");
                return null;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        S s6 = ((C4390i0) this.f52345a.f50144b).f52673g;
        C4390i0.m(s6);
        AbstractC4418u0.e(s6, sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        S s6 = ((C4390i0) this.f52345a.f50144b).f52673g;
        C4390i0.m(s6);
        AbstractC4418u0.c(s6, sQLiteDatabase, "messages", "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)", "type,entry", C4363K.f52360f);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
