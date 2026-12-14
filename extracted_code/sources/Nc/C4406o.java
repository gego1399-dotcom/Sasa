package nc;

import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzbf;
import java.util.Iterator;

/* renamed from: nc.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4406o {

    /* renamed from: a, reason: collision with root package name */
    public final String f52760a;

    /* renamed from: b, reason: collision with root package name */
    public final String f52761b;

    /* renamed from: c, reason: collision with root package name */
    public final String f52762c;

    /* renamed from: d, reason: collision with root package name */
    public final long f52763d;

    /* renamed from: e, reason: collision with root package name */
    public final long f52764e;

    /* renamed from: f, reason: collision with root package name */
    public final long f52765f;

    /* renamed from: g, reason: collision with root package name */
    public final zzbf f52766g;

    public C4406o(C4390i0 c4390i0, String str, String str2, String str3, long j10, long j11, long j12, Bundle bundle) {
        zzbf zzbfVar;
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        this.f52760a = str2;
        this.f52761b = str3;
        this.f52762c = true == TextUtils.isEmpty(str) ? null : str;
        this.f52763d = j10;
        this.f52764e = j11;
        this.f52765f = j12;
        if (j12 != 0 && j12 > j10) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52431j.c(S.J(str2), "Event created with reverse previous/current timestamps. appId");
        }
        if (bundle == null || bundle.isEmpty()) {
            zzbfVar = new zzbf(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    S s10 = c4390i0.f52673g;
                    C4390i0.m(s10);
                    s10.f52428g.b("Param name can't be null");
                    it.remove();
                } else {
                    K1 k12 = c4390i0.f52676j;
                    C4390i0.k(k12);
                    Object K5 = k12.K(bundle2.get(next), next);
                    if (K5 == null) {
                        S s11 = c4390i0.f52673g;
                        C4390i0.m(s11);
                        s11.f52431j.c(c4390i0.f52677k.b(next), "Param value can't be null");
                        it.remove();
                    } else {
                        K1 k13 = c4390i0.f52676j;
                        C4390i0.k(k13);
                        k13.S(next, bundle2, K5);
                    }
                }
            }
            zzbfVar = new zzbf(bundle2);
        }
        this.f52766g = zzbfVar;
    }

    public final C4406o a(C4390i0 c4390i0, long j10) {
        return new C4406o(c4390i0, this.f52762c, this.f52760a, this.f52761b, this.f52763d, this.f52764e, j10, this.f52766g);
    }

    public final String toString() {
        String zzbfVar = this.f52766g.toString();
        String str = this.f52760a;
        int length = String.valueOf(str).length();
        String str2 = this.f52761b;
        StringBuilder sb2 = new StringBuilder(length + 22 + String.valueOf(str2).length() + 10 + zzbfVar.length() + 1);
        A.B.z(sb2, "Event{appId='", str, "', name='", str2);
        return Rh.C.u(sb2, "', params=", zzbfVar, "}");
    }

    public C4406o(C4390i0 c4390i0, String str, String str2, String str3, long j10, long j11, long j12, zzbf zzbfVar) {
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzbfVar);
        this.f52760a = str2;
        this.f52761b = str3;
        this.f52762c = true == TextUtils.isEmpty(str) ? null : str;
        this.f52763d = j10;
        this.f52764e = j11;
        this.f52765f = j12;
        if (j12 != 0 && j12 > j10) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52431j.d(S.J(str2), S.J(str3), "Event created with reverse previous/current timestamps. appId, name");
        }
        this.f52766g = zzbfVar;
    }
}
