package A;

import B.I0;
import B.V0;
import V3.AbstractC0975e;
import g0.AbstractC3328c;
import h0.H0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.serialization.KSerializer;
import q1.C4631c;

/* loaded from: classes3.dex */
public final class K extends Lambda implements Kj.n {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f50c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f51d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f52e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ K(int i10, Object obj, Object obj2) {
        super(3);
        this.f50c = i10;
        this.f51d = obj;
        this.f52e = obj2;
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.f50c) {
            case 0:
                Q0.O o3 = (Q0.O) obj;
                Q0.b0 L10 = ((Q0.L) obj2).L(((C4631c) obj3).f54243a);
                long j10 = (!o3.B() || ((Boolean) ((Function1) this.f51d).invoke(((H0) ((I0) this.f52e).f1018d).getValue())).booleanValue()) ? (L10.f12597a << 32) | (L10.f12598b & 4294967295L) : 0L;
                return o3.Q((int) (j10 >> 32), (int) (4294967295L & j10), kotlin.collections.t.f50853a, new J(L10, 0));
            default:
                int intValue = ((Number) obj).intValue();
                String argName = (String) obj2;
                V3.W navType = (V3.W) obj3;
                Intrinsics.d(argName, "argName");
                Intrinsics.d(navType, "navType");
                Object obj4 = ((Map) this.f51d).get(argName);
                Intrinsics.checkNotNull(obj4);
                List value = (List) obj4;
                V0 v02 = (V0) this.f52e;
                Intrinsics.d(value, "value");
                int d7 = AbstractC3328c.d(((navType instanceof AbstractC0975e) || ((KSerializer) v02.f1080e).getDescriptor().i(intValue)) ? 2 : 1);
                if (d7 != 0) {
                    if (d7 == 1) {
                        Iterator it = value.iterator();
                        while (it.hasNext()) {
                            v02.d(argName, (String) it.next());
                        }
                    }
                } else {
                    if (value.size() != 1) {
                        StringBuilder v10 = Rh.C.v("Expected one value for argument ", argName, ", found ");
                        v10.append(value.size());
                        v10.append("values instead.");
                        throw new IllegalArgumentException(v10.toString().toString());
                    }
                    v02.f1078c = ((String) v02.f1078c) + '/' + ((String) CollectionsKt.J(value));
                }
                return Unit.INSTANCE;
        }
    }
}
