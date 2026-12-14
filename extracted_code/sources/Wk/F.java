package Wk;

/* loaded from: classes4.dex */
public final class F extends p {

    /* renamed from: d, reason: collision with root package name */
    public static final F f18042d = new F("must have no value parameters", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final F f18043e = new F("must have a single value parameter", 1);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18044c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F(String str, int i10) {
        super(str, 1);
        this.f18044c = i10;
    }

    @Override // Wk.InterfaceC1044e
    public final boolean b(lk.e eVar) {
        switch (this.f18044c) {
            case 0:
                return eVar.o0().isEmpty();
            default:
                return eVar.o0().size() == 1;
        }
    }
}
