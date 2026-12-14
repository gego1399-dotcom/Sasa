package Ih;

import C2.InterfaceC0220m;
import K2.C0557w;
import K2.M;
import K2.Q;
import K2.S;
import android.database.Cursor;
import android.os.Handler;

/* loaded from: classes4.dex */
public final /* synthetic */ class h implements InterfaceC0220m, rb.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f8122a;

    public /* synthetic */ h(long j10) {
        this.f8122a = j10;
    }

    @Override // rb.f
    public Object apply(Object obj) {
        Cursor cursor = (Cursor) obj;
        cursor.moveToNext();
        return new mb.g(cursor.getLong(0), this.f8122a);
    }

    @Override // C2.InterfaceC0220m
    public void invoke(Object obj) {
        C3.c cVar;
        M m = (M) obj;
        Q q5 = m.f8870b;
        if (m.equals(q5.f8914j) && (cVar = q5.n) != null) {
            S s6 = (S) cVar.f2418a;
            s6.f8934H1 = true;
            final C0557w c0557w = s6.f8938w1;
            Handler handler = c0557w.f9055a;
            if (handler != null) {
                final long j10 = this.f8122a;
                handler.post(new Runnable() { // from class: K2.s
                    @Override // java.lang.Runnable
                    public final void run() {
                        I2.C c2 = C0557w.this.f9056b;
                        String str = C2.P.f2293a;
                        J2.d dVar = c2.f6940a.f7011t;
                        J2.a k10 = dVar.k();
                        dVar.l(k10, 1010, new J2.c(k10, j10));
                    }
                });
            }
        }
    }
}
