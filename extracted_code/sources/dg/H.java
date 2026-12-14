package dg;

import com.incognia.internal.d7p;
import com.incognia.internal.eW;

/* loaded from: classes4.dex */
public final /* synthetic */ class H implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ eW f42500b;

    public /* synthetic */ H(eW eWVar, int i10) {
        this.f42499a = i10;
        this.f42500b = eWVar;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42499a) {
            case 0:
                eW.f9(this.f42500b);
                break;
            case 1:
                eW.b(this.f42500b);
                break;
            default:
                eW.W(this.f42500b);
                break;
        }
    }
}
