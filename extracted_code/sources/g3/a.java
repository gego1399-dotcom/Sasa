package G3;

import fe.C3304a;
import k3.C4009A;
import k3.n;
import k3.o;
import k3.p;
import s3.C4770a;

/* loaded from: classes.dex */
public final class a implements n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5550a;

    /* renamed from: b, reason: collision with root package name */
    public final n f5551b;

    public a(int i10, byte b7) {
        this.f5550a = i10;
        switch (i10) {
            case 1:
                this.f5551b = new C4009A(16973, 2, "image/bmp");
                break;
            default:
                this.f5551b = new C4009A(35152, 2, "image/png");
                break;
        }
    }

    private final void f() {
    }

    private final void g() {
    }

    @Override // k3.n
    public final void a(long j10, long j11) {
        switch (this.f5550a) {
            case 0:
                ((C4009A) this.f5551b).a(j10, j11);
                break;
            case 1:
                ((C4009A) this.f5551b).a(j10, j11);
                break;
            default:
                this.f5551b.a(j10, j11);
                break;
        }
    }

    @Override // k3.n
    public final void b(p pVar) {
        switch (this.f5550a) {
            case 0:
                ((C4009A) this.f5551b).b(pVar);
                break;
            case 1:
                ((C4009A) this.f5551b).b(pVar);
                break;
            default:
                this.f5551b.b(pVar);
                break;
        }
    }

    @Override // k3.n
    public final boolean c(o oVar) {
        switch (this.f5550a) {
            case 0:
                return ((C4009A) this.f5551b).c(oVar);
            case 1:
                return ((C4009A) this.f5551b).c(oVar);
            default:
                return this.f5551b.c(oVar);
        }
    }

    @Override // k3.n
    public final int d(o oVar, C3304a c3304a) {
        switch (this.f5550a) {
            case 0:
                return ((C4009A) this.f5551b).d(oVar, c3304a);
            case 1:
                return ((C4009A) this.f5551b).d(oVar, c3304a);
            default:
                return this.f5551b.d(oVar, c3304a);
        }
    }

    @Override // k3.n
    public final void release() {
        switch (this.f5550a) {
            case 0:
            case 1:
                break;
            default:
                this.f5551b.release();
                break;
        }
    }

    public a(int i10) {
        this.f5550a = 2;
        if ((i10 & 1) != 0) {
            this.f5551b = new C4009A(65496, 2, "image/jpeg");
        } else {
            this.f5551b = new C4770a();
        }
    }
}
