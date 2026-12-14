package K;

import F.EnumC0338i0;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.J;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import q0.AbstractC4628k;
import q1.AbstractC4632d;
import q1.AbstractC4635g;

/* loaded from: classes3.dex */
public abstract class u {

    /* renamed from: a, reason: collision with root package name */
    public static final n f8767a = new n(null, 0, false, BitmapDescriptorFactory.HUE_RED, new t(), BitmapDescriptorFactory.HUE_RED, false, J.b(Aj.l.f841a), AbstractC4635g.a(), AbstractC4632d.b(0, 0, 15), CollectionsKt.emptyList(), 0, 0, 0, EnumC0338i0.f4684a, 0, 0);

    public static final s a(InterfaceC3500o interfaceC3500o) {
        Object[] objArr = new Object[0];
        I7 i72 = s.f8746x;
        boolean d7 = ((C3507s) interfaceC3500o).d(0) | ((C3507s) interfaceC3500o).d(0);
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        if (d7 || K5 == C3498n.f45850a) {
            K5 = new J5.c(4);
            c3507s.g0(K5);
        }
        return (s) AbstractC4628k.d(objArr, i72, (Function0) K5, c3507s, 0);
    }
}
