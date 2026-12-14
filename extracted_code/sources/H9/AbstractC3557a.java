package h9;

import A.AbstractC0032a;
import A0.C0070n;
import I.AbstractC0467j;
import I.C0475s;
import I.g0;
import I.i0;
import I.r;
import J9.f;
import O.g;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import am.C1213b;
import am.h;
import c9.m;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d9.AbstractC2870b;
import h0.C3474b;
import h0.C3497m0;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q1.AbstractC4629a;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* renamed from: h9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3557a {

    /* renamed from: a, reason: collision with root package name */
    public static final C4557b f46171a = new C4557b(false, 1676766272, new M9.a(2));

    public static final void a(InterfaceC4837r interfaceC4837r, c9.c designTokens, C1213b icon, String subtitle, String body, InterfaceC3500o interfaceC3500o, int i10) {
        InterfaceC4837r interfaceC4837r2;
        Intrinsics.d(designTokens, "designTokens");
        m mVar = designTokens.f23614b;
        Intrinsics.d(icon, "icon");
        Intrinsics.d(subtitle, "subtitle");
        Intrinsics.d(body, "body");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-782733200);
        int i11 = i10 | 6 | (c3507s.f(designTokens) ? 32 : 16) | (c3507s.f(icon) ? 256 : 128) | (c3507s.f(subtitle) ? 2048 : 1024) | (c3507s.f(body) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
        if (c3507s.N(i11 & 1, (i11 & 9363) != 9362)) {
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r i12 = androidx.compose.foundation.layout.b.i(c4834o, BitmapDescriptorFactory.HUE_RED, 32, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 13);
            InterfaceC4837r d7 = i12.d(androidx.compose.foundation.layout.c.f20740a);
            i0 a2 = g0.a(AbstractC0467j.g(16), C4822c.f54980j, c3507s, 6);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, d7);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i c0872i = C0876k.f14849f;
            C3474b.q(c3507s, a2, c0872i);
            C0872i c0872i2 = C0876k.f14848e;
            C3474b.q(c3507s, l10, c0872i2);
            C0872i c0872i3 = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i3);
            }
            C0872i c0872i4 = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i4);
            K0.c.c(h.a(icon, c3507s, (i11 >> 6) & 14), null, AbstractC4629a.b(androidx.compose.foundation.layout.c.g(c4834o, 24), g.a(4)), null, null, BitmapDescriptorFactory.HUE_RED, new C0070n(AbstractC2870b.g(designTokens), 5), c3507s, 48, 56);
            c3507s = c3507s;
            C0475s a10 = r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
            int hashCode2 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l11 = c3507s.l();
            InterfaceC4837r c4 = AbstractC4820a.c(c3507s, c4834o);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a10, c0872i);
            C3474b.q(c3507s, l11, c0872i2);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                AbstractC0032a.k(hashCode2, c3507s, hashCode2, c0872i3);
            }
            C3474b.q(c3507s, c4, c0872i4);
            com.bumptech.glide.d.d(null, AbstractC2870b.g(designTokens), mVar.f23645a, subtitle, 0, null, c3507s, i11 & 7168, 49);
            com.bumptech.glide.d.d(null, AbstractC2870b.h(designTokens), mVar.f23650f, body, 0, null, c3507s, (i11 >> 3) & 7168, 49);
            c3507s.p(true);
            c3507s.p(true);
            interfaceC4837r2 = i12;
        } else {
            c3507s.Q();
            interfaceC4837r2 = interfaceC4837r;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new f(interfaceC4837r2, designTokens, icon, subtitle, body, i10);
        }
    }
}
