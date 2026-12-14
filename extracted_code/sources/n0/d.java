package N0;

import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.internal.measurement.E4;
import com.google.android.gms.internal.measurement.F4;
import dc.C2883B;
import dc.C2907f;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import nc.C4389i;
import nc.C4390i0;
import nc.C4395k;
import nc.H1;
import nc.S;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public long f10479a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f10480b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f10481c;

    public d(C2883B c2883b, long j10) {
        this.f10481c = c2883b;
        Preconditions.checkNotEmpty("monitoring");
        Preconditions.checkArgument(j10 > 0);
        this.f10480b = "monitoring";
        this.f10479a = j10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    public List a() {
        ArrayList arrayList;
        C4395k c4395k = (C4395k) this.f10481c;
        ArrayList arrayList2 = new ArrayList();
        String str = (String) this.f10480b;
        Cursor cursor = null;
        try {
            try {
                cursor = c4395k.s0().query("raw_events", new String[]{"rowid", "name", "timestamp", "metadata_fingerprint", "data", "realtime", "elapsed_time"}, "app_id = ? and rowid > ?", new String[]{str, String.valueOf(this.f10479a)}, null, null, "rowid", "1000");
                if (cursor.moveToFirst()) {
                    do {
                        long j10 = cursor.getLong(0);
                        long j11 = cursor.getLong(3);
                        boolean z5 = cursor.getLong(5) == 1;
                        long j12 = cursor.getLong(6);
                        byte[] blob = cursor.getBlob(4);
                        if (j10 > this.f10479a) {
                            this.f10479a = j10;
                        }
                        try {
                            E4 e42 = (E4) H1.m0(F4.I(), blob);
                            String string = cursor.getString(1);
                            if (string == null) {
                                string = "";
                            }
                            e42.p(string);
                            long j13 = cursor.getLong(2);
                            e42.c();
                            ((F4) e42.f30299b).P(j13);
                            e42.c();
                            ((F4) e42.f30299b).s(j12);
                            arrayList2.add(new C4389i(j10, j11, z5, (F4) e42.f()));
                        } catch (IOException e10) {
                            S s6 = ((C4390i0) c4395k.f50144b).f52673g;
                            C4390i0.m(s6);
                            s6.f52428g.d(S.J(str), e10, "Data loss. Failed to merge raw event. appId");
                        }
                    } while (cursor.moveToNext());
                } else {
                    arrayList = Collections.EMPTY_LIST;
                }
            } finally {
                if (0 != 0) {
                    cursor.close();
                }
            }
        } catch (SQLiteException e11) {
            S s10 = ((C4390i0) c4395k.f50144b).f52673g;
            C4390i0.m(s10);
            s10.f52428g.d(S.J(str), e11, "Data loss. Error querying raw events batch. appId");
            arrayList = arrayList2;
        }
        return arrayList;
    }

    public void b(String str) {
        if (((C2883B) this.f10481c).f41889c.getLong(String.valueOf((String) this.f10480b).concat(":start"), 0L) == 0) {
            c();
        }
        if (str == null) {
            str = "";
        }
        synchronized (this) {
            try {
                long j10 = ((C2883B) this.f10481c).f41889c.getLong(d(), 0L);
                if (j10 <= 0) {
                    SharedPreferences.Editor edit = ((C2883B) this.f10481c).f41889c.edit();
                    edit.putString(String.valueOf((String) this.f10480b).concat(":value"), str);
                    edit.putLong(d(), 1L);
                    edit.apply();
                    return;
                }
                long j11 = j10 + 1;
                boolean z5 = (UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE) < Long.MAX_VALUE / j11;
                SharedPreferences.Editor edit2 = ((C2883B) this.f10481c).f41889c.edit();
                if (z5) {
                    edit2.putString(String.valueOf((String) this.f10480b).concat(":value"), str);
                }
                edit2.putLong(d(), j11);
                edit2.apply();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void c() {
        C2883B c2883b = (C2883B) this.f10481c;
        long currentTimeMillis = ((Clock) ((C2907f) c2883b.f1059a).f42078c).currentTimeMillis();
        SharedPreferences.Editor edit = c2883b.f41889c.edit();
        edit.remove(d());
        String str = (String) this.f10480b;
        edit.remove(String.valueOf(str).concat(":value"));
        edit.putLong(String.valueOf(str).concat(":start"), currentTimeMillis);
        edit.commit();
    }

    public String d() {
        return String.valueOf((String) this.f10480b).concat(":count");
    }

    public d(C4395k c4395k, String str) {
        this.f10481c = c4395k;
        Preconditions.checkNotEmpty(str);
        this.f10480b = str;
        this.f10479a = -1L;
    }

    public d(C4395k c4395k, String str, long j10) {
        this.f10481c = c4395k;
        Preconditions.checkNotEmpty(str);
        this.f10480b = str;
        this.f10479a = c4395k.Y("select rowid from raw_events where app_id = ? and timestamp < ? order by rowid desc limit 1", new String[]{str, String.valueOf(j10)}, -1L);
    }

    public d() {
        b bVar = b.f10468a;
        this.f10480b = new c();
        this.f10481c = new c();
    }
}
