package E;

import A0.M;
import I.AbstractC0471n;
import Kj.n;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import t0.C4834o;

/* loaded from: classes3.dex */
public final class a implements n {

    /* renamed from: a, reason: collision with root package name */
    public static final a f3598a = new a();

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        c cVar = (c) obj;
        InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj2;
        int intValue = ((Number) obj3).intValue();
        if ((intValue & 6) == 0) {
            intValue |= ((C3507s) interfaceC3500o).f(cVar) ? 4 : 2;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        if (c3507s.N(intValue & 1, (intValue & 19) != 18)) {
            AbstractC0471n.a(androidx.compose.foundation.a.a(androidx.compose.foundation.layout.c.b(androidx.compose.foundation.layout.b.g(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, f.f3620l, 1).d(androidx.compose.foundation.layout.c.f20740a), f.f3619k), cVar.f3602c, M.f243a), c3507s, 0);
        } else {
            c3507s.Q();
        }
        return Unit.INSTANCE;
    }
}
