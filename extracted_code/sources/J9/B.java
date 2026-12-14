package J9;

import A.InterfaceC0049s;
import V3.C0983m;
import V3.L;
import f7.C3280a;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

/* loaded from: classes3.dex */
public final /* synthetic */ class B implements Kj.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8283a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ L f8284b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8285c;

    public /* synthetic */ B(L l10, C3280a c3280a) {
        this.f8284b = l10;
        this.f8285c = c3280a;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f8283a) {
            case 0:
                C4557b c4557b = (C4557b) this.f8285c;
                InterfaceC0049s composable = (InterfaceC0049s) obj;
                C0983m it = (C0983m) obj2;
                ((Integer) obj4).getClass();
                Intrinsics.d(composable, "$this$composable");
                Intrinsics.d(it, "it");
                C3507s c3507s = (C3507s) ((InterfaceC3500o) obj3);
                L l10 = this.f8284b;
                boolean h6 = c3507s.h(l10);
                Object K5 = c3507s.K();
                if (h6 || K5 == C3498n.f45850a) {
                    K5 = new I9.a(l10, 8);
                    c3507s.g0(K5);
                }
                c4557b.invoke((Function0) K5, c3507s, 0);
                return Unit.INSTANCE;
            default:
                int intValue = ((Integer) obj4).intValue();
                return com.checkout.address.ui.navigation.a.a(this.f8284b, (C3280a) this.f8285c, (InterfaceC0049s) obj, (C0983m) obj2, (InterfaceC3500o) obj3, intValue);
        }
    }

    public /* synthetic */ B(C4557b c4557b, L l10) {
        this.f8285c = c4557b;
        this.f8284b = l10;
    }
}
