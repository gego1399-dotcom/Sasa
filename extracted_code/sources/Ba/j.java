package Ba;

import A.AbstractC0032a;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class j extends Lambda implements Function2 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f1849c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f1850d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(int i10, List list) {
        super(2);
        this.f1849c = i10;
        this.f1850d = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f1849c) {
            case 0:
                try {
                    ya.o.c().execute(new Aa.c(1, (Integer) obj2, this.f1850d));
                } catch (Exception unused) {
                }
                break;
            default:
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj;
                int intValue = ((Number) obj2).intValue();
                C3507s c3507s = (C3507s) interfaceC3500o;
                if (c3507s.N(intValue & 1, (intValue & 3) != 2)) {
                    List list = this.f1850d;
                    int size = list.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        Function2 function2 = (Function2) list.get(i10);
                        int hashCode = Long.hashCode(c3507s.f45926T);
                        InterfaceC0877l.f14859d0.getClass();
                        C0874j c0874j = C0876k.f14846c;
                        c3507s.Z();
                        if (c3507s.f45925S) {
                            c3507s.k(c0874j);
                        } else {
                            c3507s.j0();
                        }
                        C0872i c0872i = C0876k.f14850g;
                        if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                            AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
                        }
                        function2.invoke(c3507s, 0);
                        c3507s.p(true);
                    }
                } else {
                    c3507s.Q();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
