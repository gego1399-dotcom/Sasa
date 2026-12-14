package a0;

/* renamed from: a0.w, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1094w implements InterfaceC1080i {

    /* renamed from: b, reason: collision with root package name */
    public static final C1094w f19592b = new C1094w(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C1094w f19593c = new C1094w(1);

    /* renamed from: d, reason: collision with root package name */
    public static final Sd.a f19594d = new Sd.a(9);

    /* renamed from: e, reason: collision with root package name */
    public static final Sd.a f19595e = new Sd.a(10);

    /* renamed from: f, reason: collision with root package name */
    public static final Sd.a f19596f = new Sd.a(11);

    /* renamed from: g, reason: collision with root package name */
    public static final Sd.a f19597g = new Sd.a(12);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19598a;

    public /* synthetic */ C1094w(int i10) {
        this.f19598a = i10;
    }

    @Override // a0.InterfaceC1080i
    public long a(Ac.h hVar, int i10) {
        switch (this.f19598a) {
            case 0:
                String str = ((d1.J) hVar.f749e).f41635a.f41625a.f41673b;
                return d1.D.b(P.W.s(str, i10), P.W.r(str, i10));
            default:
                return ((d1.J) hVar.f749e).i(i10);
        }
    }
}
