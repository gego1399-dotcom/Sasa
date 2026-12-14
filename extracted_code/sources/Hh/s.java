package Hh;

/* loaded from: classes.dex */
public final /* synthetic */ class s implements Q1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6605a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6606b;

    public /* synthetic */ s(int i10, Object obj) {
        this.f6605a = i10;
        this.f6606b = obj;
    }

    @Override // Q1.a
    public final void accept(Object obj) {
        switch (this.f6605a) {
            case 0:
                ((w) this.f6606b).setWindowInfoListenerDisplayFeatures((I4.k) obj);
                break;
            default:
                ((fl.v) ((fl.w) this.f6606b)).n((I4.k) obj);
                break;
        }
    }
}
