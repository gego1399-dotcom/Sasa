package nc;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ProcessUtils;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes3.dex */
public final class P implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f52417a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final int f52418b;

    /* renamed from: c, reason: collision with root package name */
    public final String f52419c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f52420d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f52421e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f52422f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f52423g;

    public /* synthetic */ P(String str, U u, int i10, IOException iOException, byte[] bArr, Map map) {
        Preconditions.checkNotNull(u);
        this.f52420d = u;
        this.f52418b = i10;
        this.f52421e = iOException;
        this.f52422f = bArr;
        this.f52419c = str;
        this.f52423g = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f52417a) {
            case 0:
                S s6 = (S) this.f52423g;
                Z z5 = ((C4390i0) s6.f50144b).f52672f;
                C4390i0.k(z5);
                if (!z5.f52767c) {
                    Log.println(6, s6.L(), "Persisted config not initialized. Not logging error/warn");
                    return;
                }
                if (s6.f52425d == 0) {
                    C4380f c4380f = ((C4390i0) s6.f50144b).f52671e;
                    if (c4380f.f52613f == null) {
                        synchronized (c4380f) {
                            try {
                                if (c4380f.f52613f == null) {
                                    C4390i0 c4390i0 = (C4390i0) c4380f.f50144b;
                                    ApplicationInfo applicationInfo = c4390i0.f52668b.getApplicationInfo();
                                    String myProcessName = ProcessUtils.getMyProcessName();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        c4380f.f52613f = Boolean.valueOf(str != null && str.equals(myProcessName));
                                    }
                                    if (c4380f.f52613f == null) {
                                        c4380f.f52613f = Boolean.TRUE;
                                        S s10 = c4390i0.f52673g;
                                        C4390i0.m(s10);
                                        s10.f52428g.b("My process not in the list of running processes");
                                    }
                                }
                            } finally {
                            }
                        }
                    }
                    if (c4380f.f52613f.booleanValue()) {
                        s6.f52425d = 'C';
                    } else {
                        s6.f52425d = 'c';
                    }
                }
                if (s6.f52426e < 0) {
                    ((C4390i0) s6.f50144b).f52671e.H();
                    s6.f52426e = 161000L;
                }
                int i10 = this.f52418b;
                char c2 = s6.f52425d;
                long j10 = s6.f52426e;
                String str2 = this.f52419c;
                Object obj = this.f52420d;
                Object obj2 = this.f52421e;
                Object obj3 = this.f52422f;
                char charAt = "01VDIWEA?".charAt(i10);
                String M8 = S.M(true, str2, obj, obj2, obj3);
                StringBuilder sb2 = new StringBuilder(String.valueOf(charAt).length() + 1 + String.valueOf(c2).length() + String.valueOf(j10).length() + 1 + M8.length());
                sb2.append("2");
                sb2.append(charAt);
                sb2.append(c2);
                sb2.append(j10);
                sb2.append(":");
                sb2.append(M8);
                String sb3 = sb2.toString();
                if (sb3.length() > 1024) {
                    sb3 = str2.substring(0, 1024);
                }
                Q4.d dVar = z5.f52538f;
                if (dVar != null) {
                    String str3 = (String) dVar.f12784d;
                    Z z6 = (Z) dVar.f12785e;
                    z6.B();
                    if (((Z) dVar.f12785e).F().getLong((String) dVar.f12782b, 0L) == 0) {
                        dVar.c();
                    }
                    if (sb3 == null) {
                        sb3 = "";
                    }
                    SharedPreferences F5 = z6.F();
                    String str4 = (String) dVar.f12783c;
                    long j11 = F5.getLong(str4, 0L);
                    if (j11 <= 0) {
                        SharedPreferences.Editor edit = z6.F().edit();
                        edit.putString(str3, sb3);
                        edit.putLong(str4, 1L);
                        edit.apply();
                        return;
                    }
                    K1 k12 = ((C4390i0) z6.f50144b).f52676j;
                    C4390i0.k(k12);
                    long nextLong = k12.z0().nextLong() & Long.MAX_VALUE;
                    long j12 = j11 + 1;
                    long j13 = Long.MAX_VALUE / j12;
                    SharedPreferences.Editor edit2 = z6.F().edit();
                    if (nextLong < j13) {
                        edit2.putString(str3, sb3);
                    }
                    edit2.putLong(str4, j12);
                    edit2.apply();
                    return;
                }
                return;
            default:
                ((U) this.f52420d).b(this.f52419c, this.f52418b, (Throwable) this.f52421e, (byte[]) this.f52422f, (Map) this.f52423g);
                return;
        }
    }

    public P(S s6, int i10, String str, Object obj, Object obj2, Object obj3) {
        this.f52418b = i10;
        this.f52419c = str;
        this.f52420d = obj;
        this.f52421e = obj2;
        this.f52422f = obj3;
        this.f52423g = s6;
    }
}
