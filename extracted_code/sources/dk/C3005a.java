package dk;

import Qk.c0;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: dk.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3005a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42818a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC3006b f42819b;

    public /* synthetic */ C3005a(AbstractC3006b abstractC3006b, int i10) {
        this.f42818a = i10;
        this.f42819b = abstractC3006b;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i10 = this.f42818a;
        AbstractC3006b abstractC3006b = this.f42819b;
        switch (i10) {
            case 0:
                Jk.o O02 = abstractC3006b.O0();
                M0.G g8 = new M0.G(4, this);
                Sk.f fVar = c0.f13020a;
                if (Sk.i.f(abstractC3006b)) {
                    return Sk.i.c(Sk.h.UNABLE_TO_SUBSTITUTE_TYPE, abstractC3006b.toString());
                }
                Qk.Q v10 = abstractC3006b.v();
                if (v10 == null) {
                    c0.a(12);
                    throw null;
                }
                if (O02 == null) {
                    c0.a(13);
                    throw null;
                }
                List e10 = c0.e(v10.getParameters());
                Qk.M.f12994b.getClass();
                return Qk.C.e(Qk.M.f12995c, v10, e10, false, O02, g8);
            case 1:
                return new Jk.i(abstractC3006b.O0());
            default:
                return new u(abstractC3006b);
        }
    }
}
