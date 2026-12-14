package de;

import be.C1519a;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.recaptcha.internal.I7;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.C2637g;
import dc.C2914i0;
import fe.C3304a;
import io.sentry.O;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import vi.C5066c;

/* renamed from: de.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC2962m implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42412a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f42413b;

    public /* synthetic */ RunnableC2962m(p pVar, int i10) {
        this.f42412a = i10;
        this.f42413b = pVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Jf.b bVar;
        switch (this.f42412a) {
            case 0:
                p pVar = this.f42413b;
                q qVar = pVar.f42427a;
                int i10 = 11;
                R6.p pVar2 = new R6.p(i10, (Object) qVar.f42443c, qVar.f42441a, qVar.f42442b);
                C2954e c2954e = pVar.f42434h;
                Zd.d c2 = c2954e.c();
                O o3 = c2954e.f42378a;
                H h6 = c2954e.f42380c;
                C5066c c5066c = c2954e.f42382e;
                if (c5066c == null) {
                    throw new RuntimeException("Custom run loops are not supported!");
                }
                ge.b bVar2 = (ge.b) c5066c.f56856b;
                Ag.b bVar3 = new Ag.b(23, h6, bVar2);
                H h10 = c2954e.f42381d;
                if (c5066c == null) {
                    throw new RuntimeException("Custom run loops are not supported!");
                }
                Ag.b bVar4 = new Ag.b(23, h10, bVar2);
                if (c5066c == null) {
                    throw new RuntimeException("Custom run loops are not supported!");
                }
                boolean z5 = c2954e.f42386i;
                String str = c2954e.f42384g;
                FirebaseApp firebaseApp = c2954e.f42388k;
                firebaseApp.a();
                C1519a c1519a = new C1519a(o3, bVar3, bVar4, bVar2, z5, str, firebaseApp.f32992c.f33001b, c2954e.c().f19300a.getApplicationContext().getDir("sslcache", 0).getAbsolutePath());
                c2.getClass();
                be.s sVar = new be.s(c1519a, pVar2, pVar);
                c2.f19302c.addBackgroundStateChangeListener(new Zd.c(sVar));
                pVar.f42429c = sVar;
                c2954e.f42380c.a((ge.b) c2954e.f42382e.f56856b, new C2963n(pVar, 0));
                c2954e.f42381d.a((ge.b) c2954e.f42382e.f56856b, new C2963n(pVar, 1));
                pVar.f42429c.p();
                String str2 = qVar.f42441a;
                if (c2954e.f42386i) {
                    Zd.d dVar = c2954e.m;
                    dVar.getClass();
                    String str3 = c2954e.f42383f;
                    String i11 = j0.f.i(str2, "_", str3);
                    HashSet hashSet = dVar.f19301b;
                    if (hashSet.contains(i11)) {
                        throw new Yd.d(A.B.m("SessionPersistenceKey '", str3, "' has already been used."));
                    }
                    hashSet.add(i11);
                    Zd.f fVar = new Zd.f(dVar.f19300a, c2954e, i11);
                    long j10 = c2954e.f42387j;
                    C3304a c3304a = new C3304a();
                    c3304a.f44676a = j10;
                    C2960k c2960k = new C2960k(18);
                    G6.d dVar2 = new G6.d();
                    dVar2.f5560a = 0L;
                    dVar2.f5561b = fVar;
                    C2914i0 b7 = c2954e.b("Persistence");
                    dVar2.f5563d = b7;
                    dVar2.f5562c = new fe.e(fVar, b7, c2960k);
                    dVar2.f5564e = c3304a;
                    bVar = dVar2;
                } else {
                    bVar = new Jf.b();
                }
                C2111q c2111q = new C2111q(9);
                c2111q.f29522b = le.j.f51404e;
                pVar.f42430d = c2111q;
                pVar.f42431e = new u();
                Object obj = null;
                pVar.f42432f = new C2637g(obj, obj, new ge.i(), 5);
                pVar.m = new F(c2954e, new Jf.b(), new C2963n(pVar, 2));
                pVar.n = new F(c2954e, bVar, new C2963n(pVar, 3));
                C2914i0 c2914i0 = pVar.f42435i;
                List<I> f6 = bVar.f();
                HashMap v10 = im.c.v(pVar.f42428b);
                long j11 = Long.MIN_VALUE;
                for (I i12 : f6) {
                    I7 i72 = new I7(pVar, i12, false);
                    long j12 = i12.f42350a;
                    C2957h c2957h = i12.f42351b;
                    if (j11 >= j12) {
                        throw new IllegalStateException("Write ids were not in order.");
                    }
                    pVar.f42438l = 1 + j12;
                    if (i12.c()) {
                        if (c2914i0.p()) {
                            c2914i0.i(A.B.k(j12, "Restoring overwrite with id "), null, new Object[0]);
                        }
                        j11 = j12;
                        pVar.f42429c.e("p", c2957h.f(), i12.b().e0(true), null, i72);
                        pVar.n.h(i12.f42351b, i12.b(), im.c.L(i12.b(), new K(pVar.n, c2957h), v10), i12.f42350a, false);
                    } else {
                        j11 = j12;
                        if (c2914i0.p()) {
                            c2914i0.i(A.B.k(j11, "Restoring merge with id "), null, new Object[0]);
                        }
                        pVar.f42429c.e("m", c2957h.f(), i12.a().z(), null, i72);
                        C2951b K5 = im.c.K(i12.a(), pVar.n, c2957h, v10);
                        F f10 = pVar.n;
                        boolean z6 = false;
                    }
                }
                le.c cVar = AbstractC2952c.f42373c;
                Boolean bool = Boolean.FALSE;
                pVar.t(cVar, bool);
                pVar.t(AbstractC2952c.f42374d, bool);
                return;
            case 1:
                this.f42413b.f42429c.c("repo_interrupt");
                return;
            default:
                this.f42413b.f42429c.h("repo_interrupt");
                return;
        }
    }
}
