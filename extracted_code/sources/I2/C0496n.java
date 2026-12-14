package I2;

import c3.InterfaceC1549B;

/* renamed from: I2.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0496n implements gd.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7299a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7300b;

    public /* synthetic */ C0496n(int i10, Object obj) {
        this.f7299a = i10;
        this.f7300b = obj;
    }

    @Override // gd.s
    public final Object get() {
        switch (this.f7299a) {
            case 0:
                return (InterfaceC1549B) this.f7300b;
            case 1:
                return (f3.q) this.f7300b;
            default:
                try {
                    return (InterfaceC1549B) ((Class) this.f7300b).getConstructor(null).newInstance(null);
                } catch (Exception e10) {
                    throw new IllegalStateException(e10);
                }
        }
    }
}
