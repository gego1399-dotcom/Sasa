package de;

import com.google.android.gms.internal.identity.C2111q;

/* renamed from: de.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC2961l implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42408a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42409b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42410c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f42411d;

    public /* synthetic */ RunnableC2961l(Object obj, Yd.c cVar, Yd.b bVar, int i10) {
        this.f42408a = i10;
        this.f42411d = obj;
        this.f42409b = cVar;
        this.f42410c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42408a) {
            case 0:
                ((ai.l) this.f42411d).b((Yd.c) this.f42409b, false, (Yd.b) this.f42410c);
                break;
            case 1:
                ((o) this.f42411d).f42417b.b((Yd.c) this.f42409b, false, (Yd.b) this.f42410c);
                break;
            default:
                p pVar = ((C2963n) this.f42410c).f42415b;
                C2111q c2111q = pVar.f42430d;
                C2957h c2957h = ((ie.g) this.f42411d).f47157a;
                le.r p02 = ((le.r) c2111q.f29522b).p0(c2957h);
                if (!p02.isEmpty()) {
                    pVar.m(pVar.m.g(c2957h, p02));
                    ((M) this.f42409b).c(null);
                    break;
                }
                break;
        }
    }

    public RunnableC2961l(C2963n c2963n, ie.g gVar, M m) {
        this.f42408a = 2;
        this.f42410c = c2963n;
        this.f42411d = gVar;
        this.f42409b = m;
    }
}
