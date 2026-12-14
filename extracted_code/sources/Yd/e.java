package Yd;

import de.C2957h;
import de.p;
import le.r;

/* loaded from: classes3.dex */
public final class e implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18723a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f18724b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ge.e f18725c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f18726d;

    public /* synthetic */ e(f fVar, r rVar, ge.e eVar, int i10) {
        this.f18723a = i10;
        this.f18726d = fVar;
        this.f18724b = rVar;
        this.f18725c = eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f18723a) {
            case 0:
                f fVar = this.f18726d;
                ((p) fVar.f655b).s((C2957h) fVar.f656c, this.f18724b, (ge.j) this.f18725c.f45324b);
                break;
            default:
                f fVar2 = this.f18726d;
                ((p) fVar2.f655b).s(((C2957h) fVar2.f656c).r(le.c.f51391d), this.f18724b, (ge.j) this.f18725c.f45324b);
                break;
        }
    }
}
