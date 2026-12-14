package J9;

import A.InterfaceC0049s;
import V3.C0983m;
import V3.L;
import com.checkout.components.rememberme.di.DiComponent;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.W;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;

/* loaded from: classes3.dex */
public final /* synthetic */ class g implements Kj.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8319a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8320b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8321c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f8322d;

    public /* synthetic */ g(Object obj, Object obj2, Object obj3, int i10) {
        this.f8319a = i10;
        this.f8320b = obj;
        this.f8321c = obj2;
        this.f8322d = obj3;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f8319a) {
            case 0:
                u uVar = (u) this.f8320b;
                F9.d dVar = (F9.d) this.f8321c;
                String str = (String) this.f8322d;
                InterfaceC0049s AnimatedContent = (InterfaceC0049s) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj3;
                ((Integer) obj4).getClass();
                Intrinsics.d(AnimatedContent, "$this$AnimatedContent");
                if (booleanValue) {
                    C3507s c3507s = (C3507s) interfaceC3500o;
                    c3507s.W(1864675224);
                    AbstractC2205j0.c(uVar.f8396f, uVar.f8397g, uVar.f8400j, dVar.f5014c, "rm_edit_email_text_button", c3507s, 24576);
                    c3507s.p(false);
                } else {
                    C3507s c3507s2 = (C3507s) interfaceC3500o;
                    c3507s2.W(1865048805);
                    W9.e eVar = uVar.f8393c;
                    kotlin.jvm.internal.k.e(eVar.f17819b, eVar.f17818a, dVar.f5012a, null, str, c3507s2, 0, 8);
                    c3507s2.p(false);
                }
                break;
            case 1:
                DiComponent diComponent = (DiComponent) this.f8320b;
                L l10 = (L) this.f8321c;
                Kj.p pVar = (Kj.p) this.f8322d;
                InterfaceC0049s composable = (InterfaceC0049s) obj;
                C0983m it = (C0983m) obj2;
                ((Integer) obj4).getClass();
                Intrinsics.d(composable, "$this$composable");
                Intrinsics.d(it, "it");
                P9.j kmpRememberMeClickHandler = diComponent.kmpRememberMeClickHandler();
                C3507s c3507s3 = (C3507s) ((InterfaceC3500o) obj3);
                boolean h6 = c3507s3.h(l10);
                Object K5 = c3507s3.K();
                W w6 = C3498n.f45850a;
                if (h6 || K5 == w6) {
                    K5 = new I9.a(l10, 6);
                    c3507s3.g0(K5);
                }
                Function0 navigator = (Function0) K5;
                kmpRememberMeClickHandler.getClass();
                Intrinsics.d(navigator, "navigator");
                kmpRememberMeClickHandler.f12414c = navigator;
                boolean h10 = c3507s3.h(l10);
                Object K9 = c3507s3.K();
                if (h10 || K9 == w6) {
                    K9 = new I9.a(l10, 7);
                    c3507s3.g0(K9);
                }
                Function0 function0 = (Function0) K9;
                boolean h11 = c3507s3.h(l10);
                Object K10 = c3507s3.K();
                if (h11 || K10 == w6) {
                    K10 = new n(l10, 0);
                    c3507s3.g0(K10);
                }
                Function1 function1 = (Function1) K10;
                boolean h12 = c3507s3.h(l10);
                Object K11 = c3507s3.K();
                if (h12 || K11 == w6) {
                    K11 = new I9.a(l10, 5);
                    c3507s3.g0(K11);
                }
                pVar.k(function0, function1, (Function0) K11, c3507s3, 0);
                break;
            default:
                q1.t tVar = (q1.t) this.f8320b;
                C4557b c4557b = (C4557b) this.f8321c;
                L l11 = (L) this.f8322d;
                InterfaceC0049s composable2 = (InterfaceC0049s) obj;
                C0983m it2 = (C0983m) obj2;
                InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj3;
                ((Integer) obj4).getClass();
                Intrinsics.d(composable2, "$this$composable");
                Intrinsics.d(it2, "it");
                AbstractC2093y.d(tVar, p0.h.d(-1839192749, new Aj.b(21, c4557b, l11), interfaceC3500o2), interfaceC3500o2, 48);
                break;
        }
        return Unit.INSTANCE;
    }
}
