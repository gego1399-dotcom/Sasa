package Yh;

import Rh.J;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class h implements n, m, di.i, di.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18934a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f18935b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f18936c;

    public /* synthetic */ h(ArrayList arrayList, J j10, int i10) {
        this.f18934a = i10;
        this.f18935b = arrayList;
        this.f18936c = j10;
    }

    @Override // di.i, di.l
    public void a(di.d dVar) {
        switch (this.f18934a) {
            case 2:
                this.f18936c.k(jc.g.S(dVar));
                break;
            case 3:
                this.f18936c.k(jc.g.S(dVar));
                break;
            default:
                this.f18936c.k(jc.g.S(dVar));
                break;
        }
    }

    @Override // Yh.n, Yh.m
    public void b(Exception exc) {
        switch (this.f18934a) {
            case 0:
                this.f18936c.k(com.bumptech.glide.c.R(exc));
                break;
            default:
                this.f18936c.k(com.bumptech.glide.c.R(exc));
                break;
        }
    }

    @Override // Yh.n, di.l
    public void c() {
        switch (this.f18934a) {
            case 0:
                ArrayList arrayList = this.f18935b;
                arrayList.add(0, null);
                this.f18936c.k(arrayList);
                break;
            default:
                ArrayList arrayList2 = this.f18935b;
                arrayList2.add(0, null);
                this.f18936c.k(arrayList2);
                break;
        }
    }

    @Override // Yh.m
    public void success(Object obj) {
        switch (this.f18934a) {
            case 1:
                ArrayList arrayList = this.f18935b;
                arrayList.add(0, (e) obj);
                this.f18936c.k(arrayList);
                break;
            case 2:
                ArrayList arrayList2 = this.f18935b;
                arrayList2.add(0, (di.k) obj);
                this.f18936c.k(arrayList2);
                break;
            default:
                ArrayList arrayList3 = this.f18935b;
                arrayList3.add(0, (Boolean) obj);
                this.f18936c.k(arrayList3);
                break;
        }
    }
}
