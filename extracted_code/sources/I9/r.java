package I9;

import B.C0174z0;
import J9.u;
import J9.v;
import com.checkout.components.interfaces.model.CardMetadata;
import com.checkout.components.rememberme.di.DiComponent;
import com.checkout.components.rememberme.model.CustomerInfo;
import com.checkout.components.ui.model.CardScheme;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.auth.AbstractC2093y;
import gl.l0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import qd.AbstractC4660e;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final DiComponent f7725a;

    public r(DiComponent diComponent) {
        this.f7725a = diComponent;
    }

    public final void ImplicitConsentFieldsView(CustomerInfo customerInfo, Function0<Unit> onExistingAccountDetected, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        Intrinsics.d(onExistingAccountDetected, "onExistingAccountDetected");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1061088552);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c3507s.f(customerInfo) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s.h(onExistingAccountDetected) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= (i10 & 512) == 0 ? c3507s.f(this) : c3507s.h(this) ? 256 : 128;
        }
        if (c3507s.N(i12 & 1, (i12 & 147) != 146)) {
            if (i13 != 0) {
                customerInfo = null;
            }
            b(customerInfo, true, c3507s, (i12 & 14) | 48 | (i12 & 896));
            AbstractC2083t.a(this.f7725a, onExistingAccountDetected, c3507s, i12 & 112);
        } else {
            c3507s.Q();
        }
        CustomerInfo customerInfo2 = customerInfo;
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new n(this, customerInfo2, onExistingAccountDetected, i10, i11);
        }
    }

    public final void ImplicitConsentTermsView(boolean z5, Function0<Unit> onOptOutClick, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Intrinsics.d(onOptOutClick, "onOptOutClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1044637746);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.g(z5) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(onOptOutClick) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(this) : c3507s.h(this) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            ImplicitConsentTermsView(z5, onOptOutClick, true, c3507s, (i11 & 14) | 384 | (i11 & 112) | ((i11 << 3) & 7168));
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new o(this, z5, onOptOutClick, i10, 0);
        }
    }

    public final void RememberMeView(InterfaceC4837r interfaceC4837r, final Function2 alternativeView, final Function2 addCardView, final Kj.o onSubmitNewCard, final Function2 onSendCardMetaDataRequest, final Function0<Boolean> isTokenizationInProgress, final Function0<CardMetadata> rememberMeAddCardMetadataProvider, InterfaceC3500o interfaceC3500o, final int i10, final int i11) {
        int i12;
        C3507s c3507s;
        final InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(alternativeView, "alternativeView");
        Intrinsics.d(addCardView, "addCardView");
        Intrinsics.d(onSubmitNewCard, "onSubmitNewCard");
        Intrinsics.d(onSendCardMetaDataRequest, "onSendCardMetaDataRequest");
        Intrinsics.d(isTokenizationInProgress, "isTokenizationInProgress");
        Intrinsics.d(rememberMeAddCardMetadataProvider, "rememberMeAddCardMetadataProvider");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1616958008);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c3507s2.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s2.h(alternativeView) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s2.h(addCardView) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c3507s2.h(onSubmitNewCard) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c3507s2.h(onSendCardMetaDataRequest) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i12 |= c3507s2.h(isTokenizationInProgress) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c3507s2.h(rememberMeAddCardMetadataProvider) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= (16777216 & i10) == 0 ? c3507s2.f(this) : c3507s2.h(this) ? 8388608 : 4194304;
        }
        if (c3507s2.N(i12 & 1, (4793491 & i12) != 4793490)) {
            if (i13 != 0) {
                interfaceC4837r = C4834o.f54997a;
            }
            int i14 = i12 & 14;
            int i15 = i12 << 3;
            c3507s = c3507s2;
            InterfaceC4837r interfaceC4837r3 = interfaceC4837r;
            Mj.a.e(interfaceC4837r3, this.f7725a, alternativeView, addCardView, onSubmitNewCard, onSendCardMetaDataRequest, isTokenizationInProgress, rememberMeAddCardMetadataProvider, c3507s, i14 | (i15 & 896) | (i15 & 7168) | (57344 & i15) | (458752 & i15) | (3670016 & i15) | (i15 & 29360128));
            interfaceC4837r2 = interfaceC4837r3;
        } else {
            c3507s = c3507s2;
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: I9.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    r.this.RememberMeView(interfaceC4837r2, alternativeView, addCardView, onSubmitNewCard, onSendCardMetaDataRequest, isTokenizationInProgress, rememberMeAddCardMetadataProvider, (InterfaceC3500o) obj, C3474b.t(i10 | 1), i11);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public final void SaveCardView(CustomerInfo customerInfo, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        CustomerInfo customerInfo2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(350089263);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c3507s.f(customerInfo) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= (i10 & 64) == 0 ? c3507s.f(this) : c3507s.h(this) ? 32 : 16;
        }
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            CustomerInfo customerInfo3 = i13 != 0 ? null : customerInfo;
            a(customerInfo3, c3507s, (i12 & 14) | ((i12 << 3) & 896));
            io.sentry.config.a.l(this.f7725a, null, c3507s, 0, 2);
            customerInfo2 = customerInfo3;
        } else {
            c3507s.Q();
            customerInfo2 = customerInfo;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new m(this, customerInfo2, i10, i11, 0);
        }
    }

    public final void StoredCardAuthenticationView(String str, CardScheme cardScheme, boolean z5, Function0<Unit> onChangeClick, Function0<Unit> onContinueWithoutSavedDetailsClick, Function1<? super String, Unit> onAuthenticated, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s;
        Intrinsics.d(onChangeClick, "onChangeClick");
        Intrinsics.d(onContinueWithoutSavedDetailsClick, "onContinueWithoutSavedDetailsClick");
        Intrinsics.d(onAuthenticated, "onAuthenticated");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1035950756);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.f(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.d(cardScheme == null ? -1 : cardScheme.ordinal()) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.g(z5) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.h(onChangeClick) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s2.h(onContinueWithoutSavedDetailsClick) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s2.h(onAuthenticated) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= (2097152 & i10) == 0 ? c3507s2.f(this) : c3507s2.h(this) ? 1048576 : 524288;
        }
        if (c3507s2.N(i11 & 1, (599187 & i11) != 599186)) {
            c3507s = c3507s2;
            AbstractC4660e.a(this.f7725a, str, cardScheme, z5, onChangeClick, onContinueWithoutSavedDetailsClick, onAuthenticated, c3507s, (i11 << 3) & 4194288);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new p(this, str, cardScheme, z5, onChangeClick, onContinueWithoutSavedDetailsClick, onAuthenticated, i10, 0);
        }
    }

    public final void StoredCardConsentFooterView(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1255204084);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(this) : c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            kotlin.jvm.internal.j.g(this.f7725a, c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new l(this, i10, 1);
        }
    }

    public final void StoredCardExplicitConsentView(CustomerInfo customerInfo, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1381265703);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c3507s.f(customerInfo) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= (i10 & 64) == 0 ? c3507s.f(this) : c3507s.h(this) ? 32 : 16;
        }
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            if (i13 != 0) {
                customerInfo = null;
            }
            StoredCardExplicitConsentView(customerInfo, true, (InterfaceC3500o) c3507s, (i12 & 14) | 48 | ((i12 << 3) & 896));
        } else {
            c3507s.Q();
        }
        CustomerInfo customerInfo2 = customerInfo;
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new m(this, customerInfo2, i10, i11, 1);
        }
    }

    public final void StoredCardListConsentFooterView(InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1871069322);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(this) : c3507s.h(this) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            kotlin.jvm.internal.j.i(this.f7725a, c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new l(this, i10, 0);
        }
    }

    public final void a(CustomerInfo customerInfo, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(859536506);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(customerInfo) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i12 = i11 | 48;
        if ((i10 & 384) == 0) {
            i12 |= (i10 & 512) == 0 ? c3507s.f(this) : c3507s.h(this) ? 256 : 128;
        }
        if (c3507s.N(i12 & 1, (i12 & 147) != 146)) {
            boolean f6 = ((i12 & 14) == 4) | c3507s.f(this.f7725a) | ((i12 & 112) == 32);
            Object K5 = c3507s.K();
            if (f6 || K5 == C3498n.f45850a) {
                v saveCardViewStateRepository = this.f7725a.saveCardViewStateRepository();
                K5 = saveCardViewStateRepository.a(customerInfo, false);
                l0 l0Var = saveCardViewStateRepository.f8410g;
                l0Var.getClass();
                l0Var.j(null, K5);
                saveCardViewStateRepository.f8411h = new Pair(customerInfo, false);
                c3507s.g0(K5);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(this, customerInfo, i10, 1);
        }
    }

    public final void b(CustomerInfo customerInfo, boolean z5, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1491133517);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(customerInfo) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.g(z5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(this) : c3507s.h(this) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            boolean f6 = ((i11 & 14) == 4) | c3507s.f(this.f7725a) | ((i11 & 112) == 32);
            Object K5 = c3507s.K();
            if (f6 || K5 == C3498n.f45850a) {
                v saveCardViewStateRepository = this.f7725a.saveCardViewStateRepository();
                Pair pair = saveCardViewStateRepository.f8411h;
                l0 l0Var = saveCardViewStateRepository.f8410g;
                if (Intrinsics.areEqual(pair, new Pair(customerInfo, Boolean.valueOf(z5)))) {
                    K5 = (u) l0Var.getValue();
                } else {
                    K5 = saveCardViewStateRepository.a(customerInfo, z5);
                    l0Var.getClass();
                    l0Var.j(null, K5);
                    saveCardViewStateRepository.f8411h = new Pair(customerInfo, Boolean.valueOf(z5));
                }
                c3507s.g0(K5);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new k(this, customerInfo, z5, i10, 0);
        }
    }

    public final void ImplicitConsentTermsView(boolean z5, Function0<Unit> onOptOutClick, boolean z6, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        Intrinsics.d(onOptOutClick, "onOptOutClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-202561194);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.g(z5) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(onOptOutClick) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.g(z6) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(this) : c3507s.h(this) ? 2048 : 1024;
        }
        if (c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            AbstractC2093y.b(this.f7725a, z5, onOptOutClick, z6, c3507s, (i11 << 3) & 8176);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new j(this, z5, onOptOutClick, z6, i10, 0);
        }
    }

    public final void StoredCardExplicitConsentView(CustomerInfo customerInfo, boolean z5, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(619919613);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(customerInfo) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.g(z5) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(this) : c3507s.h(this) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            b(customerInfo, z5, c3507s, i11 & 1022);
            io.sentry.config.a.o(this.f7725a, c3507s, 0);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new k(this, customerInfo, z5, i10, 1);
        }
    }
}
