package am;

import T0.AbstractC0931u0;
import a4.C1123a;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import k1.C4000a;
import q1.InterfaceC4633e;

/* loaded from: classes4.dex */
public final class o {
    public static n a(InterfaceC3500o interfaceC3500o) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.W(1808039825);
        C4000a c4000a = (C4000a) k1.c.f50310a.j().f50308a.get(0);
        boolean z5 = (((Configuration) c3507s.j(AndroidCompositionLocals_androidKt.f21098a)).uiMode & 48) == 32;
        InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h);
        c3507s.W(1697237979);
        boolean f6 = c3507s.f(c4000a) | c3507s.g(z5) | c3507s.f(interfaceC4633e);
        Object K5 = c3507s.K();
        if (f6 || K5 == C3498n.f45850a) {
            i iVar = new i(c4000a.f50306a.getLanguage());
            l lVar = new l(c4000a.f50306a.getCountry());
            EnumC1211C.f20111a.getClass();
            EnumC1211C enumC1211C = z5 ? EnumC1211C.f20113c : EnumC1211C.f20112b;
            C1123a c1123a = EnumC1212a.f20115b;
            float density = interfaceC4633e.getDensity();
            c1123a.getClass();
            double d7 = density;
            K5 = new n(iVar, lVar, enumC1211C, d7 <= 0.75d ? EnumC1212a.f20116c : d7 <= 1.0d ? EnumC1212a.f20117d : d7 <= 1.5d ? EnumC1212a.f20118e : d7 <= 2.0d ? EnumC1212a.f20119f : d7 <= 3.0d ? EnumC1212a.f20120g : EnumC1212a.f20121h);
            c3507s.g0(K5);
        }
        n nVar = (n) K5;
        c3507s.p(false);
        c3507s.p(false);
        return nVar;
    }
}
