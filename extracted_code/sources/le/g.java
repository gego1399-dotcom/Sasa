package le;

import dk.z;
import java.util.Stack;

/* loaded from: classes3.dex */
public final class g extends e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N0.c f51401e;

    public g(N0.c cVar) {
        this.f51401e = cVar;
    }

    @Override // le.e
    public final void S(c cVar, r rVar) {
        N0.c cVar2 = this.f51401e;
        Stack stack = (Stack) cVar2.f10475e;
        cVar2.e();
        if (cVar2.f10473c) {
            ((StringBuilder) cVar2.f10474d).append(",");
        }
        ((StringBuilder) cVar2.f10474d).append(ge.k.f(cVar.f51393a));
        ((StringBuilder) cVar2.f10474d).append(":(");
        if (cVar2.f10472b == stack.size()) {
            stack.add(cVar);
        } else {
            stack.set(cVar2.f10472b, cVar);
        }
        cVar2.f10472b++;
        cVar2.f10473c = false;
        z.a(rVar, cVar2);
        cVar2.f10472b--;
        StringBuilder sb2 = (StringBuilder) cVar2.f10474d;
        if (sb2 != null) {
            sb2.append(")");
        }
        cVar2.f10473c = true;
    }
}
