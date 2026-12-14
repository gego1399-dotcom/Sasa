package Em;

import Vl.C1019j;

/* renamed from: Em.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0297b implements InterfaceC0310o {

    /* renamed from: b, reason: collision with root package name */
    public static final C0297b f4431b = new C0297b(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C0297b f4432c = new C0297b(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C0297b f4433d = new C0297b(2);

    /* renamed from: e, reason: collision with root package name */
    public static final C0297b f4434e = new C0297b(3);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4435a;

    public /* synthetic */ C0297b(int i10) {
        this.f4435a = i10;
    }

    /* JADX WARN: Finally extract failed */
    @Override // Em.InterfaceC0310o
    public final Object h(Object obj) {
        switch (this.f4435a) {
            case 0:
                Gl.L l10 = (Gl.L) obj;
                try {
                    C1019j c1019j = new C1019j();
                    l10.c().y1(c1019j);
                    Gl.K k10 = new Gl.K(l10.b(), l10.a(), c1019j, 0);
                    l10.close();
                    return k10;
                } catch (Throwable th2) {
                    l10.close();
                    throw th2;
                }
            case 1:
                return (Gl.G) obj;
            case 2:
                return (Gl.L) obj;
            default:
                ((Gl.L) obj).close();
                return null;
        }
    }
}
