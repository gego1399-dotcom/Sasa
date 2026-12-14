package dg;

import com.incognia.internal.Gg;
import com.incognia.internal.Nq;
import com.incognia.internal.WnY;
import com.incognia.internal.a11;

/* renamed from: dg.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C2987s implements a11 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42600a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Gg f42601b;

    public /* synthetic */ C2987s(Gg gg2, int i10) {
        this.f42600a = i10;
        this.f42601b = gg2;
    }

    @Override // com.incognia.internal.a11
    public final void b() {
        switch (this.f42600a) {
            case 0:
                Nq.sVU((Nq) this.f42601b);
                break;
            default:
                WnY.W((WnY) this.f42601b);
                break;
        }
    }
}
