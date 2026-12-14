package dg;

import com.incognia.internal.Nq;
import com.incognia.internal.d7p;

/* renamed from: dg.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C2986q implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42596a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Nq f42597b;

    public /* synthetic */ C2986q(Nq nq, int i10) {
        this.f42596a = i10;
        this.f42597b = nq;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42596a) {
            case 0:
                Nq.b(this.f42597b);
                break;
            case 1:
                Nq.f9(this.f42597b);
                break;
            default:
                Nq.W(this.f42597b);
                break;
        }
    }
}
