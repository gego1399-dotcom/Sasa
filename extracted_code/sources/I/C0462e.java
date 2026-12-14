package I;

/* renamed from: I.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0462e implements InterfaceC0466i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6807a;

    @Override // I.InterfaceC0466i
    public final void b(int i10, Q0.O o3, int[] iArr, int[] iArr2) {
        switch (this.f6807a) {
            case 0:
                AbstractC0467j.c(i10, iArr, iArr2, false);
                break;
            default:
                AbstractC0467j.b(iArr, iArr2, false);
                break;
        }
    }

    public final String toString() {
        switch (this.f6807a) {
            case 0:
                return "Arrangement#Bottom";
            default:
                return "Arrangement#Top";
        }
    }
}
