package y;

/* renamed from: y.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5258a extends AbstractC5266i {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f57909d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f57910e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258a(C5264g c5264g) {
        super(c5264g.f57923c);
        this.f57910e = c5264g;
    }

    @Override // y.AbstractC5266i
    public final Object a(int i10) {
        switch (this.f57909d) {
            case 0:
                return ((C5263f) this.f57910e).f(i10);
            default:
                return ((C5264g) this.f57910e).f57922b[i10];
        }
    }

    @Override // y.AbstractC5266i
    public final void b(int i10) {
        switch (this.f57909d) {
            case 0:
                ((C5263f) this.f57910e).h(i10);
                break;
            default:
                ((C5264g) this.f57910e).f(i10);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5258a(C5263f c5263f) {
        super(c5263f.f57902c);
        this.f57910e = c5263f;
    }
}
