package com.checkout.components.wallet.ui;

import A.AbstractC0032a;
import I.AbstractC0467j;
import I.C0475s;
import I.r;
import Rj.J;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import androidx.compose.runtime.d;
import com.checkout.components.interfaces.model.PaymentState;
import com.checkout.components.interfaces.model.extensions.PaymentStateExtensionsKt;
import com.checkout.components.wallet.ui.PayButtonViewKt;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e0.E1;
import ff.EnumC3307a;
import ff.EnumC3308b;
import gl.j0;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

@Metadata(d1 = {"\u0000.\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aO\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012²\u0006\f\u0010\u0011\u001a\u00020\u00038\nX\u008a\u0084\u0002"}, d2 = {"", "allowedPaymentMethods", "Lgl/j0;", "Lcom/checkout/components/interfaces/model/PaymentState;", "paymentStateFlow", "LA0/u;", "errorTextColor", "Lkotlin/Function0;", "", "onClick", "Lff/a;", "buttonTheme", "Lff/b;", "buttonType", "PayButtonView-FU0evQE", "(Ljava/lang/String;Lgl/j0;JLkotlin/jvm/functions/Function0;Lff/a;Lff/b;Lh0/o;II)V", "PayButtonView", "state", "wallet_standardRelease"}, k = 2, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class PayButtonViewKt {
    /* renamed from: PayButtonView-FU0evQE, reason: not valid java name */
    public static final void m16PayButtonViewFU0evQE(final String allowedPaymentMethods, final j0 paymentStateFlow, final long j10, final Function0<Unit> onClick, EnumC3307a enumC3307a, EnumC3308b enumC3308b, InterfaceC3500o interfaceC3500o, final int i10, final int i11) {
        int i12;
        final EnumC3307a enumC3307a2;
        C3507s c3507s;
        final EnumC3308b enumC3308b2;
        boolean z5;
        Intrinsics.d(allowedPaymentMethods, "allowedPaymentMethods");
        Intrinsics.d(paymentStateFlow, "paymentStateFlow");
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-966448268);
        if ((i10 & 6) == 0) {
            i12 = (c3507s2.f(allowedPaymentMethods) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s2.h(paymentStateFlow) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s2.e(j10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c3507s2.h(onClick) ? 2048 : 1024;
        }
        int i13 = i11 & 16;
        if (i13 != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= c3507s2.d(enumC3307a == null ? -1 : enumC3307a.ordinal()) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        int i14 = i11 & 32;
        if (i14 != 0) {
            i12 |= 196608;
        } else if ((196608 & i10) == 0) {
            i12 |= c3507s2.d(enumC3308b != null ? enumC3308b.ordinal() : -1) ? 131072 : 65536;
        }
        int i15 = i12;
        if (c3507s2.N(i15 & 1, (74899 & i15) != 74898)) {
            EnumC3307a enumC3307a3 = i13 != 0 ? EnumC3307a.Dark : enumC3307a;
            EnumC3308b enumC3308b3 = i14 != 0 ? EnumC3308b.Buy : enumC3308b;
            int i16 = i15 >> 3;
            InterfaceC3475b0 b7 = d.b(paymentStateFlow, c3507s2, i16 & 14);
            FillElement fillElement = c.f20740a;
            C0475s a2 = r.a(AbstractC0467j.f6827c, C4822c.m, c3507s2, 0);
            int hashCode = Long.hashCode(c3507s2.f45926T);
            InterfaceC3489i0 l10 = c3507s2.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, fillElement);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s2.Z();
            if (c3507s2.f45925S) {
                c3507s2.k(c0874j);
            } else {
                c3507s2.j0();
            }
            C3474b.q(c3507s2, a2, C0876k.f14849f);
            C3474b.q(c3507s2, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i);
            }
            C3474b.q(c3507s2, c2, C0876k.f14847d);
            EnumC3307a enumC3307a4 = enumC3307a3;
            J.c(onClick, allowedPaymentMethods, c.d(fillElement, 44, BitmapDescriptorFactory.HUE_RED, 2), enumC3307a4, enumC3308b3, BitmapDescriptorFactory.HUE_RED, !PaymentStateExtensionsKt.isInProgressOrCompleted((PaymentState) b7.getValue()), c3507s2, ((i15 >> 9) & 14) | 384 | ((i15 << 3) & 112) | (i16 & 7168) | (i16 & 57344));
            PaymentState paymentState = (PaymentState) b7.getValue();
            PaymentState.Declined declined = paymentState instanceof PaymentState.Declined ? (PaymentState.Declined) paymentState : null;
            String reason = declined != null ? declined.getReason() : null;
            if (reason == null) {
                c3507s2.W(-1816486441);
                c3507s2.p(false);
                z5 = true;
            } else {
                c3507s2.W(-1816486440);
                z5 = true;
                E1.b(reason, b.i(C4834o.f54997a, BitmapDescriptorFactory.HUE_RED, 12, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13), j10, 0L, 0L, 0L, 0, false, 0, 0, null, null, c3507s2, (i15 & 896) | 48, 131064);
                c3507s2.p(false);
            }
            c3507s2.p(z5);
            enumC3307a2 = enumC3307a4;
            c3507s = c3507s2;
            enumC3308b2 = enumC3308b3;
        } else {
            c3507s2.Q();
            enumC3307a2 = enumC3307a;
            c3507s = c3507s2;
            enumC3308b2 = enumC3308b;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: ja.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit a10;
                    int intValue = ((Integer) obj2).intValue();
                    a10 = PayButtonViewKt.a(allowedPaymentMethods, paymentStateFlow, j10, onClick, enumC3307a2, enumC3308b2, i10, i11, (InterfaceC3500o) obj, intValue);
                    return a10;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit a(String str, j0 j0Var, long j10, Function0 function0, EnumC3307a enumC3307a, EnumC3308b enumC3308b, int i10, int i11, InterfaceC3500o interfaceC3500o, int i12) {
        m16PayButtonViewFU0evQE(str, j0Var, j10, function0, enumC3307a, enumC3308b, interfaceC3500o, C3474b.t(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
