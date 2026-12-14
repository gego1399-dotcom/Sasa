package Wk;

/* loaded from: classes4.dex */
public final class o extends p {

    /* renamed from: d, reason: collision with root package name */
    public static final o f18065d = new o("must be a member function", 0);

    /* renamed from: e, reason: collision with root package name */
    public static final o f18066e = new o("must be a member or an extension function", 1);

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f18067c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o(String str, int i10) {
        super(str, 0);
        this.f18067c = i10;
    }

    @Override // Wk.InterfaceC1044e
    public final boolean b(lk.e eVar) {
        switch (this.f18067c) {
            case 0:
                return eVar.f42891j != null;
            default:
                return (eVar.f42891j == null && eVar.f42890i == null) ? false : true;
        }
    }
}
