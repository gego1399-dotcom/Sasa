package Ek;

import Qk.AbstractC0744z;
import ak.InterfaceC1188g;
import ak.InterfaceC1206y;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class b extends g {

    /* renamed from: b, reason: collision with root package name */
    public final Function1 f4294b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(List value, Function1 computeType) {
        super(value);
        Intrinsics.d(value, "value");
        Intrinsics.d(computeType, "computeType");
        this.f4294b = computeType;
    }

    @Override // Ek.g
    public final AbstractC0744z a(InterfaceC1206y module) {
        InterfaceC1188g j10;
        Intrinsics.d(module, "module");
        AbstractC0744z abstractC0744z = (AbstractC0744z) this.f4294b.invoke(module);
        if (!Xj.h.x(abstractC0744z) && (((j10 = abstractC0744z.x().j()) == null || Xj.h.q(j10) == null) && !Xj.h.A(abstractC0744z, Xj.m.f18446V.i()) && !Xj.h.A(abstractC0744z, Xj.m.f18447W.i()) && !Xj.h.A(abstractC0744z, Xj.m.f18448X.i()))) {
            Xj.h.A(abstractC0744z, Xj.m.f18449Y.i());
        }
        return abstractC0744z;
    }
}
