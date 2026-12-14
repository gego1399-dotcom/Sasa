package q1;

import A0.M;
import A0.P;
import a1.C1108h;
import aa.C1138d;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import com.checkout.components.interfaces.uicustomisation.designtoken.DesignTokens;
import com.checkout.components.ui.utils.extensions.Utils;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.talabat.R;
import d1.C2833d;
import d1.E;
import h0.A0;
import h0.AbstractC3508t;
import h0.AbstractC3510v;
import h0.C3472a;
import h0.C3497m0;
import h0.C3498n;
import h0.C3504q;
import h0.C3507s;
import h0.InterfaceC3500o;
import h0.w0;
import h1.AbstractC3530i;
import i7.C3704a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import o1.C4464a;
import o1.C4475l;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import s0.C4767j;
import t0.C4834o;
import t0.InterfaceC4837r;
import ug.C4935g;
import y.C5248F;
import z0.C5365c;

/* loaded from: classes3.dex */
public abstract class o {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    public static final void a(DesignTokens designTokens, G9.b style, final HintItem hintItem, HintItem hintItem2, final HintItem hintItem3, final Function1 createChallenge, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        int i12;
        final HintItem hintItem4;
        final int i13;
        C4834o c4834o;
        Object obj;
        int i14;
        ?? r11;
        Object obj2;
        final int i15;
        int i16;
        final int i17;
        Intrinsics.d(style, "style");
        W9.p pVar = style.f5682h;
        Intrinsics.d(createChallenge, "createChallenge");
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1364065141);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c3507s.f(designTokens) : c3507s.h(designTokens) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? c3507s.f(style) : c3507s.h(style) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= (i10 & 512) == 0 ? c3507s.f(hintItem) : c3507s.h(hintItem) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? c3507s.f(hintItem2) : c3507s.h(hintItem2) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= (i10 & 32768) == 0 ? c3507s.f(hintItem3) : c3507s.h(hintItem3) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        int i18 = i11;
        if ((i10 & 196608) == 0) {
            i12 = i18 | (c3507s.h(createChallenge) ? 131072 : 65536);
        } else {
            i12 = i18;
        }
        if (c3507s.N(i12 & 1, (i12 & 74899) != 74898)) {
            C4834o c4834o2 = C4834o.f54997a;
            Object obj3 = C3498n.f45850a;
            if (hintItem3 == null) {
                c3507s.W(-2115661181);
                c3507s.p(false);
                r11 = 0;
                i14 = i12;
                c4834o = c4834o2;
                obj = obj3;
            } else {
                c3507s.W(-2115661180);
                W9.p pVar2 = style.f5679e;
                String emboldenPartialText = (String) pVar2.f17849b.f18696a.getValue();
                String value = hintItem3.getValue();
                if (value == null) {
                    value = "";
                }
                String str = value;
                Utils utils = Utils.INSTANCE;
                long d7 = M.d(utils.primaryColor(designTokens));
                Intrinsics.d(emboldenPartialText, "$this$emboldenPartialText");
                int i19 = i12;
                List Q12 = StringsKt.Q1(emboldenPartialText, new String[]{"%s"}, 2, 2);
                C2833d c2833d = new C2833d();
                c2833d.b((String) Q12.get(0));
                boolean z5 = true;
                if (Q12.size() > 1) {
                    int f6 = c2833d.f(new E(d7, 0L, h1.s.f46069i, (h1.o) null, (h1.p) null, (AbstractC3530i) null, (String) null, 0L, (C4464a) null, (o1.p) null, (k1.b) null, 0L, (C4475l) null, (P) null, 65530));
                    try {
                        c2833d.b(str);
                        Unit unit = Unit.INSTANCE;
                        c2833d.d(f6);
                        z5 = true;
                        c2833d.b((String) Q12.get(1));
                    } catch (Throwable th2) {
                        c2833d.d(f6);
                        throw th2;
                    }
                }
                jc.g.a(pVar2, c2833d.g(), null, c3507s, 0);
                InterfaceC4837r a2 = androidx.compose.ui.platform.a.a(c4834o2, "rm_auth_sms_button");
                W9.p pVar3 = style.f5680f;
                long d8 = M.d(utils.actionColor(designTokens));
                boolean z6 = ((i19 & 458752) == 131072 ? z5 : false) | (((i19 & 57344) == 16384 || ((i19 & 32768) != 0 && c3507s.h(hintItem3))) ? z5 : false);
                Object K5 = c3507s.K();
                if (z6 || K5 == obj3) {
                    i13 = 0;
                    K5 = new Function0() { // from class: x9.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i13) {
                                case 0:
                                    createChallenge.invoke(hintItem3);
                                    break;
                                case 1:
                                    createChallenge.invoke(hintItem3);
                                    break;
                                default:
                                    createChallenge.invoke(hintItem3);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    c3507s.g0(K5);
                } else {
                    i13 = 0;
                }
                c4834o = c4834o2;
                obj = obj3;
                boolean z10 = i13;
                i14 = i19;
                j.a(R.drawable.cko_ic_phone, designTokens, pVar3, (Function0) K5, d8, a2, c3507s, (DesignTokens.$stable << 3) | 196608 | ((i19 << 3) & 112));
                c3507s.p(z10);
                r11 = z10;
            }
            if (hintItem == null) {
                c3507s.W(-2114974903);
                c3507s.p(r11);
                obj2 = obj;
                i16 = 1;
            } else {
                c3507s.W(-2114974902);
                InterfaceC4837r a10 = androidx.compose.ui.platform.a.a(c4834o, "rm_auth_whatsapp_button");
                W9.p pVar4 = style.f5681g;
                long d10 = M.d(Utils.INSTANCE.secondaryColor(designTokens));
                boolean z11 = ((i14 & 458752) == 131072 ? true : r11) | (((i14 & 896) == 256 || ((i14 & 512) != 0 && c3507s.h(hintItem))) ? true : r11);
                Object K9 = c3507s.K();
                obj2 = obj;
                if (z11 || K9 == obj2) {
                    i15 = 1;
                    K9 = new Function0() { // from class: x9.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i15) {
                                case 0:
                                    createChallenge.invoke(hintItem);
                                    break;
                                case 1:
                                    createChallenge.invoke(hintItem);
                                    break;
                                default:
                                    createChallenge.invoke(hintItem);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    c3507s.g0(K9);
                } else {
                    i15 = 1;
                }
                i16 = i15;
                j.a(R.drawable.cko_ic_whatsapp, designTokens, pVar4, (Function0) K9, d10, a10, c3507s, (DesignTokens.$stable << 3) | 196608 | ((i14 << 3) & 112));
                c3507s.p(r11);
            }
            if (hintItem2 == null) {
                c3507s.W(-2114572709);
                c3507s.p(r11);
                hintItem4 = hintItem2;
            } else {
                c3507s.W(-2114572708);
                C1138d c1138d = pVar.f17848a;
                InterfaceC4837r interfaceC4837r = c1138d.f19884a;
                C1108h c1108h = new C1108h(r11);
                int i20 = (i14 & 458752) == 131072 ? i16 : r11;
                if ((i14 & 7168) != 2048) {
                    hintItem4 = hintItem2;
                    if ((i14 & 4096) == 0 || !c3507s.h(hintItem4)) {
                        i16 = r11;
                    }
                } else {
                    hintItem4 = hintItem2;
                }
                int i21 = i20 | i16;
                Object K10 = c3507s.K();
                if (i21 != 0 || K10 == obj2) {
                    i17 = 2;
                    K10 = new Function0() { // from class: x9.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            switch (i17) {
                                case 0:
                                    createChallenge.invoke(hintItem4);
                                    break;
                                case 1:
                                    createChallenge.invoke(hintItem4);
                                    break;
                                default:
                                    createChallenge.invoke(hintItem4);
                                    break;
                            }
                            return Unit.INSTANCE;
                        }
                    };
                    c3507s.g0(K10);
                } else {
                    i17 = 2;
                }
                Ol.d.c(C1138d.a(c1138d, androidx.compose.ui.platform.a.a(androidx.compose.foundation.layout.b.f(androidx.compose.foundation.a.e(interfaceC4837r, null, c1108h, (Function0) K10, 11), 8, i17), "rm_auth_email_button"), null, 126), pVar.f17849b, c3507s, r11);
                c3507s.p(r11);
            }
        } else {
            hintItem4 = hintItem2;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3704a(designTokens, style, hintItem, hintItem4, hintItem3, createChallenge, i10, 2);
        }
    }

    public static final C5365c b(long j10, long j11) {
        int i10 = (int) (j10 >> 32);
        int i11 = (int) (j10 & 4294967295L);
        return new C5365c(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11), Float.intBitsToFloat((int) (j11 >> 32)) + Float.intBitsToFloat(i10), Float.intBitsToFloat((int) (j11 & 4294967295L)) + Float.intBitsToFloat(i11));
    }

    public static int c(W9.p pVar, int i10) {
        return AbstractC1704b.e(pVar, i10, 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [s0.a, s0.j] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v3, types: [h0.a] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Integer] */
    public static final List d(A0 a02, Integer num, int i10, Integer num2) {
        int i11;
        C5248F c5248f;
        if (a02.f45703w || a02.p() == 0) {
            return CollectionsKt.emptyList();
        }
        ?? c4767j = new C4767j(a02);
        if (num2 != null) {
            i11 = num2.intValue();
        } else {
            i11 = a02.f45702v;
            if (i11 < 0) {
                i11 = a02.D(i10, a02.f45685b);
            }
        }
        if (num == 0) {
            int M8 = a02.f45692i - a02.M(a02.r(i10), a02.f45685b);
            y.z zVar = a02.f45700s;
            num = Integer.valueOf(M8 + ((zVar == null || (c5248f = (C5248F) zVar.b(i10)) == null) ? 0 : c5248f.f57894b));
        }
        while (i10 >= 0) {
            c4767j.c(a02.N(i10), num);
            num = a02.b(i10);
            if (i11 >= 0) {
                int i12 = i11;
                i11 = a02.D(i11, a02.f45685b);
                i10 = i12;
            } else {
                i10 = i11;
            }
        }
        return c4767j.f54716a;
    }

    public static final Integer e(w0 w0Var, AbstractC3510v abstractC3510v, int i10, int i11) {
        Integer e10;
        int[] iArr = w0Var.f45967b;
        while (true) {
            if (i10 >= i11) {
                return null;
            }
            int i12 = iArr[(i10 * 5) + 3] + i10;
            if (w0Var.j(i10) && w0Var.i(i10) == 206 && Intrinsics.areEqual(w0Var.p(i10, iArr), AbstractC3508t.f45955e)) {
                Object h6 = w0Var.h(i10, 0);
                C3504q c3504q = h6 instanceof C3504q ? (C3504q) h6 : null;
                if (c3504q != null && Intrinsics.areEqual(c3504q.f45878a, abstractC3510v)) {
                    return Integer.valueOf(i10);
                }
            }
            if (w0Var.d(i10) && (e10 = e(w0Var, abstractC3510v, i10 + 1, i12)) != null) {
                return Integer.valueOf(e10.intValue());
            }
            i10 = i12;
        }
    }

    public static C4935g f(List list) {
        return new C4935g((Boolean) list.get(0), (Boolean) list.get(1), (Boolean) list.get(2));
    }

    public static final long g(long j10) {
        return (Math.round(Float.intBitsToFloat((int) (j10 & 4294967295L))) & 4294967295L) | (Math.round(Float.intBitsToFloat((int) (j10 >> 32))) << 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [s0.a, s0.j] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    public static final ArrayList h(w0 w0Var, int i10, Integer num) {
        ?? c4767j = new C4767j(w0Var);
        int q5 = w0Var.q(i10);
        C3472a a2 = w0Var.a(i10);
        while (i10 >= 0) {
            c4767j.c(w0Var.f45966a.w(i10), num);
            if (q5 >= 0) {
                C3472a c3472a = a2;
                a2 = w0Var.a(q5);
                i10 = q5;
                q5 = w0Var.q(q5);
                num = c3472a;
            } else {
                i10 = q5;
                num = a2;
            }
        }
        return c4767j.f54716a;
    }
}
