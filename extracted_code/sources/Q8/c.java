package q8;

import G9.h;
import G9.i;
import G9.j;
import Gk.e;
import I.E;
import Ol.d;
import W9.p;
import a1.C1108h;
import aa.C1138d;
import ak.InterfaceC1186e;
import android.os.Build;
import android.view.ViewGroup;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import e0.AbstractC3106f1;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import sk.C4810f;
import t0.C4834o;
import ug.D;
import zk.C5431b;
import zk.C5434e;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f54313a = true;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.lang.String r21, t0.InterfaceC4837r r22, d1.M r23, java.lang.String r24, h0.InterfaceC3500o r25, int r26, int r27) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: q8.c.a(java.lang.String, t0.r, d1.M, java.lang.String, h0.o, int, int):void");
    }

    public static final void b(j jVar, G9.b bVar, DesignTokens designTokens, Function0 onClick, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        p pVar = bVar.f5685k;
        Intrinsics.d(onClick, "onClick");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-678694767);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(jVar) : c3507s.h(jVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(bVar) : c3507s.h(bVar) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.h(onClick) ? 2048 : 1024;
        }
        if (!c3507s.N(i11 & 1, (i11 & 1171) != 1170)) {
            c3507s.Q();
        } else if (jVar instanceof i) {
            c3507s.W(609367499);
            C1138d c1138d = pVar.f17848a;
            d.c(C1138d.a(c1138d, androidx.compose.foundation.layout.b.f(androidx.compose.foundation.a.e(androidx.compose.foundation.layout.b.e(androidx.compose.ui.platform.a.a(c1138d.f19884a, "rm_stored_card_auth_change"), 6), null, new C1108h(0), onClick, 11), 8, 2), null, 126), pVar.f17849b, c3507s, 0);
            c3507s.p(false);
        } else {
            if (!(jVar instanceof h)) {
                c3507s.W(609366053);
                c3507s.p(false);
                throw new NoWhenBranchMatchedException();
            }
            c3507s.W(609391002);
            AbstractC3106f1.d(onClick, androidx.compose.ui.platform.a.a(C4834o.f54997a, "rm_stored_card_auth_close"), false, null, p0.h.d(531612755, new D9.d(designTokens, 1), c3507s), c3507s, ((i11 >> 9) & 14) | 196656, 28);
            c3507s.p(false);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new E(jVar, bVar, designTokens, onClick, i10, 9);
        }
    }

    public static D c(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        boolean booleanValue = ((Boolean) obj2).booleanValue();
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.navideck.universal_ble.PeripheralCharacteristic>");
        return new D((String) obj, (List) obj3, booleanValue);
    }

    public static final String d(InterfaceC1186e classDescriptor, String str) {
        String internalName;
        Intrinsics.d(classDescriptor, "classDescriptor");
        String str2 = Zj.d.f19336a;
        C5434e i10 = e.g(classDescriptor).i();
        Intrinsics.c(i10, "fqNameSafe.toUnsafe()");
        C5431b f6 = Zj.d.f(i10);
        if (f6 != null) {
            internalName = Hk.b.b(f6).e();
            Intrinsics.c(internalName, "byClassId(it).internalName");
        } else {
            internalName = q7.c.b(classDescriptor, C4810f.f54921d);
        }
        Intrinsics.d(internalName, "internalName");
        return internalName + '.' + str;
    }

    public static void e(ViewGroup viewGroup, boolean z5) {
        if (Build.VERSION.SDK_INT >= 29) {
            y4.E.b(viewGroup, z5);
        } else if (f54313a) {
            try {
                y4.E.b(viewGroup, z5);
            } catch (NoSuchMethodError unused) {
                f54313a = false;
            }
        }
    }
}
