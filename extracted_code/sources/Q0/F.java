package Q0;

import java.util.List;
import kotlin.jvm.functions.Function2;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class F extends S0.H {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ I f12556b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function2 f12557c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F(I i10, Function2 function2, String str) {
        super(str);
        this.f12556b = i10;
        this.f12557c = function2;
    }

    @Override // Q0.M
    public final N f(O o3, List list, long j10) {
        I i10 = this.f12556b;
        D d7 = i10.f12568h;
        d7.f12547a = o3.getLayoutDirection();
        d7.f12548b = o3.getDensity();
        d7.f12549c = o3.f0();
        boolean B10 = o3.B();
        Function2 function2 = this.f12557c;
        if (B10 || i10.f12561a.f20956g == null) {
            i10.f12564d = 0;
            N n = (N) function2.invoke(d7, new C4631c(j10));
            return new E(n, i10, i10.f12564d, n, 1);
        }
        i10.f12565e = 0;
        N n3 = (N) function2.invoke(i10.f12569i, new C4631c(j10));
        return new E(n3, i10, i10.f12565e, n3, 0);
    }
}
