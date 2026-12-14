package I9;

import A.AbstractC0032a;
import A.InterfaceC0049s;
import B.C0164u0;
import I.AbstractC0467j;
import I.C0475s;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V3.C0983m;
import V3.L;
import aa.C1138d;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.checkout.components.rememberme.di.DiComponent;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import q1.t;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements Kj.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7634a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f7635b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f7636c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f7637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f7638e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f7639f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f7640g;

    public /* synthetic */ d(L l10, boolean z5, t tVar, InterfaceC4837r interfaceC4837r, DiComponent diComponent, i iVar) {
        this.f7636c = l10;
        this.f7635b = z5;
        this.f7637d = tVar;
        this.f7638e = interfaceC4837r;
        this.f7639f = diComponent;
        this.f7640g = iVar;
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        switch (this.f7634a) {
            case 0:
                L l10 = (L) this.f7636c;
                t tVar = (t) this.f7637d;
                InterfaceC4837r interfaceC4837r = (InterfaceC4837r) this.f7638e;
                DiComponent diComponent = (DiComponent) this.f7639f;
                i iVar = (i) this.f7640g;
                InterfaceC0049s composable = (InterfaceC0049s) obj;
                C0983m it = (C0983m) obj2;
                ((Integer) obj4).getClass();
                Intrinsics.d(composable, "$this$composable");
                Intrinsics.d(it, "it");
                C3507s c3507s = (C3507s) ((InterfaceC3500o) obj3);
                boolean h6 = c3507s.h(l10);
                Object K5 = c3507s.K();
                if (h6 || K5 == C3498n.f45850a) {
                    K5 = new a(l10, 0);
                    c3507s.g0(K5);
                }
                Function0 function0 = (Function0) K5;
                if (this.f7635b) {
                    c3507s.W(-1620333344);
                    AbstractC2093y.d(tVar, p0.h.d(1268175961, new D9.i((Object) iVar, (Object) diComponent, function0, 3), c3507s), c3507s, 48);
                    c3507s.p(false);
                } else {
                    c3507s.W(-1619729557);
                    Mj.a.i(interfaceC4837r, diComponent, function0, c3507s, 0);
                    c3507s.p(false);
                }
                break;
            default:
                SavedCardRowItem savedCardRowItem = (SavedCardRowItem) this.f7636c;
                W9.p pVar = (W9.p) this.f7637d;
                DesignTokens designTokens = (DesignTokens) this.f7638e;
                Function1 function1 = (Function1) this.f7639f;
                String str = (String) this.f7640g;
                InterfaceC0049s AnimatedContent = (InterfaceC0049s) obj;
                boolean booleanValue = ((Boolean) obj2).booleanValue();
                InterfaceC3500o interfaceC3500o = (InterfaceC3500o) obj3;
                ((Integer) obj4).getClass();
                Intrinsics.d(AnimatedContent, "$this$AnimatedContent");
                if (booleanValue) {
                    C3507s c3507s2 = (C3507s) interfaceC3500o;
                    c3507s2.W(-9312675);
                    C4834o c4834o = C4834o.f54997a;
                    float f6 = 16;
                    InterfaceC4837r i10 = androidx.compose.foundation.layout.b.i(c4834o, BitmapDescriptorFactory.HUE_RED, f6, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
                    C0475s a2 = I.r.a(AbstractC0467j.f6827c, C4822c.m, c3507s2, 0);
                    int hashCode = Long.hashCode(c3507s2.f45926T);
                    InterfaceC3489i0 l11 = c3507s2.l();
                    InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, i10);
                    InterfaceC0877l.f14859d0.getClass();
                    C0874j c0874j = C0876k.f14845b;
                    c3507s2.Z();
                    if (c3507s2.f45925S) {
                        c3507s2.k(c0874j);
                    } else {
                        c3507s2.j0();
                    }
                    C3474b.q(c3507s2, a2, C0876k.f14849f);
                    C3474b.q(c3507s2, l11, C0876k.f14848e);
                    C0872i c0872i = C0876k.f14850g;
                    if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                        AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
                    }
                    C3474b.q(c3507s2, c2, C0876k.f14847d);
                    Function2 content = savedCardRowItem.getContent();
                    if (content == null) {
                        c3507s2.W(-1037163641);
                    } else {
                        c3507s2.W(1767658426);
                        content.invoke(c3507s2, 0);
                    }
                    c3507s2.p(false);
                    if (pVar != null) {
                        c3507s2.W(-1037068253);
                        boolean f10 = c3507s2.f(pVar);
                        Object K9 = c3507s2.K();
                        W w6 = C3498n.f45850a;
                        if (f10 || K9 == w6) {
                            C1138d c1138d = pVar.f17848a;
                            InterfaceC4837r i11 = androidx.compose.foundation.layout.b.i(c1138d.f19884a, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f6, BitmapDescriptorFactory.HUE_RED, 11);
                            f6 = f6;
                            K9 = W9.p.a(pVar, C1138d.a(c1138d, i11, null, 126), null, 2);
                            c3507s2.g0(K9);
                        }
                        W9.p pVar2 = (W9.p) K9;
                        InterfaceC4837r i12 = androidx.compose.foundation.layout.b.i(c4834o, BitmapDescriptorFactory.HUE_RED, f6, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
                        boolean f11 = c3507s2.f(function1);
                        Object K10 = c3507s2.K();
                        if (f11 || K10 == w6) {
                            K10 = new C0164u0(6, function1);
                            c3507s2.g0(K10);
                        }
                        kc.d.e(designTokens, pVar2, this.f7635b, (Function1) K10, i12, str, null, c3507s2, DesignTokens.$stable | 24576, 64);
                    } else {
                        c3507s2.W(-1046445040);
                    }
                    c3507s2.p(false);
                    c3507s2.p(true);
                    c3507s2.p(false);
                } else {
                    C3507s c3507s3 = (C3507s) interfaceC3500o;
                    c3507s3.W(-18453087);
                    c3507s3.p(false);
                }
                break;
        }
        return Unit.INSTANCE;
    }

    public /* synthetic */ d(SavedCardRowItem savedCardRowItem, W9.p pVar, DesignTokens designTokens, boolean z5, Function1 function1, String str) {
        this.f7636c = savedCardRowItem;
        this.f7637d = pVar;
        this.f7638e = designTokens;
        this.f7635b = z5;
        this.f7639f = function1;
        this.f7640g = str;
    }
}
