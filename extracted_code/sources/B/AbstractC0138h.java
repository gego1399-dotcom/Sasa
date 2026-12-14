package B;

import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: B.h, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0138h {

    /* renamed from: a, reason: collision with root package name */
    public static final C0149m0 f1190a = AbstractC0130d.i(BitmapDescriptorFactory.HUE_RED, null, 7);

    static {
        Object obj = b1.f1131a;
        AbstractC0130d.i(BitmapDescriptorFactory.HUE_RED, new q1.i(0.1f), 3);
        Float.floatToRawIntBits(0.5f);
        Float.floatToRawIntBits(0.5f);
        Float.floatToRawIntBits(0.5f);
        Float.floatToRawIntBits(0.5f);
    }

    public static final h0.O0 a(float f6, P0 p02, InterfaceC3500o interfaceC3500o) {
        return b(new q1.i(f6), AbstractC0130d.f1157l, p02, null, "DpAnimation", interfaceC3500o, 384, 8);
    }

    public static final h0.O0 b(Object obj, Q0 q02, InterfaceC0148m interfaceC0148m, Float f6, String str, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        if ((i11 & 8) != 0) {
            f6 = null;
        }
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        Object obj2 = C3498n.f45850a;
        if (K5 == obj2) {
            K5 = androidx.compose.runtime.d.j(null);
            c3507s.g0(K5);
        }
        InterfaceC3475b0 interfaceC3475b0 = (InterfaceC3475b0) K5;
        Object K9 = c3507s.K();
        if (K9 == obj2) {
            K9 = new C0128c(obj, q02, f6);
            c3507s.g0(K9);
        }
        C0128c c0128c = (C0128c) K9;
        InterfaceC3475b0 l10 = androidx.compose.runtime.d.l(null, c3507s);
        if (f6 != null && (interfaceC0148m instanceof C0149m0)) {
            C0149m0 c0149m0 = (C0149m0) interfaceC0148m;
            if (!Intrinsics.areEqual(c0149m0.f1233c, f6)) {
                interfaceC0148m = new C0149m0(c0149m0.f1231a, c0149m0.f1232b, f6);
            }
        }
        InterfaceC3475b0 l11 = androidx.compose.runtime.d.l(interfaceC0148m, c3507s);
        Object K10 = c3507s.K();
        if (K10 == obj2) {
            K10 = Rd.A0.a(-1, null, null, 6);
            c3507s.g0(K10);
        }
        fl.m mVar = (fl.m) K10;
        boolean h6 = c3507s.h(mVar) | c3507s.h(obj);
        Object K11 = c3507s.K();
        if (h6 || K11 == obj2) {
            K11 = new C0132e(0, mVar, obj);
            c3507s.g0(K11);
        }
        C3474b.h((Function0) K11, c3507s);
        boolean h10 = c3507s.h(mVar) | c3507s.h(c0128c) | c3507s.f(l11) | c3507s.f(l10);
        Object K12 = c3507s.K();
        if (h10 || K12 == obj2) {
            Object c0136g = new C0136g(mVar, c0128c, l11, l10, null);
            c3507s.g0(c0136g);
            K12 = c0136g;
        }
        C3474b.f(c3507s, mVar, (Function2) K12);
        h0.O0 o02 = (h0.O0) interfaceC3475b0.getValue();
        return o02 == null ? c0128c.f1134c : o02;
    }
}
