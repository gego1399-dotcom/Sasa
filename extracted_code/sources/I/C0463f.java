package I;

import q1.InterfaceC4633e;

/* renamed from: I.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0463f implements InterfaceC0464g, InterfaceC0466i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6808a;

    /* renamed from: b, reason: collision with root package name */
    public float f6809b;

    public C0463f(int i10) {
        this.f6808a = i10;
        switch (i10) {
            case 1:
                this.f6809b = 0;
                break;
            case 2:
                this.f6809b = 0;
                break;
            case 3:
                this.f6809b = 0;
                break;
            case 4:
                break;
            default:
                this.f6809b = 0;
                break;
        }
    }

    @Override // I.InterfaceC0464g, I.InterfaceC0466i
    public float a() {
        switch (this.f6808a) {
        }
        return this.f6809b;
    }

    @Override // I.InterfaceC0466i
    public void b(int i10, Q0.O o3, int[] iArr, int[] iArr2) {
        switch (this.f6808a) {
            case 0:
                AbstractC0467j.a(i10, iArr, iArr2, false);
                break;
            case 1:
                AbstractC0467j.d(i10, iArr, iArr2, false);
                break;
            case 2:
                AbstractC0467j.e(i10, iArr, iArr2, false);
                break;
            default:
                AbstractC0467j.f(i10, iArr, iArr2, false);
                break;
        }
    }

    @Override // I.InterfaceC0464g
    public void c(InterfaceC4633e interfaceC4633e, int i10, int[] iArr, q1.t tVar, int[] iArr2) {
        switch (this.f6808a) {
            case 0:
                if (tVar != q1.t.f54259a) {
                    AbstractC0467j.a(i10, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0467j.a(i10, iArr, iArr2, false);
                    break;
                }
            case 1:
                if (tVar != q1.t.f54259a) {
                    AbstractC0467j.d(i10, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0467j.d(i10, iArr, iArr2, false);
                    break;
                }
            case 2:
                if (tVar != q1.t.f54259a) {
                    AbstractC0467j.e(i10, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0467j.e(i10, iArr, iArr2, false);
                    break;
                }
            default:
                if (tVar != q1.t.f54259a) {
                    AbstractC0467j.f(i10, iArr, iArr2, true);
                    break;
                } else {
                    AbstractC0467j.f(i10, iArr, iArr2, false);
                    break;
                }
        }
    }

    public String toString() {
        switch (this.f6808a) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            case 3:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }
}
