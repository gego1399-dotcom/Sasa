package P;

import A.AbstractC0032a;
import A0.InterfaceC0077v;
import B.C0124a;
import B.C0132e;
import B.C0174z0;
import B.a1;
import I.AbstractC0471n;
import M0.C0582a;
import Q0.InterfaceC0716w;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import a0.C1058L;
import a0.C1059M;
import a0.C1061O;
import a0.C1067V;
import a0.InterfaceC1083l;
import a1.AbstractC1115o;
import android.text.Spanned;
import android.view.KeyEvent;
import androidx.compose.foundation.text.modifiers.TextAnnotatedStringElement;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import d1.C2834e;
import d1.C2836g;
import f.C3230f;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h1.InterfaceC3529h;
import i1.C3640C;
import i1.C3641D;
import i1.C3652h;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import nf.C4430a;
import o1.EnumC4473j;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q1.AbstractC4630b;
import q1.InterfaceC4633e;
import r0.AbstractC4681f;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4834o;
import t0.InterfaceC4837r;
import z0.C5365c;

/* loaded from: classes3.dex */
public abstract class W {

    /* renamed from: a, reason: collision with root package name */
    public static final T f11741a = new T(1);

    /* renamed from: b, reason: collision with root package name */
    public static final C0582a f11742b = new C0582a(1022);

