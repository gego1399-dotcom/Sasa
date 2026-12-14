package O4;

import java.util.Set;
import java.util.UUID;

/* loaded from: classes.dex */
public final class B extends M {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f11063d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ B(int i10, Class cls) {
        super(cls);
        this.f11063d = i10;
    }

    @Override // O4.M
    public final N b() {
        switch (this.f11063d) {
            case 0:
                return new C((UUID) this.f11087a, (W4.o) this.f11088b, (Set) this.f11089c);
            default:
                W4.o oVar = (W4.o) this.f11088b;
                if (oVar.f17597q) {
                    throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
                }
                return new I((UUID) this.f11087a, oVar, (Set) this.f11089c);
        }
    }
}
