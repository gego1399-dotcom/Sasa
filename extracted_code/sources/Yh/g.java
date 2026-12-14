package Yh;

import Rh.J;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class g implements n, m, di.i, di.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18931a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f18932b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ J f18933c;

    public /* synthetic */ g(ArrayList arrayList, J j10, int i10) {
        this.f18931a = i10;
        this.f18932b = arrayList;
        this.f18933c = j10;
    }

    @Override // di.i, di.l
    public void a(di.d dVar) {
        switch (this.f18931a) {
            case 3:
                this.f18933c.k(jc.g.S(dVar));
                break;
            case 4:
                this.f18933c.k(jc.g.S(dVar));
                break;
            default:
                this.f18933c.k(jc.g.S(dVar));
                break;
        }
    }

    @Override // Yh.n, Yh.m
    public void b(Exception exc) {
        switch (this.f18931a) {
            case 0:
                this.f18933c.k(com.bumptech.glide.c.R(exc));
                break;
            case 1:
                this.f18933c.k(com.bumptech.glide.c.R(exc));
                break;
            default:
                this.f18933c.k(com.bumptech.glide.c.R(exc));
                break;
        }
    }

    @Override // Yh.n, di.l
    public void c() {
        switch (this.f18931a) {
            case 0:
                ArrayList arrayList = this.f18932b;
                arrayList.add(0, null);
                this.f18933c.k(arrayList);
                break;
            case 1:
                ArrayList arrayList2 = this.f18932b;
                arrayList2.add(0, null);
                this.f18933c.k(arrayList2);
                break;
            default:
                ArrayList arrayList3 = this.f18932b;
                arrayList3.add(0, null);
                this.f18933c.k(arrayList3);
                break;
        }
    }

    @Override // Yh.m
    public void success(Object obj) {
        switch (this.f18931a) {
            case 2:
                ArrayList arrayList = this.f18932b;
                arrayList.add(0, (d) obj);
                this.f18933c.k(arrayList);
                break;
            case 3:
                ArrayList arrayList2 = this.f18932b;
                arrayList2.add(0, (di.k) obj);
                this.f18933c.k(arrayList2);
                break;
            default:
                ArrayList arrayList3 = this.f18932b;
                arrayList3.add(0, (String) obj);
                this.f18933c.k(arrayList3);
                break;
        }
    }
}
