package de;

import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
public final class x implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42458a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f42459b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2957h f42460c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ F f42461d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f42462e;

    public /* synthetic */ x(F f6, G g8, C2957h c2957h, Object obj, int i10) {
        this.f42458a = i10;
        this.f42461d = f6;
        this.f42459b = g8;
        this.f42460c = c2957h;
        this.f42462e = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f42458a) {
            case 0:
                G g8 = this.f42459b;
                F f6 = this.f42461d;
                ie.g gVar = (ie.g) f6.f42342c.get(g8);
                if (gVar == null) {
                    break;
                } else {
                    C2957h c2957h = gVar.f47157a;
                    C2957h c2957h2 = this.f42460c;
                    C2957h z5 = C2957h.z(c2957h, c2957h2);
                    C2951b w6 = C2951b.w((HashMap) this.f42462e);
                    f6.f42346g.m(c2957h2, w6);
                    break;
                }
            default:
                le.r rVar = (le.r) this.f42462e;
                G g9 = this.f42459b;
                F f10 = this.f42461d;
                ie.g gVar2 = (ie.g) f10.f42342c.get(g9);
                if (gVar2 == null) {
                    break;
                } else {
                    C2957h c2957h3 = gVar2.f47157a;
                    C2957h c2957h4 = this.f42460c;
                    C2957h z6 = C2957h.z(c2957h3, c2957h4);
                    f10.f42346g.r(z6.isEmpty() ? gVar2 : ie.g.a(c2957h4), rVar);
                    break;
                }
        }
        return Collections.EMPTY_LIST;
    }
}