    /* JADX WARN: Removed duplicated region for block: B:123:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:95:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(d1.C2836g r19, t0.InterfaceC4837r r20, d1.M r21, kotlin.jvm.functions.Function1 r22, int r23, boolean r24, int r25, int r26, java.util.Map r27, h0.InterfaceC3500o r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 688
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P.W.a(d1.g, t0.r, d1.M, kotlin.jvm.functions.Function1, int, boolean, int, int, java.util.Map, h0.o, int, int):void");
    }

    public static final void b(C2836g c2836g, InterfaceC4837r interfaceC4837r, d1.M m, Function1 function1, int i10, boolean z5, int i11, int i12, Map map, InterfaceC3500o interfaceC3500o, int i13) {
        int i14;
        C3507s c3507s;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1064305212);
        if ((i13 & 6) == 0) {
            i14 = (c3507s2.f(c2836g) ? 4 : 2) | i13;
        } else {
            i14 = i13;
        }
        if ((i13 & 48) == 0) {
            i14 |= c3507s2.f(interfaceC4837r) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i14 |= c3507s2.f(m) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i14 |= c3507s2.h(function1) ? 2048 : 1024;
        }
        if ((i13 & 24576) == 0) {
            i14 |= c3507s2.d(i10) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i13) == 0) {
            i14 |= c3507s2.g(z5) ? 131072 : 65536;
        }
        if ((1572864 & i13) == 0) {
            i14 |= c3507s2.d(i11) ? 1048576 : 524288;
        }
        if ((12582912 & i13) == 0) {
            i14 |= c3507s2.d(i12) ? 8388608 : 4194304;
        }
        if ((100663296 & i13) == 0) {
            i14 |= c3507s2.h(map) ? 67108864 : 33554432;
        }
        int i15 = i14 | 805306368;
        if (c3507s2.N(i15 & 1, (306783379 & i15) != 306783378)) {
            c3507s = c3507s2;
            a(c2836g, interfaceC4837r, m, function1, i10, z5, i11, i12, map, c3507s, i15 & 2147483646, 1024);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0673q(c2836g, interfaceC4837r, m, function1, i10, z5, i11, i12, map, i13);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(17:69|(14:118|119|(1:121)|73|74|(1:116)(1:78)|79|(3:84|85|86)|108|109|110|111|85|86)|71|(13:117|74|(1:76)|114|116|79|(4:81|84|85|86)|108|109|110|111|85|86)|73|74|(0)|114|116|79|(0)|108|109|110|111|85|86) */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a6 A[Catch: RejectedExecutionException -> 0x018b, TryCatch #0 {RejectedExecutionException -> 0x018b, blocks: (B:119:0x0184, B:74:0x0194, B:76:0x01a6, B:79:0x01b3, B:81:0x01c5, B:108:0x01ce, B:114:0x01ac, B:71:0x018d), top: B:118:0x0184 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01c5 A[Catch: RejectedExecutionException -> 0x018b, TryCatch #0 {RejectedExecutionException -> 0x018b, blocks: (B:119:0x0184, B:74:0x0194, B:76:0x01a6, B:79:0x01b3, B:81:0x01c5, B:108:0x01ce, B:114:0x01ac, B:71:0x018d), top: B:118:0x0184 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(java.lang.String r21, t0.InterfaceC4837r r22, d1.M r23, kotlin.jvm.functions.Function1 r24, int r25, boolean r26, int r27, int r28, A0.InterfaceC0077v r29, h0.InterfaceC3500o r30, int r31, int r32) {
        /*
            Method dump skipped, instructions count: 711
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P.W.c(java.lang.String, t0.r, d1.M, kotlin.jvm.functions.Function1, int, boolean, int, int, A0.v, h0.o, int, int):void");
    }

    public static final void d(final String str, final InterfaceC4837r interfaceC4837r, final d1.M m, final Function1 function1, final int i10, final boolean z5, final int i11, final int i12, InterfaceC3500o interfaceC3500o, final int i13) {
        int i14;
        C3507s c3507s;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1186827822);
        if ((i13 & 6) == 0) {
            i14 = (c3507s2.f(str) ? 4 : 2) | i13;
        } else {
            i14 = i13;
        }
        if ((i13 & 48) == 0) {
            i14 |= c3507s2.f(interfaceC4837r) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i14 |= c3507s2.f(m) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i14 |= c3507s2.h(function1) ? 2048 : 1024;
        }
        if ((i13 & 24576) == 0) {
            i14 |= c3507s2.d(i10) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i13) == 0) {
            i14 |= c3507s2.g(z5) ? 131072 : 65536;
        }
        if ((1572864 & i13) == 0) {
            i14 |= c3507s2.d(i11) ? 1048576 : 524288;
        }
        if ((12582912 & i13) == 0) {
            i14 |= c3507s2.d(i12) ? 8388608 : 4194304;
        }
        int i15 = i14 | 100663296;
        if (c3507s2.N(i15 & 1, (38347923 & i15) != 38347922)) {
            c3507s = c3507s2;
            c(str, interfaceC4837r, m, function1, i10, z5, i11, i12, null, c3507s, i15 & 268435454, 512);
        } else {
            c3507s = c3507s2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: P.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    W.d(str, interfaceC4837r, m, function1, i10, z5, i11, i12, (InterfaceC3500o) obj, C3474b.t(i13 | 1));
                    return Unit.INSTANCE;
                }
            };
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void e(d1.C2836g r23, t0.InterfaceC4837r r24, d1.M r25, boolean r26, int r27, int r28, kotlin.jvm.functions.Function1 r29, kotlin.jvm.functions.Function1 r30, h0.InterfaceC3500o r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P.W.e(d1.g, t0.r, d1.M, boolean, int, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, h0.o, int, int):void");
    }

    public static final void f(C1067V c1067v, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        InterfaceC4837r c2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2080741862);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(c1067v) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(c4557b) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            c3507s.W(-1881943916);
            if (c1067v.l()) {
                Continuation continuation = null;
                c2 = androidx.compose.foundation.text.contextmenu.modifier.a.c(androidx.compose.foundation.text.contextmenu.modifier.a.b(new C1058L(c1067v, continuation, 0)), c1067v.f19501x, new C1058L(c1067v, continuation, 1), new C1059M(c1067v, continuation, 0), new D(c1067v, 2));
            } else {
                c2 = C4834o.f54997a;
            }
            jc.g.e(c2, c4557b, c3507s, i11 & 112);
            c3507s.p(false);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C0174z0(c1067v, c4557b, i10, 7);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:207:0x04b1, code lost:
    
        if (r7 > ((r9 != null ? r9.longValue() : 0) + 5000)) goto L244;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0618 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0697  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x06b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x06f8 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0728  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x073c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0789  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0799 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x07b1  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x07d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0855  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0873 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x08b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0919 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x0944 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x09b2  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x09f5  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x08d3  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0894  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0865  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x07c6  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x0720  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x06a9  */
    /* JADX WARN: Type inference failed for: r0v82, types: [t0.r] */
    /* JADX WARN: Type inference failed for: r7v70, types: [t0.r] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void g(i1.w r69, kotlin.jvm.functions.Function1 r70, t0.InterfaceC4837r r71, d1.M r72, i1.InterfaceC3644G r73, kotlin.jvm.functions.Function1 r74, G.j r75, A0.T r76, boolean r77, int r78, int r79, i1.k r80, P.X r81, final boolean r82, p0.C4557b r83, h0.InterfaceC3500o r84, int r85, int r86) {
        /*
            Method dump skipped, instructions count: 2674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: P.W.g(i1.w, kotlin.jvm.functions.Function1, t0.r, d1.M, i1.G, kotlin.jvm.functions.Function1, G.j, A0.T, boolean, int, int, i1.k, P.X, boolean, p0.b, h0.o, int, int):void");
    }

    public static final void h(InterfaceC4837r interfaceC4837r, C1067V c1067v, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(2036174316);
        int i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10 | (c3507s.h(c1067v) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            Q0.M d7 = AbstractC0471n.d(C4822c.f54971a, true);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, interfaceC4837r);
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
            f(c1067v, c4557b, c3507s, (i11 >> 3) & 126);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.i(interfaceC4837r, c1067v, c4557b, i10, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0 */
    /* JADX WARN: Type inference failed for: r26v1, types: [kotlin.jvm.functions.Function1] */
    /* JADX WARN: Type inference failed for: r26v2 */
    /* JADX WARN: Type inference failed for: r4v1, types: [h0.o, h0.s] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [P.A0, java.lang.Object] */
    public static final void i(final InterfaceC4837r interfaceC4837r, final C2836g c2836g, final Function1 function1, final boolean z5, final Map map, final d1.M m, final int i10, final boolean z6, final int i11, final int i12, final InterfaceC3529h interfaceC3529h, final InterfaceC0077v interfaceC0077v, final Function1 function12, InterfaceC3500o interfaceC3500o, final int i13, final int i14) {
        int i15;
        int i16;
        ?? r7;
        int i17;
        Function0 function0;
        int i18;
        Pair pair;
        InterfaceC3475b0 interfaceC3475b0;
        InterfaceC3475b0 interfaceC3475b02;
        ?? r26;
        Object b0;
        boolean z10;
        ?? r42 = (C3507s) interfaceC3500o;
        r42.X(-2118572703);
        if ((i13 & 6) == 0) {
            i15 = (r42.f(interfaceC4837r) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= r42.f(c2836g) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i15 |= r42.h(function1) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i15 |= r42.g(z5) ? 2048 : 1024;
        }
        int i19 = i13 & 24576;
        int i20 = JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        if (i19 == 0) {
            i15 |= r42.h(map) ? 16384 : 8192;
        }
        if ((196608 & i13) == 0) {
            i15 |= r42.f(m) ? 131072 : 65536;
        }
        if ((i13 & 1572864) == 0) {
            i15 |= r42.d(i10) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i15 |= r42.g(z6) ? 8388608 : 4194304;
        }
        if ((i13 & 100663296) == 0) {
            i15 |= r42.d(i11) ? 67108864 : 33554432;
        }
        if ((i13 & 805306368) == 0) {
            i15 |= r42.d(i12) ? 536870912 : 268435456;
        }
        if ((i14 & 6) == 0) {
            i16 = (r42.h(interfaceC3529h) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i21 = i15;
        if ((i14 & 48) == 0) {
            i16 |= r42.h(null) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= r42.h(interfaceC0077v) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= r42.h(function12) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            if ((32768 & i14) == 0 ? r42.f(null) : r42.h(null)) {
                i20 = 16384;
            }
            i16 |= i20;
        }
        if (r42.N(i21 & 1, ((i21 & 306783379) == 306783378 && (i16 & 9363) == 9362) ? false : true)) {
            boolean D10 = jc.g.D(c2836g);
            Object obj = C3498n.f45850a;
            if (D10) {
                r42.W(145661411);
                boolean z11 = (i21 & 112) == 32;
                Object K5 = r42.K();
                if (z11 || K5 == obj) {
                    K5 = new A0(c2836g);
                    r42.g0(K5);
                }
                r42.p(false);
                r7 = (A0) K5;
            } else {
                r42.W(145727068);
                r42.p(false);
                r7 = 0;
            }
            if (jc.g.D(c2836g)) {
                r42.W(145925283);
                i17 = i16;
                boolean f6 = ((i21 & 112) == 32) | r42.f(r7);
                Object K9 = r42.K();
                if (f6 || K9 == obj) {
                    K9 = new C0132e(21, (Object) r7, c2836g);
                    r42.g0(K9);
                }
                function0 = (Function0) K9;
                i18 = 0;
                r42.p(false);
            } else {
                i17 = i16;
                r42.W(146022561);
                boolean z12 = (i21 & 112) == 32;
                Object K10 = r42.K();
                if (z12 || K10 == obj) {
                    K10 = new B.I(22, c2836g);
                    r42.g0(K10);
                }
                function0 = (Function0) K10;
                i18 = 0;
                r42.p(false);
            }
            Function0 function02 = function0;
            if (z5) {
                if (map != null) {
                    Pair pair2 = AbstractC0664h.f11827a;
                    if (!map.isEmpty()) {
                        List b7 = c2836g.b(i18, c2836g.f41673b.length(), "androidx.compose.foundation.text.inlineContent");
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int size = b7.size();
                        int i22 = 0;
                        while (i22 < size) {
                            int i23 = size;
                            if (map.get(((C2834e) b7.get(i22)).f41667a) != null) {
                                throw new ClassCastException();
                            }
                            i22++;
                            size = i23;
                        }
                        pair = new Pair(arrayList, arrayList2);
                        interfaceC3475b0 = null;
                    }
                }
                pair = AbstractC0664h.f11827a;
                interfaceC3475b0 = null;
            } else {
                interfaceC3475b0 = null;
                pair = new Pair(null, null);
            }
            List list = (List) pair.f50799a;
            List list2 = (List) pair.f50800b;
            if (z5) {
                r42.W(146338668);
                Object K11 = r42.K();
                if (K11 == obj) {
                    K11 = androidx.compose.runtime.d.j(interfaceC3475b0);
                    r42.g0(K11);
                }
                interfaceC3475b02 = (InterfaceC3475b0) K11;
                r42.p(false);
            } else {
                r42.W(146426428);
                r42.p(false);
                interfaceC3475b02 = interfaceC3475b0;
            }
            if (z5) {
                r42.W(146519677);
                boolean f10 = r42.f(interfaceC3475b02);
                Object K12 = r42.K();
                if (f10 || K12 == obj) {
                    K12 = new F.J(interfaceC3475b02, 3);
                    r42.g0(K12);
                }
                r42.p(false);
                r26 = (Function1) K12;
            } else {
                r42.W(146591100);
                r42.p(false);
                r26 = interfaceC3475b0;
            }
            int i24 = (i21 >> 3) & 14;
            InterfaceC3475b0 interfaceC3475b03 = interfaceC3475b02;
            AbstractC0676u.a(c2836g, m, interfaceC3529h, list, r42, ((i21 >> 12) & 112) | i24 | ((i17 << 6) & 896));
            C2836g c2836g2 = (C2836g) function02.invoke();
            boolean h6 = r42.h(r7) | ((i21 & 896) == 256);
            Object K13 = r42.K();
            if (h6 || K13 == obj) {
                K13 = new r(r7, function1, 0);
                r42.g0(K13);
            }
            InterfaceC4837r x10 = x(interfaceC4837r, c2836g2, m, (Function1) K13, i10, z6, i11, i12, interfaceC3529h, list, r26, interfaceC0077v, function12);
            if (z5) {
                r42.W(147947537);
                boolean h10 = r42.h(r7);
                Object K14 = r42.K();
                if (h10 || K14 == obj) {
                    K14 = new C0670n(r7, 0);
                    r42.g0(K14);
                }
                Function0 function03 = (Function0) K14;
                boolean f11 = r42.f(interfaceC3475b03);
                Object K15 = r42.K();
                if (f11 || K15 == obj) {
                    K15 = new G7.b(interfaceC3475b03, 3);
                    r42.g0(K15);
                }
                b0 = new B0(0, function03, (Function0) K15);
                r42.p(false);
            } else {
                r42.W(147770775);
                boolean h11 = r42.h(r7);
                Object K16 = r42.K();
                if (h11 || K16 == obj) {
                    K16 = new C0670n(r7, 1);
                    r42.g0(K16);
                }
                b0 = new C0654b0((Function0) K16);
                r42.p(false);
            }
            int hashCode = Long.hashCode(r42.f45926T);
            InterfaceC3489i0 l10 = r42.l();
            InterfaceC4837r c2 = AbstractC4820a.c(r42, x10);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            r42.Z();
            if (r42.f45925S) {
                r42.k(c0874j);
            } else {
                r42.j0();
            }
            C3474b.q(r42, b0, C0876k.f14849f);
            C3474b.q(r42, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (r42.f45925S || !Intrinsics.areEqual(r42.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, r42, hashCode, c0872i);
            }
            C3474b.q(r42, c2, C0876k.f14847d);
            if (r7 == 0) {
                r42.W(-433557001);
                z10 = false;
                r42.p(false);
            } else {
                z10 = false;
                r42.W(-291080374);
                r7.a(r42, 0);
                r42.p(false);
                Unit unit = Unit.INSTANCE;
            }
            if (list2 == null) {
                r42.W(-433506223);
            } else {
                r42.W(-433506222);
                AbstractC0664h.a(c2836g, list2, r42, i24);
                Unit unit2 = Unit.INSTANCE;
            }
            r42.p(z10);
            r42.p(true);
        } else {
            r42.Q();
        }
        C3497m0 r5 = r42.r();
        if (r5 != null) {
            r5.f45846d = new Function2() { // from class: P.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int t9 = C3474b.t(i13 | 1);
                    int t10 = C3474b.t(i14);
                    W.i(InterfaceC4837r.this, c2836g, function1, z5, map, m, i10, z6, i11, i12, interfaceC3529h, interfaceC0077v, function12, (InterfaceC3500o) obj2, t9, t10);
                    return Unit.INSTANCE;
                }
            };
        }
    }

    public static final void j(C1067V c1067v, boolean z5, InterfaceC3500o interfaceC3500o, int i10) {
        y0 d7;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(626339208);
        int i11 = (c3507s.h(c1067v) ? 4 : 2) | i10 | (c3507s.g(z5) ? 32 : 16);
        if (!c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            c3507s.Q();
        } else if (z5) {
            c3507s.W(1529773841);
            Z z6 = c1067v.f19484d;
            d1.J j10 = null;
            if (z6 != null && (d7 = z6.d()) != null) {
                d1.J j11 = d7.f11994a;
                Z z10 = c1067v.f19484d;
                if (!(z10 != null ? z10.f11763p : true)) {
                    j10 = j11;
                }
            }
            if (j10 == null) {
                c3507s.W(1530097387);
            } else {
                c3507s.W(1530097388);
                if (d1.L.c(c1067v.o().f46638b)) {
                    c3507s.W(2110860558);
                    c3507s.p(false);
                } else {
                    c3507s.W(2109807302);
                    int r5 = c1067v.f19482b.r((int) (c1067v.o().f46638b >> 32));
                    int r6 = c1067v.f19482b.r((int) (c1067v.o().f46638b & 4294967295L));
                    EnumC4473j a2 = j10.a(r5);
                    EnumC4473j a10 = j10.a(Math.max(r6 - 1, 0));
                    Z z11 = c1067v.f19484d;
                    if (z11 == null || !((Boolean) ((H0) z11.m).getValue()).booleanValue()) {
                        c3507s.W(2110490542);
                        c3507s.p(false);
                    } else {
                        c3507s.W(2110225306);
                        Zl.b.e(true, a2, c1067v, c3507s, ((i11 << 6) & 896) | 6);
                        c3507s.p(false);
                    }
                    Z z12 = c1067v.f19484d;
                    if (z12 == null || !((Boolean) ((H0) z12.n).getValue()).booleanValue()) {
                        c3507s.W(2110838734);
                        c3507s.p(false);
                    } else {
                        c3507s.W(2110574459);
                        Zl.b.e(false, a10, c1067v, c3507s, ((i11 << 6) & 896) | 6);
                        c3507s.p(false);
                    }
                    c3507s.p(false);
                }
                Z z13 = c1067v.f19484d;
                if (z13 != null) {
                    InterfaceC3475b0 interfaceC3475b0 = z13.f11761l;
                    if (!Intrinsics.areEqual(c1067v.f19498t.f46637a.f41673b, c1067v.o().f46637a.f41673b)) {
                        ((H0) interfaceC3475b0).setValue(Boolean.FALSE);
                    }
                    if (z13.b()) {
                        if (((Boolean) ((H0) interfaceC3475b0).getValue()).booleanValue()) {
                            c1067v.s();
                        } else {
                            c1067v.p();
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
            c3507s.p(false);
            c3507s.p(false);
        } else {
            c3507s.W(1989076778);
            c3507s.p(false);
            c1067v.p();
        }
        C3497m0 r7 = c3507s.r();
        if (r7 != null) {
            r7.f45846d = new C3230f(c1067v, z5, i10);
        }
    }

    public static final void k(C1067V c1067v, InterfaceC3500o interfaceC3500o, int i10) {
        C2836g n;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1436003720);
        int i11 = (c3507s.h(c1067v) ? 4 : 2) | i10;
        int i12 = 1;
        if (c3507s.N(i11 & 1, (i11 & 3) != 2)) {
            Z z5 = c1067v.f19484d;
            if (z5 == null || !((Boolean) ((H0) z5.f11762o).getValue()).booleanValue() || (n = c1067v.n()) == null || n.f41673b.length() <= 0) {
                c3507s.W(-2111021718);
                c3507s.p(false);
            } else {
                c3507s.W(-2112330600);
                boolean f6 = c3507s.f(c1067v);
                Object K5 = c3507s.K();
                h0.W w6 = C3498n.f45850a;
                if (f6 || K5 == w6) {
                    K5 = new C1061O(c1067v);
                    c3507s.g0(K5);
                }
                i0 i0Var = (i0) K5;
                InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h);
                i1.q qVar = c1067v.f19482b;
                long j10 = c1067v.o().f46638b;
                int i13 = d1.L.f41646c;
                int r5 = qVar.r((int) (j10 >> 32));
                Z z6 = c1067v.f19484d;
                y0 d7 = z6 != null ? z6.d() : null;
                Intrinsics.checkNotNull(d7);
                d1.J j11 = d7.f11994a;
                C5365c c2 = j11.c(androidx.room.I.U(r5, 0, j11.f41635a.f41625a.f41673b.length()));
                long floatToRawIntBits = (Float.floatToRawIntBits(c2.f58663d) & 4294967295L) | (Float.floatToRawIntBits((interfaceC4633e.i0(k0.f11861a) / 2) + c2.f58660a) << 32);
                boolean e10 = c3507s.e(floatToRawIntBits);
                Object K9 = c3507s.K();
                if (e10 || K9 == w6) {
                    K9 = new J(floatToRawIntBits);
                    c3507s.g0(K9);
                }
                InterfaceC1083l interfaceC1083l = (InterfaceC1083l) K9;
                boolean h6 = c3507s.h(i0Var) | c3507s.h(c1067v);
                Object K10 = c3507s.K();
                if (h6 || K10 == w6) {
                    K10 = new C0678w(i12, i0Var, c1067v);
                    c3507s.g0(K10);
                }
                InterfaceC4837r a2 = M0.J.a(C4834o.f54997a, i0Var, (PointerInputEventHandler) K10);
                boolean e11 = c3507s.e(floatToRawIntBits);
                Object K11 = c3507s.K();
                if (e11 || K11 == w6) {
                    K11 = new C0655c(floatToRawIntBits, i12);
                    c3507s.g0(K11);
                }
                AbstractC0659e.a(interfaceC1083l, AbstractC1115o.a(a2, false, (Function1) K11), 0L, c3507s, 0);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r6 = c3507s.r();
        if (r6 != null) {
            r6.f45846d = new B.F(i10, 9, c1067v);
        }
    }

    public static final C5365c l(Q0.a0 a0Var, int i10, C3641D c3641d, d1.J j10, boolean z5, int i11) {
        C5365c c2 = j10 != null ? j10.c(c3641d.f46576b.r(i10)) : C5365c.f58659e;
        float f6 = c2.f58660a;
        int F5 = a0Var.F(k0.f11861a);
        return new C5365c(z5 ? (i11 - f6) - F5 : f6, c2.f58661b, z5 ? i11 - f6 : F5 + f6, c2.f58663d);
    }

    public static final boolean m(int i10, KeyEvent keyEvent) {
        return ((int) (K0.c.E(keyEvent) >> 32)) == i10;
    }

    public static final ArrayList n(List list, Function0 function0) {
        a1 a1Var;
        if (!((Boolean) function0.invoke()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            Q0.L l10 = (Q0.L) list.get(i10);
            Object j10 = l10.j();
            Intrinsics.b(j10, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
            Ag.b bVar = ((C0) j10).f11610a;
            A0 a02 = (A0) bVar.f826b;
            C2834e c2834e = (C2834e) bVar.f827c;
            d1.J j11 = (d1.J) ((H0) a02.f11593a).getValue();
            if (j11 == null) {
                a1Var = new a1(new N5.a(10), 0, 0, 2);
            } else {
                C2834e c2 = A0.c(c2834e, j11);
                if (c2 == null) {
                    a1Var = new a1(new N5.a(11), 0, 0, 2);
                } else {
                    q1.p h6 = q1.q.h(j11.h(c2.f41668b, c2.f41669c).b());
                    a1Var = new a1(new B.I(25, h6), h6.d(), h6.b(), 2);
                }
            }
            int i11 = a1Var.f1118b;
            int i12 = a1Var.f1119c;
            arrayList.add(new Pair(l10.L(AbstractC4630b.i(i11, i11, i12, i12)), (Function0) a1Var.f1120d));
        }
        return arrayList;
    }

    public static final int o(float f6) {
        return Math.round((float) Math.ceil(f6));
    }

    public static final void p(Z z5) {
        C3640C c3640c = z5.f11754e;
        if (c3640c != null) {
            z5.f11768v.invoke(i1.w.a(z5.f11753d.f46608a, null, 0L, 3));
            i1.x xVar = c3640c.f46573a;
            AtomicReference atomicReference = xVar.f46641b;
            while (true) {
                if (atomicReference.compareAndSet(c3640c, null)) {
                    xVar.f46640a.d();
                    break;
                } else if (atomicReference.get() != c3640c) {
                    break;
                }
            }
        }
        z5.f11754e = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final int q(int i10, String str) {
        String str2;
        int i11;
        h2.j u = u();
        Integer num = null;
        if (u != null) {
            Rd.A0.l("Not initialized yet", u.c() == 1);
            Rd.A0.k(str, "charSequence cannot be null");
            Bd.o oVar = u.f46090e.f46080b;
            oVar.getClass();
            if (i10 < 0 || i10 >= str.length()) {
                str2 = str;
                i11 = -1;
            } else {
                if (str instanceof Spanned) {
                    Spanned spanned = (Spanned) str;
                    h2.w[] wVarArr = (h2.w[]) spanned.getSpans(i10, i10 + 1, h2.w.class);
                    if (wVarArr.length > 0) {
                        i11 = spanned.getSpanEnd(wVarArr[0]);
                        str2 = str;
                    }
                }
                str2 = str;
                i11 = ((h2.p) oVar.P(str2, Math.max(0, i10 - 16), Math.min(str.length(), i10 + 16), Integer.MAX_VALUE, true, new h2.p(i10))).f46101c;
            }
            Integer valueOf = Integer.valueOf(i11);
            if (i11 != -1) {
                num = valueOf;
            }
        } else {
            str2 = str;
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str2);
        return characterInstance.following(i10);
    }

    public static final int r(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        while (i10 < length) {
            if (charSequence.charAt(i10) == '\n') {
                return i10;
            }
            i10++;
        }
        return charSequence.length();
    }

    public static final int s(CharSequence charSequence, int i10) {
        while (i10 > 0) {
            if (charSequence.charAt(i10 - 1) == '\n') {
                return i10;
            }
            i10--;
        }
        return 0;
    }

    public static final int t(int i10, String str) {
        h2.j u = u();
        Integer num = null;
        if (u != null) {
            Integer valueOf = Integer.valueOf(u.b(str, Math.max(0, i10 - 1)));
            if (valueOf.intValue() != -1) {
                num = valueOf;
            }
        }
        if (num != null) {
            return num.intValue();
        }
        BreakIterator characterInstance = BreakIterator.getCharacterInstance();
        characterInstance.setText(str);
        return characterInstance.preceding(i10);
    }

    public static final h2.j u() {
        if (!h2.j.d()) {
            return null;
        }
        h2.j a2 = h2.j.a();
        if (a2.c() == 1) {
            return a2;
        }
        return null;
    }

    public static final void v(Z z5, i1.w wVar, i1.q qVar) {
        AbstractC4681f j10 = C4430a.j();
        Function1 e10 = j10 != null ? j10.e() : null;
        AbstractC4681f n = C4430a.n(j10);
        try {
            y0 d7 = z5.d();
            if (d7 == null) {
                return;
            }
            C3640C c3640c = z5.f11754e;
            if (c3640c == null) {
                return;
            }
            InterfaceC0716w c2 = z5.c();
            if (c2 == null) {
                return;
            }
            l0.a(wVar, z5.f11750a, d7.f11994a, c2, c3640c, z5.b(), qVar);
            Unit unit = Unit.INSTANCE;
        } finally {
            C4430a.r(j10, n, e10);
        }
    }

    public static final void w(i1.x xVar, Z z5, i1.w wVar, i1.k kVar, i1.q qVar) {
        C3652h c3652h = z5.f11753d;
        A a2 = z5.f11768v;
        A a10 = z5.f11769w;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C0124a c0124a = new C0124a(c3652h, a2, objectRef, 9);
        i1.r rVar = xVar.f46640a;
        rVar.f(wVar, kVar, c0124a, a10);
        C3640C c3640c = new C3640C(xVar, rVar);
        xVar.f46641b.set(c3640c);
        objectRef.f50892a = c3640c;
        z5.f11754e = c3640c;
        v(z5, wVar, qVar);
    }

    public static final InterfaceC4837r x(InterfaceC4837r interfaceC4837r, C2836g c2836g, d1.M m, Function1 function1, int i10, boolean z5, int i11, int i12, InterfaceC3529h interfaceC3529h, List list, Function1 function12, InterfaceC0077v interfaceC0077v, Function1 function13) {
        return interfaceC4837r.d(C4834o.f54997a).d(new TextAnnotatedStringElement(c2836g, m, interfaceC3529h, function1, i10, z5, i11, i12, list, function12, interfaceC0077v, function13));
    }

    public static final void y(int i10, int i11) {
        if (!(i10 > 0 && i11 > 0)) {
            H.b.a("both minLines " + i10 + " and maxLines " + i11 + " must be greater than zero");
        }
        if (i10 <= i11) {
            return;
        }
        H.b.a("minLines " + i10 + " must be less than or equal to maxLines " + i11);
    }
}
