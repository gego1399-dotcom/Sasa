package S0;

/* renamed from: S0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0864e implements R0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14785a;

    public static final int b(int i10, long j10) {
        int i11 = G0.f14651b;
        return ((int) (j10 >> (i10 * 15))) & 32767;
    }

    public static long d(int i10, int i11, int i12, int i13) {
        return ((i11 & 32767) << 15) | (i10 & 32767) | ((i12 & 32767) << 30) | ((i13 & 32767) << 45) | Long.MIN_VALUE;
    }

    @Override // R0.f
    public Object a(R0.g gVar) {
        return gVar.f13077a.invoke();
    }

    public int c() {
        switch (this.f14785a) {
            case 1:
                return 16;
            default:
                return 8;
        }
    }
}
