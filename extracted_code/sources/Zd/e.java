package Zd;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.google.android.recaptcha.internal.AbstractC2550t6;
import com.google.android.recaptcha.internal.C2564v2;
import com.google.android.recaptcha.internal.EnumC2456j1;
import ge.k;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;

/* loaded from: classes3.dex */
public final class e extends SQLiteOpenHelper {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19303a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i10, int i11) {
        super(context, str, cursorFactory, i10);
        this.f19303a = i11;
    }

    private final void a(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        switch (this.f19303a) {
            case 0:
                sQLiteDatabase.execSQL("CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);");
                sQLiteDatabase.execSQL("CREATE TABLE writes (id INTEGER, path TEXT, type TEXT, part INTEGER, node BLOB, UNIQUE (id, part));");
                sQLiteDatabase.execSQL("CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);");
                sQLiteDatabase.execSQL("CREATE TABLE trackedKeys (id INTEGER, key TEXT);");
                break;
            default:
                ArrayList n02 = ArraysKt.n0(EnumC2456j1.values());
                CollectionsKt.l0(n02);
                CollectionsKt.n0(n02);
                Collections.shuffle(n02);
                String T7 = CollectionsKt.T(n02, ", ", null, null, C2564v2.f32689b, 30);
                StringBuilder sb2 = new StringBuilder(String.valueOf(T7).length() + 38);
                sb2.append("CREATE TABLE IF NOT EXISTS tbl64158 (");
                sb2.append(T7);
                sb2.append(")");
                sQLiteDatabase.execSQL(sb2.toString());
                String e10 = AbstractC2550t6.e(EnumC2456j1.MEC_ACTION);
                StringBuilder sb3 = new StringBuilder(e10.length() + 52);
                sb3.append("CREATE INDEX IF NOT EXISTS idx_action ON tbl64158(");
                sb3.append(e10);
                sb3.append(");");
                sQLiteDatabase.execSQL(sb3.toString());
                break;
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
        switch (this.f19303a) {
            case 0:
                k.b("Why is onUpgrade() called with a different version?", i11 == 2);
                if (i10 > 1) {
                    throw new AssertionError(j0.f.f(i11, "We don't handle upgrading to "));
                }
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat("serverCache"));
                sQLiteDatabase.execSQL("CREATE TABLE serverCache (path TEXT PRIMARY KEY, value BLOB);");
                sQLiteDatabase.execSQL("DROP TABLE IF EXISTS ".concat("complete"));
                sQLiteDatabase.execSQL("CREATE TABLE trackedKeys (id INTEGER, key TEXT);");
                sQLiteDatabase.execSQL("CREATE TABLE trackedQueries (id INTEGER PRIMARY KEY, path TEXT, queryParams TEXT, lastUse INTEGER, complete INTEGER, active INTEGER);");
                return;
            default:
                return;
        }
    }
}
