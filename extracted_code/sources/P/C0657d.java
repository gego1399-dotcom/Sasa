package P;

import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function1;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: P.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0657d implements Kj.n {

    /* renamed from: a, reason: collision with root package name */
    public static final C0657d f11786a = new C0657d();

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC4837r interfaceC4837r = (InterfaceC4837r) obj;
        ((Number) obj3).intValue();
        C3507s c3507s = (C3507s) ((InterfaceC3500o) obj2);
        c3507s.W(-2126899193);
        long j10 = ((a0.c0) c3507s.j(a0.d0.f19535a)).f19529a;
        boolean e10 = c3507s.e(j10);
        Object K5 = c3507s.K();
        if (e10 || K5 == C3498n.f45850a) {
            K5 = new C0655c(j10, 0);
            c3507s.g0(K5);
        }
        InterfaceC4837r d7 = interfaceC4837r.d(androidx.compose.ui.draw.a.b(C4834o.f54997a, (Function1) K5));
        c3507s.p(false);
        return d7;
    }
}
