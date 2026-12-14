package dg;

import com.incognia.internal.BGx;
import com.incognia.internal.cFV;
import com.incognia.internal.d7p;
import com.incognia.internal.kVL;
import com.incognia.internal.wKp;

/* loaded from: classes4.dex */
public final /* synthetic */ class P implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42522a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ cFV f42523b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ BGx f42524c;

    public /* synthetic */ P(cFV cfv, BGx bGx, int i10) {
        this.f42522a = i10;
        this.f42523b = cfv;
        this.f42524c = bGx;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42522a) {
            case 0:
                kVL.b(this.f42523b, this.f42524c);
                break;
            default:
                wKp.b(this.f42523b, this.f42524c);
                break;
        }
    }
}
