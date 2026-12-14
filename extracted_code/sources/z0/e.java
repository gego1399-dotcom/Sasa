package Z0;

import Aj.i;
import Aj.j;
import Aj.k;
import Rd.A0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import kotlin.jvm.functions.Function2;
import t0.InterfaceC4839t;

/* loaded from: classes3.dex */
public final class e implements InterfaceC4839t {

    /* renamed from: a, reason: collision with root package name */
    public static final e f19066a = new e();

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final i get(j jVar) {
        return A0.u(this, jVar);
    }

    @Override // t0.InterfaceC4839t
    public final float h() {
        return BitmapDescriptorFactory.HUE_RED;
    }

    @Override // Aj.k
    public final k minusKey(j jVar) {
        return A0.G(this, jVar);
    }

    @Override // Aj.k
    public final k plus(k kVar) {
        return A0.L(this, kVar);
    }
}
