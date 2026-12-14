package I6;

import java.io.File;

/* loaded from: classes3.dex */
public final class A implements q {

    /* renamed from: b, reason: collision with root package name */
    public static final A f7509b = new A(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7510a;

    public /* synthetic */ A(int i10) {
        this.f7510a = i10;
    }

    @Override // I6.q
    public final p a(Object obj, int i10, int i11, C6.i iVar) {
        switch (this.f7510a) {
            case 0:
                return new p(new X6.b(obj), new C0511d(1, obj));
            case 1:
                File file = (File) obj;
                return new p(new X6.b(file), new C0511d(0, file));
            default:
                return null;
        }
    }

    @Override // I6.q
    public final boolean b(Object obj) {
        switch (this.f7510a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }
}
