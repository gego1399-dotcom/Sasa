package dc;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.internal.identity.C2111q;
import java.util.Collections;

/* renamed from: dc.a0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2897a0 {

    /* renamed from: a, reason: collision with root package name */
    public final C2900b0 f42040a;

    /* renamed from: b, reason: collision with root package name */
    public volatile C2914i0 f42041b;

    /* renamed from: c, reason: collision with root package name */
    public final C2111q f42042c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f42043d;

    /* renamed from: e, reason: collision with root package name */
    public final String f42044e;

    /* renamed from: f, reason: collision with root package name */
    public long f42045f;

    /* renamed from: g, reason: collision with root package name */
    public final Clock f42046g;

    /* renamed from: h, reason: collision with root package name */
    public final int f42047h;

    public C2897a0(Context context, C2111q c2111q) {
        Context applicationContext = context.getApplicationContext();
        this.f42043d = applicationContext;
        this.f42044e = "gtm_urls.db";
        this.f42042c = c2111q;
        this.f42046g = DefaultClock.getInstance();
        this.f42040a = new C2900b0(this, applicationContext);
        this.f42041b = new C2914i0(applicationContext, new C2111q(6, this));
        this.f42045f = 0L;
        this.f42047h = 2000;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x038e, code lost:
    
        if (r0.equals("PUT") != false) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x03cb, code lost:
    
        if (r0.equals("GET") != false) goto L193;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:107:0x04bb A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x045f A[Catch: all -> 0x0493, TRY_LEAVE, TryCatch #26 {all -> 0x0493, blocks: (B:111:0x0459, B:113:0x045f), top: B:110:0x0459 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x049b A[Catch: all -> 0x03ba, TRY_ENTER, TryCatch #10 {all -> 0x03ba, blocks: (B:81:0x0396, B:82:0x03f3, B:87:0x0400, B:109:0x0430, B:124:0x049b, B:125:0x049e, B:132:0x04b5, B:133:0x04b8, B:146:0x03cf, B:147:0x03f0, B:150:0x03c6), top: B:80:0x0396 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0497  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:186:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x01b2 A[Catch: all -> 0x013b, TryCatch #11 {all -> 0x013b, blocks: (B:222:0x00c5, B:225:0x00cc, B:227:0x00d9, B:229:0x00e8, B:232:0x00f3, B:233:0x00f5, B:236:0x0110, B:238:0x0116, B:239:0x0125, B:241:0x012b, B:244:0x0144, B:245:0x0184, B:246:0x0186, B:253:0x014d, B:254:0x016b, B:258:0x01a2, B:260:0x01b2, B:261:0x01bc, B:263:0x01cc, B:268:0x01df, B:275:0x01b7), top: B:216:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:263:0x01cc A[Catch: all -> 0x013b, TryCatch #11 {all -> 0x013b, blocks: (B:222:0x00c5, B:225:0x00cc, B:227:0x00d9, B:229:0x00e8, B:232:0x00f3, B:233:0x00f5, B:236:0x0110, B:238:0x0116, B:239:0x0125, B:241:0x012b, B:244:0x0144, B:245:0x0184, B:246:0x0186, B:253:0x014d, B:254:0x016b, B:258:0x01a2, B:260:0x01b2, B:261:0x01bc, B:263:0x01cc, B:268:0x01df, B:275:0x01b7), top: B:216:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x01b7 A[Catch: all -> 0x013b, TryCatch #11 {all -> 0x013b, blocks: (B:222:0x00c5, B:225:0x00cc, B:227:0x00d9, B:229:0x00e8, B:232:0x00f3, B:233:0x00f5, B:236:0x0110, B:238:0x0116, B:239:0x0125, B:241:0x012b, B:244:0x0144, B:245:0x0184, B:246:0x0186, B:253:0x014d, B:254:0x016b, B:258:0x01a2, B:260:0x01b2, B:261:0x01bc, B:263:0x01cc, B:268:0x01df, B:275:0x01b7), top: B:216:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x021d A[Catch: all -> 0x0089, TryCatch #19 {all -> 0x0089, blocks: (B:291:0x006e, B:298:0x020d, B:300:0x021d, B:301:0x0227, B:304:0x0222), top: B:204:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x022c A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0222 A[Catch: all -> 0x0089, TryCatch #19 {all -> 0x0089, blocks: (B:291:0x006e, B:298:0x020d, B:300:0x021d, B:301:0x0227, B:304:0x0222), top: B:204:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x04a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 1416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2897a0.a():void");
    }

    public final void b(String[] strArr) {
        SQLiteDatabase c2;
        if (strArr == null || strArr.length == 0 || (c2 = c("Error opening database for deleteHits.")) == null) {
            return;
        }
        try {
            c2.delete("gtm_hits", A.B.m("HIT_ID in (", TextUtils.join(",", Collections.nCopies(strArr.length, "?")), ")"), strArr);
            C2111q c2111q = this.f42042c;
            boolean z5 = d() == 0;
            C2910g0 c2910g0 = (C2910g0) c2111q.f29522b;
            c2910g0.c(z5, c2910g0.f42104g);
        } catch (SQLiteException e10) {
            String valueOf = String.valueOf(e10.getMessage());
            AbstractC2931r0.s(valueOf.length() != 0 ? "Error deleting hits: ".concat(valueOf) : new String("Error deleting hits: "));
        }
    }

    public final SQLiteDatabase c(String str) {
        try {
            return this.f42040a.getWritableDatabase();
        } catch (SQLiteException e10) {
            AbstractC2931r0.w(str, e10);
            if (CrashUtils.addDynamiteErrorToDropBox(this.f42043d, e10)) {
                AbstractC2931r0.c(2);
                return null;
            }
            AbstractC2931r0.c(2);
            return null;
        }
    }

    public final int d() {
        SQLiteDatabase c2 = c("Error opening database for getNumRecords.");
        if (c2 != null) {
            Cursor cursor = null;
            try {
                try {
                    cursor = c2.rawQuery("gtm_hits".length() != 0 ? "SELECT COUNT(*) from ".concat("gtm_hits") : new String("SELECT COUNT(*) from "), null);
                    int i10 = cursor.moveToFirst() ? (int) cursor.getLong(0) : 0;
                    cursor.close();
                    return i10;
                } catch (SQLiteException e10) {
                    String valueOf = String.valueOf(e10.getMessage());
                    AbstractC2931r0.s(valueOf.length() != 0 ? "Error getting numStoredRecords: ".concat(valueOf) : new String("Error getting numStoredRecords: "));
                    if (cursor != null) {
                        cursor.close();
                    }
                }
            } catch (Throwable th2) {
                if (cursor != null) {
                    cursor.close();
                }
                throw th2;
            }
        }
        return 0;
    }
}
