package T3;

import C2.y;
import fe.C3304a;
import k3.C4009A;
import k3.k;
import k3.n;
import k3.o;
import k3.p;

/* loaded from: classes.dex */
public final class a implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f15644a;

    /* renamed from: b, reason: collision with root package name */
    public final y f15645b;

    /* renamed from: c, reason: collision with root package name */
    public final C4009A f15646c;

    public a(int i10) {
        this.f15644a = i10;
        switch (i10) {
            case 1:
                this.f15645b = new y(4);
                this.f15646c = new C4009A(-1, -1, "image/avif");
                break;
            default:
                this.f15645b = new y(4);
                this.f15646c = new C4009A(-1, -1, "image/webp");
                break;
        }
    }

    private final void f() {
    }

    private final void g() {
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        switch (this.f15644a) {
            case 0:
                this.f15646c.a(j10, j11);
                break;
            default:
                this.f15646c.a(j10, j11);
                break;
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        switch (this.f15644a) {
            case 0:
                this.f15646c.b(pVar);
                break;
            default:
                this.f15646c.b(pVar);
                break;
        }
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        switch (this.f15644a) {
            case 0:
                y yVar = this.f15645b;
                yVar.J(4);
                k kVar = (k) oVar;
                kVar.l(yVar.f2399a, 0, 4, false);
                if (yVar.B() == 1380533830) {
                    kVar.a(4, false);
                    yVar.J(4);
                    kVar.l(yVar.f2399a, 0, 4, false);
                    if (yVar.B() == 1464156752) {
                    }
                }
                break;
            default:
                k kVar2 = (k) oVar;
                kVar2.a(4, false);
                y yVar2 = this.f15645b;
                yVar2.J(4);
                kVar2.l(yVar2.f2399a, 0, 4, false);
                if (yVar2.B() == 1718909296) {
                    yVar2.J(4);
                    kVar2.l(yVar2.f2399a, 0, 4, false);
                    if (yVar2.B() == 1635150182) {
                    }
                }
                break;
        }
        return false;
    }

    @Override // k3.n
    public final int d(o oVar, C3304a c3304a) {
        switch (this.f15644a) {
        }
        return this.f15646c.d(oVar, c3304a);
    }

    @Override // k3.n
    public final void release() {
        int i10 = this.f15644a;
    }
}
