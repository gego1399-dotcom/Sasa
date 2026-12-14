package V2;

import C2.P;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.StreamKey;
import androidx.media3.exoplayer.offline.DownloadRequest;
import com.huawei.hms.flutter.map.constants.Param;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import z2.E;

/* renamed from: V2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0969a {

    /* renamed from: d, reason: collision with root package name */
    public static final String f16443d = g(3, 4);

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f16444e = {User.JsonKeys.ID, "mime_type", Param.URI, "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded", "key_set_id"};

    /* renamed from: a, reason: collision with root package name */
    public final E2.b f16445a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f16446b = new Object();

    /* renamed from: c, reason: collision with root package name */
    public boolean f16447c;

    public C0969a(E2.b bVar) {
        this.f16445a = bVar;
    }

    public static ArrayList a(String str) {
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            String str2 = P.f2293a;
            for (String str3 : str.split(",", -1)) {
                String[] split = str3.split("\\.", -1);
                P4.y.x(split.length == 3);
                arrayList.add(new StreamKey(Integer.parseInt(split[0]), Integer.parseInt(split[1]), Integer.parseInt(split[2])));
            }
        }
        return arrayList;
    }

    public static C0970b e(Cursor cursor) {
        byte[] blob = cursor.getBlob(14);
        String string = cursor.getString(0);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        Uri parse = Uri.parse(string2);
        String p10 = E.p(cursor.getString(1));
        ArrayList a2 = a(cursor.getString(3));
        if (blob.length <= 0) {
            blob = null;
        }
        DownloadRequest downloadRequest = new DownloadRequest(string, parse, p10, a2, blob, cursor.getString(4), cursor.getBlob(5), null, null);
        o oVar = new o();
        oVar.f16517a = cursor.getLong(13);
        oVar.f16518b = cursor.getFloat(12);
        int i10 = cursor.getInt(6);
        return new C0970b(downloadRequest, i10, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i10 == 4 ? cursor.getInt(11) : 0, oVar);
    }

    public static C0970b f(Cursor cursor) {
        String string = cursor.getString(0);
        string.getClass();
        String string2 = cursor.getString(2);
        string2.getClass();
        Uri parse = Uri.parse(string2);
        String string3 = cursor.getString(1);
        DownloadRequest downloadRequest = new DownloadRequest(string, parse, E.p(Param.DASH.equals(string3) ? "application/dash+xml" : "hls".equals(string3) ? "application/x-mpegURL" : "ss".equals(string3) ? "application/vnd.ms-sstr+xml" : "video/x-unknown"), a(cursor.getString(3)), null, cursor.getString(4), cursor.getBlob(5), null, null);
        o oVar = new o();
        oVar.f16517a = cursor.getLong(13);
        oVar.f16518b = cursor.getFloat(12);
        int i10 = cursor.getInt(6);
        return new C0970b(downloadRequest, i10, cursor.getLong(7), cursor.getLong(8), cursor.getLong(9), cursor.getInt(10), i10 == 4 ? cursor.getInt(11) : 0, oVar);
    }

    public static String g(int... iArr) {
        if (iArr.length == 0) {
            return "1";
        }
        StringBuilder sb2 = new StringBuilder("state IN (");
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (i10 > 0) {
                sb2.append(',');
            }
            sb2.append(iArr[i10]);
        }
        sb2.append(')');
        return sb2.toString();
    }

    public static ArrayList h(SQLiteDatabase sQLiteDatabase) {
        ArrayList arrayList = new ArrayList();
        if (!P.c0(sQLiteDatabase, "ExoPlayerDownloads")) {
            return arrayList;
        }
        Cursor query = sQLiteDatabase.query("ExoPlayerDownloads", new String[]{User.JsonKeys.ID, "title", Param.URI, "stream_keys", "custom_cache_key", "data", "state", "start_time_ms", "update_time_ms", "content_length", "stop_reason", "failure_reason", "percent_downloaded", "bytes_downloaded"}, null, null, null, null, null);
        while (query.moveToNext()) {
            try {
                arrayList.add(f(query));
            } finally {
            }
        }
        query.close();
        return arrayList;
    }

    public final void b() {
        synchronized (this.f16446b) {
            if (this.f16447c) {
                return;
            }
            try {
                int a2 = E2.d.a(this.f16445a.getReadableDatabase(), 0, "");
                if (a2 != 3) {
                    SQLiteDatabase writableDatabase = this.f16445a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        E2.d.b(writableDatabase, 0, "", 3);
                        ArrayList h6 = a2 == 2 ? h(writableDatabase) : new ArrayList();
                        writableDatabase.execSQL("DROP TABLE IF EXISTS ExoPlayerDownloads");
                        writableDatabase.execSQL("CREATE TABLE ExoPlayerDownloads (id TEXT PRIMARY KEY NOT NULL,mime_type TEXT,uri TEXT NOT NULL,stream_keys TEXT NOT NULL,custom_cache_key TEXT,data BLOB NOT NULL,state INTEGER NOT NULL,start_time_ms INTEGER NOT NULL,update_time_ms INTEGER NOT NULL,content_length INTEGER NOT NULL,stop_reason INTEGER NOT NULL,failure_reason INTEGER NOT NULL,percent_downloaded REAL NOT NULL,bytes_downloaded INTEGER NOT NULL,key_set_id BLOB NOT NULL)");
                        Iterator it = h6.iterator();
                        while (it.hasNext()) {
                            j((C0970b) it.next(), writableDatabase);
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th2) {
                        writableDatabase.endTransaction();
                        throw th2;
                    }
                }
                this.f16447c = true;
            } catch (SQLException e10) {
                throw new E2.a(e10);
            }
        }
    }

    public final Cursor c(String str, String[] strArr) {
        try {
            return this.f16445a.getReadableDatabase().query("ExoPlayerDownloads", f16444e, str, strArr, null, null, "start_time_ms ASC");
        } catch (SQLiteException e10) {
            throw new E2.a(e10);
        }
    }

    public final C0970b d(String str) {
        b();
        try {
            Cursor c2 = c("id = ?", new String[]{str});
            try {
                if (c2.getCount() == 0) {
                    c2.close();
                    return null;
                }
                c2.moveToNext();
                C0970b e10 = e(c2);
                c2.close();
                return e10;
            } finally {
            }
        } catch (SQLiteException e11) {
            throw new E2.a(e11);
        }
    }

    public final void i(C0970b c0970b) {
        b();
        try {
            j(c0970b, this.f16445a.getWritableDatabase());
        } catch (SQLiteException e10) {
            throw new E2.a(e10);
        }
    }

    public final void j(C0970b c0970b, SQLiteDatabase sQLiteDatabase) {
        byte[] bArr = c0970b.f16448a.f21845e;
        if (bArr == null) {
            bArr = P.f2294b;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(User.JsonKeys.ID, c0970b.f16448a.f21841a);
        contentValues.put("mime_type", c0970b.f16448a.f21843c);
        contentValues.put(Param.URI, c0970b.f16448a.f21842b.toString());
        List list = c0970b.f16448a.f21844d;
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < list.size(); i10++) {
            StreamKey streamKey = (StreamKey) list.get(i10);
            sb2.append(streamKey.f21778a);
            sb2.append('.');
            sb2.append(streamKey.f21779b);
            sb2.append('.');
            sb2.append(streamKey.f21780c);
            sb2.append(',');
        }
        if (sb2.length() > 0) {
            sb2.setLength(sb2.length() - 1);
        }
        contentValues.put("stream_keys", sb2.toString());
        contentValues.put("custom_cache_key", c0970b.f16448a.f21846f);
        contentValues.put("data", c0970b.f16448a.f21847g);
        contentValues.put("state", Integer.valueOf(c0970b.f16449b));
        contentValues.put("start_time_ms", Long.valueOf(c0970b.f16450c));
        contentValues.put("update_time_ms", Long.valueOf(c0970b.f16451d));
        contentValues.put("content_length", Long.valueOf(c0970b.f16452e));
        contentValues.put("stop_reason", Integer.valueOf(c0970b.f16453f));
        contentValues.put("failure_reason", Integer.valueOf(c0970b.f16454g));
        contentValues.put("percent_downloaded", Float.valueOf(c0970b.f16455h.f16518b));
        contentValues.put("bytes_downloaded", Long.valueOf(c0970b.f16455h.f16517a));
        contentValues.put("key_set_id", bArr);
        sQLiteDatabase.replaceOrThrow("ExoPlayerDownloads", null, contentValues);
    }

    public final void k() {
        b();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 0);
            this.f16445a.getWritableDatabase().update("ExoPlayerDownloads", contentValues, "state = 2", null);
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }

    public final void l() {
        b();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("state", (Integer) 5);
            contentValues.put("failure_reason", (Integer) 0);
            this.f16445a.getWritableDatabase().update("ExoPlayerDownloads", contentValues, null, null);
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }

    public final void m(int i10, String str) {
        b();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("stop_reason", Integer.valueOf(i10));
            this.f16445a.getWritableDatabase().update("ExoPlayerDownloads", contentValues, f16443d + " AND id = ?", new String[]{str});
        } catch (SQLException e10) {
            throw new E2.a(e10);
        }
    }
}
