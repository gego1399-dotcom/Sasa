package im;

import A.AbstractC0032a;
import A.t0;
import B.AbstractC0130d;
import B5.A;
import B5.K;
import C2.P;
import C5.q;
import D9.i;
import E3.j;
import Fi.C0382g;
import Hh.p;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0475s;
import I.b0;
import I.c0;
import I.h0;
import I.s0;
import J9.s;
import Kj.n;
import Km.f;
import P.W;
import Q0.M;
import R6.o;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import S4.l;
import T0.G0;
import W9.m;
import Wk.InterfaceC1044e;
import am.y;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.room.I;
import ci.C1633k0;
import ci.C1643p0;
import ci.EnumC1650t0;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.paymentmethods.core.savedcard.model.SavedCardRowItem;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import d9.AbstractC2870b;
import d9.C2876h;
import de.C2951b;
import de.C2957h;
import de.F;
import e0.AbstractC3121k1;
import e0.C3090a0;
import e0.H1;
import e0.I1;
import ec.u;
import ge.InterfaceC3372a;
import gk.C3406a;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h1.C3522a;
import h1.C3531j;
import h1.t;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import jc.g;
import ji.C3955e;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import lc.C4151b;
import le.r;
import lk.e;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.xmlpull.v1.XmlPullParser;
import p0.C4557b;
import p0.h;
import q1.AbstractC4630b;
import q1.C4631c;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static Class f47267a;

    /* renamed from: b, reason: collision with root package name */
    public static Method f47268b;

    /* renamed from: c, reason: collision with root package name */
    public static Method f47269c;

    /* renamed from: d, reason: collision with root package name */
    public static Method f47270d;

    /* renamed from: e, reason: collision with root package name */
    public static Boolean f47271e;

    /* renamed from: f, reason: collision with root package name */
    public static C3406a f47272f;

    /* renamed from: g, reason: collision with root package name */
    public static u f47273g;

    public static final String A(InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.j(AndroidCompositionLocals_androidKt.f21098a);
        return ((Context) c3507s.j(AndroidCompositionLocals_androidKt.f21099b)).getResources().getString(i10);
    }

    public static String B(InterfaceC1044e interfaceC1044e, e eVar) {
        if (interfaceC1044e.b(eVar)) {
            return null;
        }
        return interfaceC1044e.getDescription();
    }

    public static boolean C(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 3 && xmlPullParser.getName().equals(str);
    }

    public static boolean D(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    public static boolean E(double d7) {
        return Math.getExponent(d7) <= 1023;
    }

    public static boolean F(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getEventType() == 2 && xmlPullParser.getName().equals(str);
    }

    public static boolean G(LayoutNode layoutNode) {
        Boolean bool = f47271e;
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return layoutNode.getOuterCoordinator$ui().X0();
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Method method = y().f45490b;
            Intrinsics.checkNotNull(method);
            Object invoke = method.invoke(layoutNode, null);
            Intrinsics.b(invoke, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            return ((NodeCoordinator) invoke).X0();
        }
        if (bool != null) {
            throw new NoWhenBranchMatchedException();
        }
        try {
            boolean X02 = layoutNode.getOuterCoordinator$ui().X0();
            f47271e = bool2;
            return X02;
        } catch (NoSuchMethodError unused) {
            f47271e = Boolean.TRUE;
            Method method2 = y().f45490b;
            Intrinsics.checkNotNull(method2);
            Object invoke2 = method2.invoke(layoutNode, null);
            Intrinsics.b(invoke2, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            return ((NodeCoordinator) invoke2).X0();
        }
    }

    public static void H(int i10, int i11, K k10) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        ((p) k10.f1509b).setMeasuredDimension(Math.max(size, mode == 0 ? 1 : 0), Math.max(View.MeasureSpec.getSize(i11), View.MeasureSpec.getMode(i11) == 0 ? 1 : 0));
    }

    public static j I(int i10, long[] jArr, int[] iArr, long j10) {
        int[] iArr2 = iArr;
        int i11 = JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE / i10;
        int i12 = 0;
        int i13 = 0;
        for (int i14 : iArr2) {
            i13 += P.g(i14, i11);
        }
        long[] jArr2 = new long[i13];
        int[] iArr3 = new int[i13];
        long[] jArr3 = new long[i13];
        int[] iArr4 = new int[i13];
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i12 < iArr2.length) {
            int i19 = iArr2[i12];
            long j11 = jArr[i12];
            while (i19 > 0) {
                int min = Math.min(i11, i19);
                jArr2[i17] = j11;
                int i20 = i10 * min;
                iArr3[i17] = i20;
                i16 += i20;
                i18 = Math.max(i18, i20);
                jArr3[i17] = i15 * j10;
                iArr4[i17] = 1;
                j11 += iArr3[i17];
                i15 += min;
                i19 -= min;
                i17++;
                i11 = i11;
            }
            i12++;
            iArr2 = iArr;
        }
        return new j(jArr2, iArr3, i18, jArr3, iArr4, j10 * i15, i16);
    }

    public static Object J(Object obj, io.sentry.config.a aVar, HashMap hashMap) {
        if (!(obj instanceof Map)) {
            return obj;
        }
        Map map = (Map) obj;
        if (map.containsKey(".sv")) {
            Object obj2 = map.get(".sv");
            Object obj3 = null;
            obj3 = null;
            obj3 = null;
            obj3 = null;
            obj3 = null;
            if (obj2 instanceof String) {
                String str = (String) obj2;
                if ("timestamp".equals(str) && hashMap.containsKey(str)) {
                    obj3 = hashMap.get(str);
                }
            } else if (obj2 instanceof Map) {
                Map map2 = (Map) obj2;
                if (map2.containsKey("increment")) {
                    Object obj4 = map2.get("increment");
                    if (obj4 instanceof Number) {
                        Number number = (Number) obj4;
                        r Q7 = aVar.Q();
                        obj3 = number;
                        if (Q7.F0()) {
                            obj3 = number;
                            if (Q7.getValue() instanceof Number) {
                                Number number2 = (Number) Q7.getValue();
                                if (!(number instanceof Double) && !(number instanceof Float) && !(number2 instanceof Double) && !(number2 instanceof Float)) {
                                    long longValue = number.longValue();
                                    long longValue2 = number2.longValue();
                                    long j10 = longValue + longValue2;
                                    if (((longValue ^ j10) & (longValue2 ^ j10)) >= 0) {
                                        obj3 = Long.valueOf(j10);
                                    }
                                }
                                obj3 = Double.valueOf(number2.doubleValue() + number.doubleValue());
                            }
                        }
                    }
                }
            }
            if (obj3 != null) {
                return obj3;
            }
        }
        return obj;
    }

    public static C2951b K(C2951b c2951b, F f6, C2957h c2957h, HashMap hashMap) {
        C2951b c2951b2 = C2951b.f42369b;
        Iterator it = c2951b.f42370a.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            c2951b2 = c2951b2.f((C2957h) entry.getKey(), L((r) entry.getValue(), new de.K(f6, c2957h.n((C2957h) entry.getKey())), hashMap));
        }
        return c2951b2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x003d, code lost:
    
        if (r4 == false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static le.r L(le.r r5, io.sentry.config.a r6, java.util.HashMap r7) {
        /*
            le.r r0 = r5.j0()
            java.lang.Object r0 = r0.getValue()
            java.lang.String r1 = ".priority"
            le.c r1 = le.c.b(r1)
            io.sentry.config.a r1 = r6.I(r1)
            java.lang.Object r1 = J(r0, r1, r7)
            boolean r2 = r5.F0()
            r3 = 0
            r4 = 0
            if (r2 == 0) goto L48
            java.lang.Object r2 = r5.getValue()
            java.lang.Object r6 = J(r2, r6, r7)
            java.lang.Object r7 = r5.getValue()
            boolean r7 = r6.equals(r7)
            if (r7 == 0) goto L3f
            if (r1 != r0) goto L34
            r4 = 1
            goto L3d
        L34:
            if (r1 == 0) goto L3d
            if (r0 != 0) goto L39
            goto L3d
        L39:
            boolean r4 = r1.equals(r0)
        L3d:
            if (r4 != 0) goto L4e
        L3f:
            le.r r5 = x8.AbstractC5192a.J(r3, r1)
            le.r r5 = kotlin.jvm.internal.k.f(r6, r5)
            return r5
        L48:
            boolean r0 = r5.isEmpty()
            if (r0 == 0) goto L4f
        L4e:
            return r5
        L4f:
            le.f r5 = (le.f) r5
            com.google.android.gms.internal.location.q r0 = new com.google.android.gms.internal.location.q
            r2 = 9
            r0.<init>(r2, r5)
            de.s r2 = new de.s
            r2.<init>(r6, r7, r0)
            r5.n(r2, r4)
            java.lang.Object r5 = r0.f29522b
            le.r r5 = (le.r) r5
            le.r r5 = r5.j0()
            boolean r5 = r5.equals(r1)
            if (r5 != 0) goto L7b
            java.lang.Object r5 = r0.f29522b
            le.r r5 = (le.r) r5
            le.r r6 = x8.AbstractC5192a.J(r3, r1)
            le.r r5 = r5.z0(r6)
            return r5
        L7b:
            java.lang.Object r5 = r0.f29522b
            le.r r5 = (le.r) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: im.c.L(le.r, io.sentry.config.a, java.util.HashMap):le.r");
    }

    public static final C0382g M(C0382g c0382g, Charset charset) {
        Intrinsics.d(c0382g, "<this>");
        Intrinsics.d(charset, "charset");
        String lowerCase = c0382g.f5225d.toLowerCase(Locale.ROOT);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        return !Intrinsics.areEqual(lowerCase, "text") ? c0382g : c0382g.v(com.bumptech.glide.c.x(charset));
    }

    public static boolean N(byte b7) {
        return b7 > -65;
    }

    public static final void a(c9.c cVar, C2876h c2876h, Function1 clickHandler, InterfaceC3500o interfaceC3500o, int i10) {
        Intrinsics.d(clickHandler, "clickHandler");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1957036750);
        int i11 = (c3507s.h(c2876h) ? 32 : 16) | i10;
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            InterfaceC4837r g8 = androidx.compose.foundation.layout.b.g(androidx.compose.foundation.layout.c.f20740a, BitmapDescriptorFactory.HUE_RED, 4, 1);
            M d7 = AbstractC0471n.d(C4822c.f54975e, false);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, g8);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, d7, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            InterfaceC4837r a2 = androidx.compose.ui.platform.a.a(C4834o.f54997a, "rm_continue_without_saved_details");
            String a10 = c2876h.a((y) W8.d.f17793v.getValue(), c3507s, i11 & 112);
            c9.d dVar = cVar.f23614b.f23650f;
            long h6 = AbstractC2870b.h(cVar);
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = new s(2, clickHandler);
                c3507s.g0(K5);
            }
            com.bumptech.glide.c.e(a10, dVar, h6, a2, (Function0) K5, c3507s, 27648);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new i(cVar, c2876h, clickHandler, i10, 9);
        }
    }

    public static final void b(Object obj, final List filteredItems, final Function1 onQueryChanged, Function0 onDismiss, final Function1 buildItemKey, final m state, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        final C4557b c4557b2;
        C3507s c3507s;
        Intrinsics.d(filteredItems, "filteredItems");
        Intrinsics.d(onQueryChanged, "onQueryChanged");
        Intrinsics.d(onDismiss, "onDismiss");
        Intrinsics.d(buildItemKey, "buildItemKey");
        Intrinsics.d(state, "state");
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-2115446755);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s2.f(obj) : c3507s2.h(obj) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s2.h(filteredItems) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s2.h(onQueryChanged) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s2.h(onDismiss) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s2.h(buildItemKey) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s2.f(state) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            c4557b2 = c4557b;
            i11 |= c3507s2.h(c4557b2) ? 1048576 : 524288;
        } else {
            c4557b2 = c4557b;
        }
        final int i12 = i11;
        int i13 = 1;
        if (c3507s2.N(i12 & 1, (599187 & i12) != 599186)) {
            float f6 = I1.f43247a;
            f fVar = new f(e0.r.e(c3507s2), AbstractC0130d.i(400.0f, null, 5), t0.a(c3507s2), H1.f43236c, 11);
            final K.s a2 = K.u.a(c3507s2);
            boolean h6 = c3507s2.h(filteredItems) | ((i12 & 14) == 4 || ((i12 & 8) != 0 && c3507s2.h(obj))) | c3507s2.f(a2);
            Object K5 = c3507s2.K();
            if (h6 || K5 == C3498n.f45850a) {
                K5 = new A.F(filteredItems, obj, a2, (Continuation) null);
                c3507s2.g0(K5);
            }
            C3474b.f(c3507s2, null, (Function2) K5);
            c3507s = c3507s2;
            AbstractC3121k1.a(androidx.compose.ui.input.nestedscroll.a.a(AbstractC4820a.a(androidx.compose.foundation.layout.c.f20741b, G0.f15252a, new s0(i13)), (C3090a0) fVar.f9364f, null), h.d(326171617, new i(state, onDismiss, fVar, 8), c3507s2), null, null, null, 0, state.mo4getContainerColor0d7_KjU(), 0L, null, h.d(-106666004, new n() { // from class: ba.c
                @Override // Kj.n
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    b0 innerPadding = (b0) obj2;
                    InterfaceC3500o interfaceC3500o2 = (InterfaceC3500o) obj3;
                    int intValue = ((Integer) obj4).intValue();
                    Intrinsics.d(innerPadding, "innerPadding");
                    if ((intValue & 6) == 0) {
                        intValue |= ((C3507s) interfaceC3500o2).f(innerPadding) ? 4 : 2;
                    }
                    C3507s c3507s3 = (C3507s) interfaceC3500o2;
                    if (c3507s3.N(intValue & 1, (intValue & 19) != 18)) {
                        InterfaceC4837r d7 = androidx.compose.foundation.layout.b.d(androidx.compose.foundation.layout.c.f20741b, innerPadding);
                        C0475s a10 = I.r.a(AbstractC0467j.f6827c, C4822c.m, c3507s3, 0);
                        int hashCode = Long.hashCode(c3507s3.f45926T);
                        InterfaceC3489i0 l10 = c3507s3.l();
                        InterfaceC4837r c2 = AbstractC4820a.c(c3507s3, d7);
                        InterfaceC0877l.f14859d0.getClass();
                        C0874j c0874j = C0876k.f14845b;
                        c3507s3.Z();
                        if (c3507s3.f45925S) {
                            c3507s3.k(c0874j);
                        } else {
                            c3507s3.j0();
                        }
                        C3474b.q(c3507s3, a10, C0876k.f14849f);
                        C3474b.q(c3507s3, l10, C0876k.f14848e);
                        C0872i c0872i = C0876k.f14850g;
                        if (c3507s3.f45925S || !Intrinsics.areEqual(c3507s3.K(), Integer.valueOf(hashCode))) {
                            AbstractC0032a.k(hashCode, c3507s3, hashCode, c0872i);
                        }
                        C3474b.q(c3507s3, c2, C0876k.f14847d);
                        m mVar = m.this;
                        g.c(onQueryChanged, mVar.getSearchField().f17833b, mVar.getSearchField().f17832a, "picker_search_view", c3507s3, 3072);
                        List list = filteredItems;
                        if (list.isEmpty()) {
                            c3507s3.W(1522562387);
                            io.sentry.config.a.i(mVar.getNotFoundViewTitle(), mVar.getNotFoundViewSubtitle(), c3507s3, 0);
                            c3507s3.p(false);
                        } else {
                            c3507s3.W(1522763980);
                            if (1.0f <= 0.0d) {
                                J.a.a("invalid weight; must be greater than zero");
                            }
                            LayoutWeightElement layoutWeightElement = new LayoutWeightElement(1.0f, true);
                            float f10 = 0;
                            c0 c0Var = new c0(f10, f10, f10, 16);
                            boolean h10 = c3507s3.h(list);
                            Function1 function1 = buildItemKey;
                            boolean f11 = h10 | c3507s3.f(function1);
                            C4557b c4557b3 = c4557b2;
                            boolean f12 = f11 | c3507s3.f(c4557b3);
                            Object K9 = c3507s3.K();
                            if (f12 || K9 == C3498n.f45850a) {
                                h0 h0Var = new h0(list, function1, c4557b3, i12, 2);
                                c3507s3.g0(h0Var);
                                K9 = h0Var;
                            }
                            Qb.a.a(layoutWeightElement, a2, c0Var, null, null, null, false, null, (Function1) K9, c3507s3, 384, 504);
                            c3507s3 = c3507s3;
                            c3507s3.p(false);
                        }
                        c3507s3.p(true);
                    } else {
                        c3507s3.Q();
                    }
                    return Unit.INSTANCE;
                }
            }, c3507s2), c3507s, 805306416, 444);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new T9.c(obj, filteredItems, onQueryChanged, onDismiss, buildItemKey, state, c4557b, i10);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final J9.u r21, final F9.d r22, final kotlin.jvm.functions.Function0 r23, java.lang.String r24, java.lang.String r25, h0.InterfaceC3500o r26, int r27, int r28) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: im.c.c(J9.u, F9.d, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, h0.o, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final java.util.List r25, final java.lang.String r26, java.util.List r27, final com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens r28, final java.lang.String r29, final Kj.n r30, W9.p r31, final Kj.n r32, final kotlin.jvm.functions.Function2 r33, kotlin.jvm.functions.Function2 r34, final kotlin.jvm.functions.Function2 r35, Kj.n r36, h0.InterfaceC3500o r37, final int r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 609
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: im.c.d(java.util.List, java.lang.String, java.util.List, com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens, java.lang.String, Kj.n, W9.p, Kj.n, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, Kj.n, h0.o, int, int, int):void");
    }

    public static final void e(SavedCardRowItem savedCardRowItem, String str, DesignTokens designTokens, String str2, n nVar, Function2 function2, Function2 function22, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C4557b d7;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1575771650);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(savedCardRowItem) : c3507s.h(savedCardRowItem) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(str) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.f(str2) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.h(nVar) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.h(function2) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c3507s.h(function22) ? 1048576 : 524288;
        }
        if (c3507s.N(i11 & 1, (599187 & i11) != 599186)) {
            boolean areEqual = Intrinsics.areEqual(str, savedCardRowItem.getId());
            if (nVar == null) {
                c3507s.W(-178876488);
                c3507s.p(false);
                d7 = null;
            } else {
                c3507s.W(-178876487);
                d7 = h.d(1509514350, new R9.h(nVar, savedCardRowItem, 3), c3507s);
                c3507s.p(false);
            }
            kc.d.l(designTokens, savedCardRowItem, areEqual, d7, null, false, null, null, str2, function2, function22, false, false, null, c3507s, DesignTokens.$stable | ((i11 >> 6) & 14) | ((i11 << 3) & 112) | ((i11 << 15) & 234881024) | ((i11 << 12) & 1879048192), (i11 >> 18) & 14, 14576);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new T9.c(savedCardRowItem, str, designTokens, str2, nVar, function2, function22, i10, 3);
        }
    }

    public static A f(ConnectivityManager connectivityManager, NetworkRequest networkRequest, q qVar) {
        o oVar = new o(qVar);
        kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
        try {
            O4.y c2 = O4.y.c();
            int i10 = l.f15021a;
            c2.getClass();
            connectivityManager.registerNetworkCallback(networkRequest, oVar);
            sVar.f50898a = true;
        } catch (RuntimeException e10) {
            if (!kotlin.text.p.d1(e10.getClass().getName(), "TooManyRequestsException", false)) {
                throw e10;
            }
            O4.y c4 = O4.y.c();
            int i11 = l.f15021a;
            c4.getClass();
            qVar.invoke(new S4.b(7));
        }
        return new A(sVar, connectivityManager, oVar, 6);
    }

    public static final void i(Mi.p pVar, Mi.p builder) {
        Intrinsics.d(pVar, "<this>");
        Intrinsics.d(builder, "builder");
        for (Map.Entry entry : builder.d()) {
            pVar.G0((String) entry.getKey(), (List) entry.getValue());
        }
    }

    public static final Charset j(C0382g c0382g) {
        Intrinsics.d(c0382g, "<this>");
        String q5 = c0382g.q("charset");
        if (q5 == null) {
            return null;
        }
        try {
            Charset charset = kotlin.text.a.f50919a;
            Charset forName = Charset.forName(q5);
            Intrinsics.c(forName, "forName(...)");
            return forName;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static Gl.r k(Gl.r rVar, Gl.r rVar2) {
        Gl.q qVar = new Gl.q(0);
        int size = rVar.size();
        int i10 = 0;
        int i11 = 0;
        while (i11 < size) {
            int i12 = i11 + 1;
            String n = rVar.n(i11);
            String t9 = rVar.t(i11);
            if ((!"Warning".equalsIgnoreCase(n) || !kotlin.text.p.m1(t9, "1", false)) && ("Content-Length".equalsIgnoreCase(n) || "Content-Encoding".equalsIgnoreCase(n) || "Content-Type".equalsIgnoreCase(n) || !D(n) || rVar2.f(n) == null)) {
                qVar.a(n, t9);
            }
            i11 = i12;
        }
        int size2 = rVar2.size();
        while (i10 < size2) {
            int i13 = i10 + 1;
            String n3 = rVar2.n(i10);
            if (!"Content-Length".equalsIgnoreCase(n3) && !"Content-Encoding".equalsIgnoreCase(n3) && !"Content-Type".equalsIgnoreCase(n3) && D(n3)) {
                qVar.a(n3, rVar2.t(i10));
            }
            i10 = i13;
        }
        return qVar.d();
    }

    public static final C3531j l(Context context) {
        return new C3531j(new G6.e(context), new C3522a(Build.VERSION.SDK_INT >= 31 ? t.f46072a.a(context) : 0));
    }

    public static int m(String str) {
        Locale ROOT = Locale.ROOT;
        Intrinsics.c(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        Intrinsics.c(lowerCase, "toLowerCase(...)");
        return (Intrinsics.areEqual(lowerCase, "dev") || Intrinsics.areEqual(lowerCase, "mock")) ? 3 : 1;
    }

    public static final long n(long j10, boolean z5, int i10, float f6) {
        int h6 = ((z5 || i10 == 2 || i10 == 4 || i10 == 5) && C4631c.d(j10)) ? C4631c.h(j10) : Integer.MAX_VALUE;
        if (C4631c.j(j10) != h6) {
            h6 = I.U(W.o(f6), C4631c.j(j10), h6);
        }
        return AbstractC4630b.i(0, h6, 0, C4631c.g(j10));
    }

    public static C4151b o(String str) {
        Preconditions.checkNotNull(str, "assetName must not be null");
        try {
            ec.s sVar = (ec.s) ((u) Preconditions.checkNotNull(f47273g, "IBitmapDescriptorFactory is not initialized"));
            Parcel H02 = sVar.H0();
            H02.writeString(str);
            Parcel G02 = sVar.G0(2, H02);
            Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
            G02.recycle();
            return new C4151b(G03);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public static C4151b p(Bitmap bitmap) {
        Preconditions.checkNotNull(bitmap, "image must not be null");
        try {
            ec.s sVar = (ec.s) ((u) Preconditions.checkNotNull(f47273g, "IBitmapDescriptorFactory is not initialized"));
            Parcel H02 = sVar.H0();
            ec.r.c(H02, bitmap);
            Parcel G02 = sVar.G0(6, H02);
            Ub.c G03 = ObjectWrapper.G0(G02.readStrongBinder());
            G02.recycle();
            return new C4151b(G03);
        } catch (RemoteException e10) {
            throw new lc.i((Throwable) e10);
        }
    }

    public static defpackage.b q(List list) {
        return new defpackage.b((Boolean) list.get(0));
    }

    public static ai.d r(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        return new ai.d((String) obj);
    }

    public static ci.P s(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.ByteArray");
        byte[] bArr = (byte[]) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformMapBitmapScaling");
        EnumC1650t0 enumC1650t0 = (EnumC1650t0) obj2;
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Double");
        return new ci.P(bArr, enumC1650t0, ((Double) obj3).doubleValue(), (Double) list.get(3), (Double) list.get(4));
    }

    public static C1643p0 t(List list) {
        String str = (String) list.get(0);
        String str2 = (String) list.get(1);
        Object obj = list.get(2);
        Intrinsics.b(obj, "null cannot be cast to non-null type io.flutter.plugins.googlemaps.PlatformDoublePair");
        return new C1643p0(str, str2, (C1633k0) obj);
    }

    public static C3955e u(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.String");
        String str2 = (String) obj2;
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.String");
        String str3 = (String) obj3;
        Object obj4 = list.get(3);
        Intrinsics.b(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        return new C3955e(str, str2, str3, ((Boolean) obj4).booleanValue(), (Long) list.get(4), (Long) list.get(5), (Long) list.get(6), (String) list.get(7));
    }

    public static HashMap v(InterfaceC3372a interfaceC3372a) {
        HashMap hashMap = new HashMap();
        hashMap.put("timestamp", Long.valueOf(interfaceC3372a.millis()));
        return hashMap;
    }

    public static String w(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if (xmlPullParser.getAttributeName(i10).equals(str)) {
                return xmlPullParser.getAttributeValue(i10);
            }
        }
        return null;
    }

    public static List x(LayoutNode layoutNode) {
        Boolean bool = f47271e;
        Boolean bool2 = Boolean.FALSE;
        if (Intrinsics.areEqual(bool, bool2)) {
            return layoutNode.getChildren$ui();
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            Method method = y().f45489a;
            Intrinsics.checkNotNull(method);
            Object invoke = method.invoke(layoutNode, null);
            Intrinsics.b(invoke, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.node.LayoutNode>");
            return (List) invoke;
        }
        if (bool != null) {
            throw new NoWhenBranchMatchedException();
        }
        try {
            List children$ui = layoutNode.getChildren$ui();
            f47271e = bool2;
            return children$ui;
        } catch (NoSuchMethodError unused) {
            f47271e = Boolean.TRUE;
            Method method2 = y().f45489a;
            Intrinsics.checkNotNull(method2);
            Object invoke2 = method2.invoke(layoutNode, null);
            Intrinsics.b(invoke2, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.node.LayoutNode>");
            return (List) invoke2;
        }
    }

    public static C3406a y() {
        Method method;
        C3406a c3406a = f47272f;
        if (c3406a != null) {
            return c3406a;
        }
        Method method2 = null;
        try {
            method = LayoutNode.class.getDeclaredMethod("getChildren$ui_release", null);
            method.setAccessible(true);
        } catch (NoSuchMethodException unused) {
            method = null;
        }
        try {
            Method declaredMethod = LayoutNode.class.getDeclaredMethod("getOuterCoordinator$ui_release", null);
            declaredMethod.setAccessible(true);
            method2 = declaredMethod;
        } catch (NoSuchMethodException unused2) {
        }
        C3406a c3406a2 = new C3406a(method, method2);
        f47272f = c3406a2;
        return c3406a2;
    }

    public static long z(double d7) {
        P4.y.j("not a normal value", E(d7));
        int exponent = Math.getExponent(d7);
        long doubleToRawLongBits = Double.doubleToRawLongBits(d7) & 4503599627370495L;
        return exponent == -1023 ? doubleToRawLongBits << 1 : doubleToRawLongBits | 4503599627370496L;
    }

    public abstract boolean g(k5.f fVar);

    public abstract boolean h();
}
