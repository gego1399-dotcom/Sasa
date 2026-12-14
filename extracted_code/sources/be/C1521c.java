package be;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.tasks.OnFailureListener;
import com.huawei.hms.push.constant.RemoteMessageConst;
import dc.C2914i0;
import ub.AbstractC4917a;

/* renamed from: be.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1521c implements OnFailureListener, rb.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f23001a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f23002b;

    public /* synthetic */ C1521c(long j10, jb.i iVar) {
        this.f23001a = j10;
        this.f23002b = iVar;
    }

    @Override // rb.f
    public Object apply(Object obj) {
        jb.i iVar = (jb.i) this.f23002b;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        ContentValues contentValues = new ContentValues();
        contentValues.put("next_request_ms", Long.valueOf(this.f23001a));
        String str = iVar.f49997a;
        gb.d dVar = iVar.f49999c;
        if (sQLiteDatabase.update("transport_contexts", contentValues, "backend_name = ? and priority = ?", new String[]{str, String.valueOf(AbstractC4917a.a(dVar))}) < 1) {
            contentValues.put("backend_name", str);
            contentValues.put(RemoteMessageConst.Notification.PRIORITY, Integer.valueOf(AbstractC4917a.a(dVar)));
            sQLiteDatabase.insert("transport_contexts", null, contentValues);
        }
        return null;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        s sVar = (s) this.f23002b;
        C2914i0 c2914i0 = sVar.f23074y;
        if (this.f23001a != sVar.f23047B) {
            c2914i0.i("Ignoring getToken error, because this was not the latest attempt.", null, new Object[0]);
            return;
        }
        sVar.f23060h = m.f23022a;
        c2914i0.i("Error fetching token: " + exc, null, new Object[0]);
        sVar.p();
    }

    public /* synthetic */ C1521c(s sVar, long j10) {
        this.f23002b = sVar;
        this.f23001a = j10;
    }
}
