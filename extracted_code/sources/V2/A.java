package V2;

/* loaded from: classes3.dex */
public final class A extends C2.z {

    /* renamed from: h, reason: collision with root package name */
    public final G2.f f16427h;

    /* renamed from: i, reason: collision with root package name */
    public final y f16428i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f16429j;

    /* renamed from: k, reason: collision with root package name */
    public final G2.l f16430k;

    public A(z zVar, G2.f fVar, y yVar, byte[] bArr) {
        this.f16427h = fVar;
        this.f16428i = yVar;
        this.f16429j = bArr;
        this.f16430k = new G2.l(fVar, zVar.f16548b, bArr, yVar);
    }

    @Override // C2.z
    public final void b() {
        this.f16430k.f5515j = true;
    }

    @Override // C2.z
    public final Object c() {
        this.f16430k.a();
        y yVar = this.f16428i;
        if (yVar == null) {
            return null;
        }
        yVar.f16546e++;
        yVar.f16542a.b(yVar.f16543b, yVar.f16545d, yVar.a());
        return null;
    }
}
