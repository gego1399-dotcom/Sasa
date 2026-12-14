package M9;

import A0.C0070n;
import B.L0;
import I.AbstractC0467j;
import I.C0475s;
import I.g0;
import I.i0;
import I.r;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import V9.h;
import W9.p;
import Z9.g;
import aa.C1138d;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q1.AbstractC4629a;
import q1.q;
import q1.s;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final C4557b f10227a = new C4557b(false, -454147144, new a(0));

    public static final void a(B9.c styleProvider, C0070n iconTint, int i10, String str, String str2, InterfaceC4837r interfaceC4837r, InterfaceC3500o interfaceC3500o, int i11) {
        Intrinsics.d(styleProvider, "styleProvider");
        L8.a aVar = styleProvider.f1699d;
        Intrinsics.d(iconTint, "iconTint");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-696571188);
        int i12 = i11 | (c3507s.h(styleProvider) ? 4 : 2) | (c3507s.f(iconTint) ? 32 : 16) | (c3507s.d(i10) ? 256 : 128) | (c3507s.f(str) ? 2048 : 1024) | (c3507s.f(str2) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        if (c3507s.N(i12 & 1, (74899 & i12) != 74898)) {
            boolean f6 = c3507s.f(styleProvider) | ((i12 & 7168) == 2048);
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (f6 || K5 == w6) {
                g a2 = g.a((g) styleProvider.f1694L.getValue(), str, null, 14);
                K5 = new p((C1138d) aVar.a(a2), h.b(a2));
                c3507s.g0(K5);
            }
            p pVar = (p) K5;
            boolean f10 = c3507s.f(styleProvider) | ((57344 & i12) == 16384);
            Object K9 = c3507s.K();
            if (f10 || K9 == w6) {
                g a10 = g.a((g) styleProvider.f1704i.getValue(), str2, null, 14);
                K9 = new p((C1138d) aVar.a(a10), h.b(a10));
                c3507s.g0(K9);
            }
            p pVar2 = (p) K9;
            InterfaceC4837r d7 = interfaceC4837r.d(androidx.compose.foundation.layout.c.f20740a);
            i0 a11 = g0.a(AbstractC0467j.g(16), C4822c.f54980j, c3507s, 6);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d7);
            C0876k c0876k = InterfaceC0877l.f14859d0;
            c0876k.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d8 = q.d(c0876k, c3507s, a11, c3507s, l10);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                s.b(hashCode, c3507s, hashCode, d8);
            }
            C0872i c0872i = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i);
            C4834o c4834o = C4834o.f54997a;
            K0.c.c(Ol.d.G(i10, c3507s, (i12 >> 6) & 14), null, AbstractC4629a.b(androidx.compose.foundation.layout.c.g(c4834o, 24), O.g.a(4)), null, null, BitmapDescriptorFactory.HUE_RED, iconTint, c3507s, ((i12 << 15) & 3670016) | 48, 56);
            C0475s a12 = r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, c4834o);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i d10 = q.d(c0876k, c3507s, a12, c3507s, l11);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                s.b(hashCode2, c3507s, hashCode2, d10);
            }
            C3474b.q(c3507s, c4, c0872i);
            Ol.d.c(pVar.f17848a, pVar.f17849b, c3507s, 0);
            Ol.d.c(pVar2.f17848a, pVar2.f17849b, c3507s, 0);
            c3507s.p(true);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L0(styleProvider, iconTint, i10, str, str2, interfaceC4837r, i11);
        }
    }
}
