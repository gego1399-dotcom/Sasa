package nh;

import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;

/* loaded from: classes4.dex */
public final class o implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f53094a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f53095b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ io.flutter.plugin.common.a f53096c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f53097d;

    public o(p pVar, e eVar, String str, io.flutter.plugin.common.a aVar) {
        this.f53097d = pVar;
        this.f53094a = eVar;
        this.f53095b = str;
        this.f53096c = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (p.f53101f) {
            e eVar = this.f53094a;
            if (eVar != null) {
                p.a(this.f53097d, eVar);
            }
            try {
                SQLiteDatabase.deleteDatabase(new File(this.f53095b));
            } catch (Exception e10) {
                Log.e("Sqflite", "error " + e10 + " while closing database " + p.f53106k);
            }
        }
        this.f53096c.success(null);
    }
}
