package dg;

import com.incognia.internal.d7p;
import com.incognia.internal.tNn;
import com.incognia.internal.w5J;

/* loaded from: classes4.dex */
public final /* synthetic */ class X implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42540a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ tNn f42541b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f42542c;

    public /* synthetic */ X(tNn tnn, String str, int i10) {
        this.f42540a = i10;
        this.f42541b = tnn;
        this.f42542c = str;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42540a) {
            case 0:
                w5J.W(this.f42541b, this.f42542c);
                break;
            default:
                w5J.b(this.f42541b, this.f42542c);
                break;
        }
    }
}
