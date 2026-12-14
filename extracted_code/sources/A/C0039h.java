package A;

import B.V0;
import V3.AbstractC0975e;
import g0.AbstractC3328c;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import q1.C4631c;

/* renamed from: A.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0039h extends Lambda implements Kj.n {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f134c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f135d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0039h(int i10, Object obj) {
        super(3);
        this.f134c = i10;
        this.f135d = obj;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f134c) {
            case 0:
                Q0.b0 L10 = ((Q0.L) obj2).L(((C4631c) obj3).f54243a);
                return ((Q0.O) obj).Q(L10.f12597a, L10.f12598b, kotlin.collections.t.f50853a, new C0038g(0, L10, (S) this.f135d));
            default:
                int intValue = ((Number) obj).intValue();
                String argName = (String) obj2;
                V3.W navType = (V3.W) obj3;
                Intrinsics.d(argName, "argName");
                Intrinsics.d(navType, "navType");
                V0 v02 = (V0) this.f135d;
                int d7 = AbstractC3328c.d(((navType instanceof AbstractC0975e) || ((KSerializer) v02.f1080e).getDescriptor().i(intValue)) ? 2 : 1);
                if (d7 == 0) {
                    v02.f1078c = ((String) v02.f1078c) + '/' + Rh.C.i('}', "{", argName);
                } else if (d7 == 1) {
                    v02.d(argName, "{" + argName + '}');
                }
                return Unit.INSTANCE;
        }
    }
}
