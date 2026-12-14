package dg;

import com.incognia.internal.KYK;
import com.incognia.internal.Nq;
import com.incognia.internal.R0t;
import com.incognia.internal.fU;

/* loaded from: classes.dex */
public final /* synthetic */ class r implements KYK {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42598a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42599b;

    public /* synthetic */ r(int i10, Object obj) {
        this.f42598a = i10;
        this.f42599b = obj;
    }

    @Override // com.incognia.internal.KYK
    public final void b(R0t r0t) {
        switch (this.f42598a) {
            case 0:
                Nq.b((Nq) this.f42599b, r0t);
                break;
            default:
                fU.b((fU) this.f42599b, r0t);
                break;
        }
    }
}
