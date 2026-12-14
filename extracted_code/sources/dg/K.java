package dg;

import com.incognia.internal.d7p;
import com.incognia.internal.fU;

/* loaded from: classes4.dex */
public final /* synthetic */ class K implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42506a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ fU f42507b;

    public /* synthetic */ K(fU fUVar, int i10) {
        this.f42506a = i10;
        this.f42507b = fUVar;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42506a) {
            case 0:
                fU.b(this.f42507b);
                break;
            default:
                fU.W(this.f42507b);
                break;
        }
    }
}
