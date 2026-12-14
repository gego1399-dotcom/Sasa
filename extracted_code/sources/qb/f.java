package qb;

import A.B;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import be.C1521c;
import com.huawei.hms.flutter.map.constants.Param;
import jb.i;
import rb.h;
import sb.InterfaceC4798b;

/* loaded from: classes3.dex */
public final /* synthetic */ class f implements InterfaceC4798b, rb.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f54374a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f54375b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f54376c;

    public /* synthetic */ f(long j10, Object obj, Object obj2) {
        this.f54375b = obj;
        this.f54376c = obj2;
        this.f54374a = j10;
    }

    @Override // sb.InterfaceC4798b
    public Object A() {
        Wd.d dVar = (Wd.d) this.f54375b;
        i iVar = (i) this.f54376c;
        rb.d dVar2 = (rb.d) dVar.f17988c;
        long a2 = ((tb.a) dVar.f17992g).a() + this.f54374a;
        h hVar = (h) dVar2;
        hVar.getClass();
        hVar.c(new C1521c(a2, iVar));
        return null;
    }

    @Override // rb.f
    public Object apply(Object obj) {
        String str = (String) this.f54375b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        int i10 = ((mb.c) this.f54376c).f51764a;
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT 1 FROM log_event_dropped WHERE log_source = ? AND reason = ?", new String[]{str, Integer.toString(i10)});
        try {
            boolean z5 = rawQuery.getCount() > 0;
            rawQuery.close();
            long j10 = this.f54374a;
            if (z5) {
                sQLiteDatabase.execSQL(B.l("UPDATE log_event_dropped SET events_dropped_count = events_dropped_count + ", j10, " WHERE log_source = ? AND reason = ?"), new String[]{str, Integer.toString(i10)});
                return null;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("log_source", str);
            contentValues.put(Param.REASON, Integer.valueOf(i10));
            contentValues.put("events_dropped_count", Long.valueOf(j10));
            sQLiteDatabase.insert("log_event_dropped", null, contentValues);
            return null;
        } catch (Throwable th2) {
            rawQuery.close();
            throw th2;
        }
    }
}
