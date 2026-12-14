package com.deliveryhero.adtechsdk.presentation;

import B.C0155p0;
import J9.k;
import T0.C0929t0;
import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p0.C4557b;
import t0.C4834o;
import t0.InterfaceC4837r;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lt0/r;", "modifier", "Lkotlin/Function0;", "", RemoteMessageConst.Notification.CONTENT, "AdViewabilityBoundary", "(Lt0/r;Lkotlin/jvm/functions/Function2;Lh0/o;II)V", "adtechsdk-compose_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AdViewabilityBoundaryKt {
    public static final void AdViewabilityBoundary(InterfaceC4837r interfaceC4837r, Function2 content, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(content, "content");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1366886756);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= c3507s.h(content) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && c3507s.z()) {
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
        } else {
            if (i13 != 0) {
                interfaceC4837r = C4834o.f54997a;
            }
            c3507s.W(5004770);
            boolean z5 = (i12 & 112) == 32;
            Object K5 = c3507s.K();
            if (z5 || K5 == C3498n.f45850a) {
                K5 = new C0155p0(1, content);
                c3507s.g0(K5);
            }
            c3507s.p(false);
            InterfaceC4837r interfaceC4837r3 = interfaceC4837r;
            androidx.compose.ui.viewinterop.a.a((Function1) K5, interfaceC4837r3, null, c3507s, (i12 << 3) & 112, 4);
            interfaceC4837r2 = interfaceC4837r3;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new k(interfaceC4837r2, content, i10, i11, 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final C0929t0 AdViewabilityBoundary$lambda$2$lambda$1(final Function2 function2, Context context) {
        Intrinsics.d(context, "context");
        C0929t0 c0929t0 = new C0929t0(context);
        c0929t0.setContent(new C4557b(true, 1447665063, new Function2() { // from class: com.deliveryhero.adtechsdk.presentation.AdViewabilityBoundaryKt$AdViewabilityBoundary$1$1$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((InterfaceC3500o) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(InterfaceC3500o interfaceC3500o, int i10) {
                if ((i10 & 3) == 2) {
                    C3507s c3507s = (C3507s) interfaceC3500o;
                    if (c3507s.z()) {
                        c3507s.Q();
                        return;
                    }
                }
                Function2.this.invoke(interfaceC3500o, 0);
            }
        }));
        return c0929t0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdViewabilityBoundary$lambda$3(InterfaceC4837r interfaceC4837r, Function2 function2, int i10, int i11, InterfaceC3500o interfaceC3500o, int i12) {
        AdViewabilityBoundary(interfaceC4837r, function2, interfaceC3500o, C3474b.t(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
