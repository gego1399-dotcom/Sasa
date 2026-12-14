package de;

import dc.C2912h0;
import dc.C2914i0;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: de.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2963n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42414a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f42415b;

    public /* synthetic */ C2963n(p pVar, int i10) {
        this.f42414a = i10;
        this.f42415b = pVar;
    }

    private final void c(ie.g gVar) {
    }

    public void a(ie.g gVar, G g8, M m, M m6) {
        switch (this.f42414a) {
            case 2:
                this.f42415b.q(new RunnableC2961l(this, gVar, m6));
                break;
            default:
                be.s sVar = this.f42415b.f42429c;
                ArrayList f6 = gVar.f47157a.f();
                HashMap b7 = gVar.f47158b.b();
                Long valueOf = g8 != null ? Long.valueOf(g8.f42349a) : null;
                C2912h0 c2912h0 = new C2912h0(2, this, m6);
                HashMap hashMap = sVar.f23066p;
                be.r rVar = new be.r(f6, b7);
                C2914i0 c2914i0 = sVar.f23074y;
                if (c2914i0.p()) {
                    c2914i0.i("Listening on " + rVar, null, new Object[0]);
                }
                kotlin.jvm.internal.j.O(!hashMap.containsKey(rVar), "listen() called twice for same QuerySpec.", new Object[0]);
                if (c2914i0.p()) {
                    c2914i0.i("Adding listen query: " + rVar, null, new Object[0]);
                }
                be.p pVar = new be.p(c2912h0, rVar, valueOf, m);
                hashMap.put(rVar, pVar);
                if (sVar.a()) {
                    sVar.l(pVar);
                }
                sVar.b();
                break;
        }
    }

    public void b(ie.g gVar) {
        switch (this.f42414a) {
            case 2:
                break;
            default:
                be.s sVar = this.f42415b.f42429c;
                ArrayList f6 = gVar.f47157a.f();
                HashMap b7 = gVar.f47158b.b();
                sVar.getClass();
                be.r rVar = new be.r(f6, b7);
                C2914i0 c2914i0 = sVar.f23074y;
                if (c2914i0.p()) {
                    c2914i0.i("unlistening on " + rVar, null, new Object[0]);
                }
                be.p f10 = sVar.f(rVar);
                if (f10 != null) {
                    be.r rVar2 = f10.f23036b;
                    if (sVar.a()) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("p", kotlin.jvm.internal.j.b0(rVar2.f23043a));
                        Long l10 = f10.f23038d;
                        if (l10 != null) {
                            hashMap.put("q", rVar2.f23044b);
                            hashMap.put("t", l10);
                        }
                        sVar.o("n", false, hashMap, null);
                    }
                }
                sVar.b();
                break;
        }
    }
}
