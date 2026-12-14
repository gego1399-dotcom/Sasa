package I7;

import Kj.o;
import com.checkout.components.ui.model.CardScheme;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class e implements o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f7604a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ CardScheme f7605b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Function1 f7606c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f7607d;

    public e(List list, CardScheme cardScheme, Function1 function1, long j10) {
        this.f7604a = list;
        this.f7605b = cardScheme;
        this.f7606c = function1;
        this.f7607d = j10;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i10;
        K.d dVar = (K.d) obj;
        int intValue = ((Number) obj2).intValue();
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj3;
        int intValue2 = ((Number) obj4).intValue();
        if ((intValue2 & 6) == 0) {
            i10 = (((C3507s) interfaceC3500o).f(dVar) ? 4 : 2) | intValue2;
        } else {
            i10 = intValue2;
        }
        if ((intValue2 & 48) == 0) {
            i10 |= ((C3507s) interfaceC3500o).d(intValue) ? 32 : 16;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(i10 & 1, (i10 & 147) != 146)) {
            Map.Entry entry = (Map.Entry) this.f7604a.get(intValue);
            c3507s.W(-749203650);
            CardScheme cardScheme = (CardScheme) entry.getKey();
            Z9.c cVar = (Z9.c) entry.getValue();
            boolean z5 = cardScheme == this.f7605b;
            Function1 function1 = this.f7606c;
            boolean f6 = c3507s.f(function1) | c3507s.d(cardScheme.ordinal());
            Object K5 = c3507s.K();
            if (f6 || K5 == C3498n.f45850a) {
                K5 = new W7.c(function1, cardScheme);
                c3507s.g0(K5);
            }
            Hf.c.e(cVar, z5, (Function0) K5, this.f7607d, this.f7605b, c3507s, 0);
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
