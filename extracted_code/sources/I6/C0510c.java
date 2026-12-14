package I6;

import java.io.File;

/* renamed from: I6.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0510c implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7522a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f7523b;

    public /* synthetic */ C0510c(int i10, Object obj) {
        this.f7522a = i10;
        this.f7523b = obj;
    }

    @Override // I6.q
    public final p a(Object obj, int i10, int i11, C6.i iVar) {
        switch (this.f7522a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new p(new X6.b(bArr), new l(1, bArr, (z) this.f7523b));
            case 1:
                return new p(new X6.b(obj), new D6.b(1, obj.toString(), (z) this.f7523b));
            default:
                File file = (File) obj;
                return new p(new X6.b(file), new D6.b(2, file, (z) this.f7523b));
        }
    }

    @Override // I6.q
    public final boolean b(Object obj) {
        switch (this.f7522a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }
}
