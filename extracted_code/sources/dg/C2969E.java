package dg;

import com.incognia.internal.cFV;
import com.incognia.internal.d7p;

/* renamed from: dg.E, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C2969E implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42492a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cFV f42493b;

    public /* synthetic */ C2969E(cFV cfv, int i10) {
        this.f42492a = i10;
        this.f42493b = cfv;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42492a) {
            case 0:
                cFV.W(this.f42493b);
                break;
            case 1:
                cFV.f9(this.f42493b);
                break;
            default:
                cFV.b(this.f42493b);
                break;
        }
    }
}
