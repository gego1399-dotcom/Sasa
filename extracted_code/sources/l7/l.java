package l7;

import A.t0;
import B.AbstractC0130d;
import B.C0174z0;
import D.I;
import D.J;
import I.C0458a;
import I.C0460c;
import I.q0;
import I.s0;
import Rj.InterfaceC0851g;
import T0.G0;
import V3.L;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.checkout.address.model.AddressEditScreenStyle;
import com.checkout.address.model.ButtonViewItem;
import com.checkout.components.ui.utils.extensions.Utils;
import e0.AbstractC3121k1;
import e0.C3090a0;
import e0.G1;
import e0.I1;
import f7.C3280a;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3500o;
import h0.W;
import j7.AbstractC3928a;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import t0.AbstractC4820a;

/* loaded from: classes3.dex */
public abstract class l {
    public static final void a(L navController, C3280a viewModel, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s;
        AddressEditScreenStyle addressEditScreenStyle;
        W9.p pVar;
        W w6;
        Intrinsics.d(navController, "navController");
        Intrinsics.d(viewModel, "viewModel");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-453518152);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.h(navController) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.h(viewModel) ? 32 : 16;
        }
        if (c3507s2.N(i11 & 1, (i11 & 19) != 18)) {
            Context context = (Context) c3507s2.j(AndroidCompositionLocals_androidKt.f21099b);
            InterfaceC3475b0 b7 = androidx.compose.runtime.d.b(viewModel.f44592L, c3507s2, 0);
            InterfaceC3475b0 b8 = androidx.compose.runtime.d.b(viewModel.f44589I, c3507s2, 0);
            W9.p pVar2 = viewModel.f44595z;
            ButtonViewItem buttonViewItem = viewModel.f44594y;
            ArrayList arrayList = viewModel.f44586F;
            boolean z5 = b8.getValue() == AbstractC3928a.f49941b;
            boolean booleanValue = ((Boolean) b7.getValue()).booleanValue();
            AddressEditScreenStyle addressEditScreenStyle2 = viewModel.f44584D;
            boolean h6 = c3507s2.h(viewModel);
            Object K5 = c3507s2.K();
            W w10 = C3498n.f45850a;
            if (h6 || K5 == w10) {
                addressEditScreenStyle = addressEditScreenStyle2;
                pVar = pVar2;
                w6 = w10;
                J j10 = new J(2, viewModel, C3280a.class, "onFieldValueChange", "onFieldValueChange(ILjava/lang/String;)V", 0, 2);
                c3507s2.g0(j10);
                K5 = j10;
            } else {
                addressEditScreenStyle = addressEditScreenStyle2;
                pVar = pVar2;
                w6 = w10;
            }
            InterfaceC0851g interfaceC0851g = (InterfaceC0851g) K5;
            boolean h10 = c3507s2.h(viewModel);
            Object K9 = c3507s2.K();
            if (h10 || K9 == w6) {
                I i12 = new I(0, viewModel, C3280a.class, "onConfirmButtonClick", "onConfirmButtonClick()V", 0, 21);
                c3507s2.g0(i12);
                K9 = i12;
            }
            InterfaceC0851g interfaceC0851g2 = (InterfaceC0851g) K9;
            boolean h11 = c3507s2.h(context);
            Object K10 = c3507s2.K();
            if (h11 || K10 == w6) {
                K10 = new com.deliveryhero.perseus.e(17, context);
                c3507s2.g0(K10);
            }
            Function0 function0 = (Function0) K10;
            boolean h12 = c3507s2.h(navController);
            Object K11 = c3507s2.K();
            if (h12 || K11 == w6) {
                K11 = new J9.n(navController, 1);
                c3507s2.g0(K11);
            }
            Function1 function1 = (Function1) K11;
            boolean h13 = c3507s2.h(navController);
            Object K12 = c3507s2.K();
            if (h13 || K12 == w6) {
                K12 = new I9.a(navController, 9);
                c3507s2.g0(K12);
            }
            c3507s = c3507s2;
            b(pVar, buttonViewItem, function0, function1, (Function0) K12, booleanValue, z5, arrayList, (Function2) interfaceC0851g, (Function0) interfaceC0851g2, addressEditScreenStyle, c3507s, 0, W9.q.f17850f | Z9.a.f19170j);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(navController, viewModel, i10, 14);
        }
    }

    public static final void b(W9.p pVar, ButtonViewItem buttonViewItem, Function0 function0, Function1 function1, Function0 function02, boolean z5, boolean z6, List list, Function2 function2, Function0 function03, AddressEditScreenStyle addressEditScreenStyle, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        Function0 function04;
        List list2;
        Function2 function22;
        int i13;
        C3507s c3507s;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-950591049);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c3507s2.f(pVar) : c3507s2.h(pVar) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= (i10 & 64) == 0 ? c3507s2.f(buttonViewItem) : c3507s2.h(buttonViewItem) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s2.h(function0) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c3507s2.h(function1) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            function04 = function02;
            i12 |= c3507s2.h(function04) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        } else {
            function04 = function02;
        }
        if ((196608 & i10) == 0) {
            i12 |= c3507s2.g(z5) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c3507s2.g(z6) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            list2 = list;
            i12 |= c3507s2.h(list2) ? 8388608 : 4194304;
        } else {
            list2 = list;
        }
        if ((100663296 & i10) == 0) {
            function22 = function2;
            i12 |= c3507s2.h(function22) ? 67108864 : 33554432;
        } else {
            function22 = function2;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= c3507s2.h(function03) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | ((i11 & 8) == 0 ? c3507s2.f(addressEditScreenStyle) : c3507s2.h(addressEditScreenStyle) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if (c3507s2.N(i12 & 1, ((i12 & 306783379) == 306783378 && (i13 & 3) == 2) ? false : true)) {
            float f6 = I1.f43247a;
            Km.f fVar = new Km.f(e0.r.e(c3507s2), AbstractC0130d.i(400.0f, null, 5), t0.a(c3507s2), G1.f43228c, 10);
            WeakHashMap weakHashMap = q0.f6868v;
            C0458a c0458a = C0460c.e(c3507s2).f6871c;
            c3507s = c3507s2;
            AbstractC3121k1.a(androidx.compose.ui.input.nestedscroll.a.a(androidx.compose.ui.platform.a.a(AbstractC4820a.a(androidx.compose.foundation.layout.c.f20741b, G0.f15252a, new s0(1)), (String) pVar.f17849b.f18696a.getValue()), (C3090a0) fVar.f9364f, null), p0.h.d(594618747, new G7.a(pVar, function0, fVar, addressEditScreenStyle, 8), c3507s2), p0.h.d(36634684, new W7.n(c0458a.e().f6920d > 0, buttonViewItem, function03), c3507s2), null, null, 0, Utils.INSTANCE.m15toComposeColorvNxB06k(addressEditScreenStyle.getContainerColor()), 0L, null, p0.h.d(-439551866, new R9.d(list2, function22, function1, z5, function04, addressEditScreenStyle, z6), c3507s2), c3507s, 805306800, 440);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new J9.p(pVar, buttonViewItem, function0, function1, function02, z5, z6, list, function2, function03, addressEditScreenStyle, i10, i11);
        }
    }
}
