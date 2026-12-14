package M9;

import A0.C0070n;
import A0.M;
import B.L0;
import Ck.k;
import F.C0358t;
import F.Z;
import I.AbstractC0467j;
import I.C0462e;
import J9.m;
import O.f;
import V9.h;
import W9.p;
import Z9.g;
import aa.C1138d;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import com.talabat.R;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.W;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import t0.C4822c;
import t0.C4827h;
import t0.InterfaceC4837r;
import v9.n;
import vi.C5066c;

/* loaded from: classes3.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final List f10239a = CollectionsKt.listOf(new n(2131230876, R.string.cko_remember_me_modal_line1_subtitle, R.string.cko_remember_me_modal_line1_body), new n(2131230905, R.string.cko_remember_me_modal_line2_subtitle, R.string.cko_remember_me_modal_line2_body), new n(2131230900, R.string.cko_remember_me_modal_line3_subtitle, R.string.cko_remember_me_modal_line3_body));

    public static final void a(final B9.c styleProvider, final O8.a resourceProvider, final DesignTokens designTokens, final Function0 onButtonClick, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s;
        Intrinsics.d(styleProvider, "styleProvider");
        Intrinsics.d(resourceProvider, "resourceProvider");
        Intrinsics.d(onButtonClick, "onButtonClick");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-747088925);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.h(styleProvider) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s2.f(resourceProvider) : c3507s2.h(resourceProvider) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s2.f(designTokens) : c3507s2.h(designTokens) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.h(onButtonClick) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s2.f(interfaceC4837r) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        int i12 = i11;
        if (c3507s2.N(i12 & 1, (i12 & 9363) != 9362)) {
            int i13 = i12 & 896;
            boolean z5 = i13 == 256 || ((i12 & 512) != 0 && c3507s2.f(designTokens));
            Object K5 = c3507s2.K();
            W w6 = C3498n.f45850a;
            if (z5 || K5 == w6) {
                C0070n c0070n = new C0070n(M.d(Utils.INSTANCE.primaryColor(designTokens)), 5);
                c3507s2.g0(c0070n);
                K5 = c0070n;
            }
            final C0070n c0070n2 = (C0070n) K5;
            boolean z6 = i13 == 256 || ((i12 & 512) != 0 && c3507s2.f(designTokens));
            Object K9 = c3507s2.K();
            if (z6 || K9 == w6) {
                K9 = Utils.INSTANCE.toButtonShape(designTokens);
                c3507s2.g0(K9);
            }
            final f fVar = (f) K9;
            boolean f6 = c3507s2.f(styleProvider);
            Object K10 = c3507s2.K();
            if (f6 || K10 == w6) {
                L8.a aVar = styleProvider.f1699d;
                Lazy lazy = styleProvider.f1695M;
                K10 = new p((C1138d) aVar.a((g) lazy.getValue()), h.b((g) lazy.getValue()));
                c3507s2.g0(K10);
            }
            final p pVar = (p) K10;
            C4827h c4827h = C4822c.m;
            C0462e c0462e = AbstractC0467j.f6827c;
            boolean f10 = (i13 == 256 || ((i12 & 512) != 0 && c3507s2.h(designTokens))) | ((i12 & 112) == 32 || ((i12 & 64) != 0 && c3507s2.h(resourceProvider))) | c3507s2.f(c0070n2) | c3507s2.h(styleProvider) | ((i12 & 7168) == 2048) | c3507s2.f(fVar) | c3507s2.h(pVar);
            Object K11 = c3507s2.K();
            if (f10 || K11 == w6) {
                Function1 function1 = new Function1() { // from class: M9.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        K.h LazyColumn = (K.h) obj;
                        Intrinsics.d(LazyColumn, "$this$LazyColumn");
                        K.h.d(LazyColumn, b.f10227a);
                        C0070n c0070n3 = C0070n.this;
                        K.h.d(LazyColumn, new C4557b(true, -1459840273, new C0358t(5, c0070n3)));
                        List list = e.f10239a;
                        Z z10 = new Z(26);
                        LazyColumn.f8679a.b(list.size(), new C5066c(new k(1, z10, list), new I7.d(1, list), new C4557b(true, 802480018, new d(list, resourceProvider, styleProvider, c0070n3))));
                        K.h.d(LazyColumn, new C4557b(true, 355647216, new m(designTokens, onButtonClick, fVar, pVar, 1)));
                        return Unit.INSTANCE;
                    }
                };
                c3507s2.g0(function1);
                K11 = function1;
            }
            c3507s = c3507s2;
            Qb.a.a(interfaceC4837r, null, null, c0462e, c4827h, null, false, null, (Function1) K11, c3507s, ((i12 >> 12) & 14) | 221184, 462);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L0(styleProvider, resourceProvider, designTokens, onButtonClick, interfaceC4837r, i10, 4);
        }
    }
}
