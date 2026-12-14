package K;

import L.C0564g;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p0.C4557b;

/* loaded from: classes3.dex */
public final class i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j f8680a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8681b;

    public i(j jVar, int i10) {
        this.f8680a = jVar;
        this.f8681b = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
        int intValue = ((Number) obj2).intValue();
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
            j jVar = this.f8680a;
            E6.m mVar = jVar.f8683b.f8679a;
            int i10 = this.f8681b;
            C0564g h6 = mVar.h(i10);
            ((C4557b) h6.f9466c.f56858d).invoke(jVar.f8684c, Integer.valueOf(i10 - h6.f9464a), c3507s, 0);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
