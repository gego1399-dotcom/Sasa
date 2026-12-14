package h0;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45902a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f45903b;

    public /* synthetic */ r(int i10, Object obj) {
        this.f45902a = i10;
        this.f45903b = obj;
    }

    public final void a() {
        switch (this.f45902a) {
            case 0:
                C3507s c3507s = (C3507s) this.f45903b;
                c3507s.f45907A--;
                break;
            default:
                r0.s sVar = (r0.s) this.f45903b;
                sVar.f54480j--;
                break;
        }
    }

    public final void b() {
        switch (this.f45902a) {
            case 0:
                ((C3507s) this.f45903b).f45907A++;
                break;
            default:
                ((r0.s) this.f45903b).f54480j++;
                break;
        }
    }
}
