package y0;

import A.C0043l;
import A0.M;
import S0.AbstractC0863d0;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import S0.C0871h0;
import S0.F0;
import T0.A0;
import T0.C0932v;
import a1.AbstractC1110j;
import a1.C1111k;
import android.graphics.Rect;
import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.compose.ui.focus.FocusOwnerImpl$modifier$1;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.platform.AndroidComposeView;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t0.AbstractC4836q;
import u0.C4894a;
import y.C5246D;
import y.C5248F;
import y0.l;
import z0.C5365c;

/* loaded from: classes3.dex */
public final class l implements j {

    /* renamed from: a, reason: collision with root package name */
    public final AndroidComposeView f57994a;

    /* renamed from: b, reason: collision with root package name */
    public final AndroidComposeView f57995b;

    /* renamed from: d, reason: collision with root package name */
    public final h f57997d;

    /* renamed from: f, reason: collision with root package name */
    public C5246D f57999f;

    /* renamed from: h, reason: collision with root package name */
    public x f58001h;

    /* renamed from: c, reason: collision with root package name */
    public final x f57996c = new x(2, 6, null);

    /* renamed from: e, reason: collision with root package name */
    public final FocusOwnerImpl$modifier$1 f57998e = new AbstractC0863d0() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        public final boolean equals(Object obj) {
            return obj == this;
        }

        @Override // S0.AbstractC0863d0
        public final AbstractC4836q h() {
            return l.this.f57996c;
        }

        public final int hashCode() {
            return l.this.f57996c.hashCode();
        }

        @Override // S0.AbstractC0863d0
        public final /* bridge */ /* synthetic */ void i(AbstractC4836q abstractC4836q) {
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final C5248F f58000g = new C5248F(1);

    /* JADX WARN: Type inference failed for: r4v3, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public l(AndroidComposeView androidComposeView, AndroidComposeView androidComposeView2) {
        this.f57994a = androidComposeView;
        this.f57995b = androidComposeView2;
        this.f57997d = new h(this, androidComposeView2);
    }

    public final boolean b(boolean z5) {
        C0871h0 c0871h0;
        x xVar = this.f58001h;
        if (xVar != null) {
            h(null);
            xVar.K0(u.f58022a, u.f58025d);
            if (!xVar.f54998a.n) {
                P0.a.b("visitAncestors called on an unattached node");
            }
            AbstractC4836q abstractC4836q = xVar.f54998a.f55002e;
            LayoutNode g8 = AbstractC0880o.g(xVar);
            while (g8 != null) {
                if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 1024) != 0) {
                    while (abstractC4836q != null) {
                        if ((abstractC4836q.f55000c & 1024) != 0) {
                            j0.e eVar = null;
                            AbstractC4836q abstractC4836q2 = abstractC4836q;
                            while (abstractC4836q2 != null) {
                                if (abstractC4836q2 instanceof x) {
                                    ((x) abstractC4836q2).K0(u.f58023b, u.f58025d);
                                } else if ((abstractC4836q2.f55000c & 1024) != 0 && (abstractC4836q2 instanceof AbstractC0881p)) {
                                    int i10 = 0;
                                    for (AbstractC4836q abstractC4836q3 = ((AbstractC0881p) abstractC4836q2).f14868p; abstractC4836q3 != null; abstractC4836q3 = abstractC4836q3.f55003f) {
                                        if ((abstractC4836q3.f55000c & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                abstractC4836q2 = abstractC4836q3;
                                            } else {
                                                if (eVar == null) {
                                                    eVar = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC4836q2 != null) {
                                                    eVar.b(abstractC4836q2);
                                                    abstractC4836q2 = null;
                                                }
                                                eVar.b(abstractC4836q3);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                abstractC4836q2 = AbstractC0880o.b(eVar);
                            }
                        }
                        abstractC4836q = abstractC4836q.f55002e;
                    }
                }
                g8 = g8.v();
                abstractC4836q = (g8 == null || (c0871h0 = g8.f20938E) == null) ? null : (F0) c0871h0.f14819f;
            }
        }
        return true;
    }

    public final boolean c(int i10, boolean z5, boolean z6) {
        boolean z10 = true;
        if (z5) {
            b(z5);
        } else {
            int ordinal = y.b(this.f57996c, i10).ordinal();
            if (ordinal == 0) {
                b(z5);
            } else {
                if (ordinal != 1 && ordinal != 2 && ordinal != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                z10 = false;
            }
        }
        if (z10 && z6) {
            d();
        }
        return z10;
    }

    public final void d() {
        AndroidComposeView androidComposeView = this.f57994a;
        if (androidComposeView.isFocused() || androidComposeView.hasFocus()) {
            androidComposeView.clearFocus();
        } else if (androidComposeView.hasFocus()) {
            View findFocus = androidComposeView.findFocus();
            if (findFocus != null) {
                findFocus.clearFocus();
            }
            androidComposeView.clearFocus();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x005a, code lost:
    
        if (r8 == null) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0176 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x0007, B:5:0x000e, B:9:0x001c, B:13:0x0026, B:16:0x0032, B:18:0x0038, B:19:0x003d, B:21:0x0045, B:23:0x004a, B:25:0x0050, B:29:0x0056, B:34:0x0176, B:36:0x017c, B:37:0x017f, B:39:0x018a, B:42:0x0198, B:46:0x01a2, B:81:0x01a8, B:82:0x01ad, B:75:0x01e9, B:48:0x01b1, B:50:0x01b7, B:52:0x01bb, B:54:0x01c3, B:56:0x01c9, B:58:0x01cd, B:62:0x01d3, B:64:0x01dc, B:65:0x01e0, B:60:0x01e3, B:84:0x01ee, B:87:0x01f1, B:89:0x01f7, B:96:0x01fb, B:101:0x0204, B:103:0x020c, B:111:0x0223, B:112:0x0225, B:113:0x0233, B:115:0x0237, B:154:0x023b, B:149:0x0293, B:117:0x0247, B:119:0x0250, B:121:0x0254, B:123:0x025b, B:125:0x0261, B:127:0x0265, B:130:0x026a, B:132:0x0270, B:133:0x0277, B:135:0x027f, B:136:0x0284, B:138:0x028a, B:129:0x028d, B:160:0x029e, B:164:0x02ae, B:165:0x02bc, B:167:0x02c0, B:206:0x02c4, B:201:0x031c, B:169:0x02d0, B:171:0x02d9, B:173:0x02dd, B:175:0x02e4, B:177:0x02ea, B:179:0x02ee, B:182:0x02f3, B:184:0x02f9, B:185:0x0300, B:187:0x0308, B:188:0x030d, B:190:0x0313, B:181:0x0316, B:213:0x0329, B:215:0x0330, B:222:0x0343, B:223:0x0345, B:230:0x005e, B:232:0x0064, B:233:0x0067, B:235:0x006f, B:238:0x007d, B:242:0x0087, B:277:0x00de, B:279:0x00e2, B:244:0x008c, B:246:0x0092, B:248:0x0096, B:250:0x009e, B:252:0x00a4, B:254:0x00a8, B:258:0x00ae, B:260:0x00b7, B:261:0x00bb, B:256:0x00be, B:267:0x00c4, B:281:0x00c9, B:284:0x00cc, B:286:0x00d2, B:293:0x00d6, B:298:0x00e8, B:300:0x00ee, B:301:0x00f1, B:303:0x00fb, B:306:0x0109, B:310:0x0113, B:345:0x016a, B:347:0x016e, B:312:0x0118, B:314:0x011e, B:316:0x0122, B:318:0x012a, B:320:0x0130, B:322:0x0134, B:326:0x013a, B:328:0x0143, B:329:0x0147, B:324:0x014a, B:335:0x0150, B:350:0x0155, B:353:0x0158, B:355:0x015e, B:362:0x0162), top: B:2:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(android.view.KeyEvent r14, kotlin.jvm.functions.Function0 r15) {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l.e(android.view.KeyEvent, kotlin.jvm.functions.Function0):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v14, types: [S0.F0] */
    /* JADX WARN: Type inference failed for: r3v8, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r5v12, types: [y0.x] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14, types: [t0.q] */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v4, types: [j0.e] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [j0.e] */
    public final Boolean f(int i10, C5365c c5365c, Function1 function1) {
        Boolean bool;
        boolean a2;
        Boolean bool2;
        C0871h0 c0871h0;
        x xVar = this.f57996c;
        x c2 = g.c(xVar);
        int i11 = 4;
        AndroidComposeView androidComposeView = this.f57995b;
        if (c2 != null) {
            q1.t layoutDirection = androidComposeView.getLayoutDirection();
            bool = null;
            o L02 = c2.L0();
            q qVar = L02.f58013h;
            q qVar2 = L02.f58014i;
            if (i10 == 1) {
                qVar = L02.f58007b;
            } else if (i10 == 2) {
                qVar = L02.f58008c;
            } else if (i10 == 5) {
                qVar = L02.f58009d;
            } else if (i10 == 6) {
                qVar = L02.f58010e;
            } else if (i10 == 3) {
                int ordinal = layoutDirection.ordinal();
                if (ordinal != 0) {
                    if (ordinal != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    qVar = qVar2;
                }
                if (qVar == q.f58017b) {
                    qVar = null;
                }
                if (qVar == null) {
                    qVar = L02.f58011f;
                }
            } else if (i10 == 4) {
                int ordinal2 = layoutDirection.ordinal();
                if (ordinal2 == 0) {
                    qVar = qVar2;
                } else if (ordinal2 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                if (qVar == q.f58017b) {
                    qVar = null;
                }
                if (qVar == null) {
                    qVar = L02.f58012g;
                }
            } else {
                if (i10 != 7 && i10 != 8) {
                    throw new IllegalStateException("invalid FocusDirection");
                }
                C5283a c5283a = new C5283a(i10);
                l lVar = (l) AbstractC0880o.h(c2).getFocusOwner();
                x xVar2 = lVar.f58001h;
                if (i10 == 7) {
                    L02.f58015j.invoke(c5283a);
                } else {
                    L02.f58016k.invoke(c5283a);
                }
                qVar = c5283a.f57976b ? q.f58018c : xVar2 != lVar.f58001h ? q.f58019d : q.f58017b;
            }
            if (!Intrinsics.areEqual(qVar, q.f58018c)) {
                if (Intrinsics.areEqual(qVar, q.f58019d)) {
                    x c4 = g.c(xVar);
                    if (c4 != null) {
                        return (Boolean) function1.invoke(c4);
                    }
                } else if (!Intrinsics.areEqual(qVar, q.f58017b)) {
                    return Boolean.valueOf(qVar.a(function1));
                }
            }
            return bool;
        }
        bool = null;
        c2 = null;
        q1.t layoutDirection2 = androidComposeView.getLayoutDirection();
        C0043l c0043l = new C0043l(c2, this, function1, 10);
        if (i10 == 1 || i10 == 2) {
            if (i10 == 1) {
                a2 = g.e(xVar, c0043l);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("This function should only be used for 1-D focus search");
                }
                a2 = g.a(xVar, c0043l);
            }
            return Boolean.valueOf(a2);
        }
        if (i10 == 3 || i10 == 4 || i10 == 5 || i10 == 6) {
            return AbstractC5282C.k(i10, c0043l, xVar, c5365c);
        }
        if (i10 == 7) {
            int ordinal3 = layoutDirection2.ordinal();
            if (ordinal3 != 0) {
                if (ordinal3 != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                i11 = 3;
            }
            x c10 = g.c(xVar);
            if (c10 != null) {
                return AbstractC5282C.k(i11, c0043l, c10, c5365c);
            }
            return bool;
        }
        if (i10 != 8) {
            throw new IllegalStateException(("Focus search invoked with invalid FocusDirection " + ((Object) C5286d.a(i10))).toString());
        }
        x c11 = g.c(xVar);
        boolean z5 = false;
        if (c11 != null) {
            if (!c11.f54998a.n) {
                P0.a.b("visitAncestors called on an unattached node");
            }
            ?? r32 = c11.f54998a.f55002e;
            LayoutNode g8 = AbstractC0880o.g(c11);
            loop0: while (g8 != null) {
                if ((((AbstractC4836q) g8.f20938E.f14820g).f55001d & 1024) != 0) {
                    for (AbstractC4836q abstractC4836q = r32; abstractC4836q != null; abstractC4836q = abstractC4836q.f55002e) {
                        if ((abstractC4836q.f55000c & 1024) != 0) {
                            AbstractC0881p abstractC0881p = abstractC4836q;
                            ?? r6 = bool;
                            while (abstractC0881p != 0) {
                                if (abstractC0881p instanceof x) {
                                    ?? r5 = (x) abstractC0881p;
                                    if (r5.L0().f58006a) {
                                        bool2 = r5;
                                        break loop0;
                                    }
                                } else if ((abstractC0881p.f55000c & 1024) != 0 && (abstractC0881p instanceof AbstractC0881p)) {
                                    AbstractC4836q abstractC4836q2 = abstractC0881p.f14868p;
                                    int i12 = 0;
                                    abstractC0881p = abstractC0881p;
                                    r6 = r6;
                                    while (abstractC4836q2 != null) {
                                        if ((abstractC4836q2.f55000c & 1024) != 0) {
                                            i12++;
                                            r6 = r6;
                                            if (i12 == 1) {
                                                abstractC0881p = abstractC4836q2;
                                            } else {
                                                if (r6 == 0) {
                                                    r6 = new j0.e(new AbstractC4836q[16]);
                                                }
                                                if (abstractC0881p != 0) {
                                                    r6.b(abstractC0881p);
                                                    abstractC0881p = bool;
                                                }
                                                r6.b(abstractC4836q2);
                                            }
                                        }
                                        abstractC4836q2 = abstractC4836q2.f55003f;
                                        abstractC0881p = abstractC0881p;
                                        r6 = r6;
                                    }
                                    if (i12 == 1) {
                                    }
                                }
                                abstractC0881p = AbstractC0880o.b(r6);
                            }
                        }
                    }
                }
                g8 = g8.v();
                r32 = (g8 == null || (c0871h0 = g8.f20938E) == null) ? bool : (F0) c0871h0.f14819f;
            }
        }
        bool2 = bool;
        if (bool2 != null && !Intrinsics.areEqual(bool2, xVar)) {
            z5 = ((Boolean) c0043l.invoke(bool2)).booleanValue();
        }
        return Boolean.valueOf(z5);
    }

    public final boolean g(int i10) {
        boolean z5;
        View a2;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.f50892a = Boolean.FALSE;
        x xVar = this.f58001h;
        AndroidComposeView androidComposeView = this.f57994a;
        Boolean f6 = f(i10, androidComposeView.getEmbeddedViewFocusRect(), new k(objectRef, i10));
        if (!Intrinsics.areEqual(f6, Boolean.TRUE) || xVar == this.f58001h) {
            if (f6 != null && objectRef.f50892a != null) {
                if (!f6.booleanValue() || !((Boolean) objectRef.f50892a).booleanValue()) {
                    if (i10 != 1 && i10 != 2) {
                        if (i10 != 7 && i10 != 8) {
                            Integer n = g.n(i10);
                            if (n == null) {
                                throw new IllegalStateException("Invalid focus direction");
                            }
                            int intValue = n.intValue();
                            C5365c embeddedViewFocusRect = androidComposeView.getEmbeddedViewFocusRect();
                            Rect v10 = embeddedViewFocusRect != null ? M.v(embeddedViewFocusRect) : null;
                            Object obj = A0.f15169f.get();
                            Intrinsics.checkNotNull(obj);
                            A0 a02 = (A0) obj;
                            if (v10 == null) {
                                a2 = a02.b(intValue, androidComposeView.findFocus(), androidComposeView);
                            } else {
                                a02.f15170a.set(v10);
                                Rect rect = a02.f15170a;
                                ArrayList<View> arrayList = a02.f15174e;
                                try {
                                    arrayList.clear();
                                    androidComposeView.addFocusables(arrayList, intValue, androidComposeView.isInTouchMode() ? 1 : 0);
                                    a2 = arrayList.isEmpty() ? null : a02.a(intValue, rect, null, androidComposeView, arrayList);
                                    arrayList.clear();
                                } catch (Throwable th2) {
                                    arrayList.clear();
                                    throw th2;
                                }
                            }
                            if (a2 != null) {
                                z5 = g.k(a2, Integer.valueOf(intValue), v10);
                                if (!z5) {
                                }
                            }
                        }
                        z5 = false;
                        if (!z5) {
                        }
                    } else if (c(i10, false, false)) {
                        Boolean f10 = f(i10, null, new C0932v(i10, 2));
                        if (f10 != null ? f10.booleanValue() : false) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final void h(x xVar) {
        LayoutNode g8;
        C1111k x10;
        LayoutNode g9;
        C1111k x11;
        x xVar2 = this.f58001h;
        this.f58001h = xVar;
        C5248F c5248f = this.f58000g;
        Object[] objArr = c5248f.f57893a;
        int i10 = c5248f.f57894b;
        for (int i11 = 0; i11 < i10; i11++) {
            u0.c cVar = (u0.c) objArr[i11];
            cVar.getClass();
            if (xVar2 != null && (g9 = AbstractC0880o.g(xVar2)) != null && (x11 = g9.x()) != null && x11.f19655a.b(AbstractC1110j.f19638g)) {
                ((AutofillManager) cVar.f55285a.f53358b).notifyViewExited(cVar.f55287c, g9.f20951b);
            }
            if (xVar != null && (g8 = AbstractC0880o.g(xVar)) != null && (x10 = g8.x()) != null && x10.f19655a.b(AbstractC1110j.f19638g)) {
                int i12 = g8.f20951b;
                cVar.f55288d.f22617a.o(i12, new C4894a(cVar, i12));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0345, code lost:
    
        if (((r7 & ((~r7) << 6)) & (-9187201950435737472L)) == 0) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0347, code lost:
    
        r11 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009b, code lost:
    
        r36 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        if (((r9 & ((~r9) << 6)) & (-9187201950435737472L)) == r36) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a7, code lost:
    
        r3 = r4.b(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ad, code lost:
    
        if (r4.f57846e != 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00be, code lost:
    
        if (((r4.f57842a[r3 >> 3] >> ((r3 & 7) << 3)) & 255) != 254) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00c6, code lost:
    
        r3 = r4.f57844c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00c8, code lost:
    
        if (r3 <= r5) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ca, code lost:
    
        r15 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00db, code lost:
    
        if (java.lang.Long.compareUnsigned(r4.f57845d * 32, r3 * 25) > 0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00dd, code lost:
    
        r3 = r4.f57842a;
        r8 = r4.f57844c;
        r9 = r4.f57843b;
        r10 = (r8 + 7) >> 3;
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00e9, code lost:
    
        if (r13 >= r10) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00eb, code lost:
    
        r14 = r5;
        r5 = r3[r13] & (-9187201950435737472L);
        r3[r13] = (-72340172838076674L) & ((~r5) + (r5 >>> 7));
        r13 = r13 + 1;
        r5 = r14;
        r15 = r15;
        r6 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x010b, code lost:
    
        r32 = r6;
        r17 = r15;
        r5 = kotlin.collections.ArraysKt.L(r3);
        r6 = r5 - 1;
        r3[r6] = (r3[r6] & 72057594037927935L) | (-72057594037927936L);
        r3[r5] = r3[0];
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x012c, code lost:
    
        if (r5 == r8) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x012e, code lost:
    
        r6 = r5 >> 3;
        r10 = (r5 & 7) << 3;
        r13 = (r3[r6] >> r10) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x013b, code lost:
    
        if (r13 != r17) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0142, code lost:
    
        if (r13 == 254) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0145, code lost:
    
        r13 = java.lang.Long.hashCode(r9[r5]) * r31;
        r14 = (r13 ^ (r13 << 16)) >>> 7;
        r15 = r4.b(r14);
        r14 = r14 & r8;
        r33 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0166, code lost:
    
        if ((((r15 - r14) & r8) / 8) != (((r5 - r14) & r8) / 8)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0168, code lost:
    
        r3[r6] = (r3[r6] & (~(255 << r10))) | ((r13 & 127) << r10);
        r3[r3.length - 1] = (r3[0] & 72057594037927935L) | Long.MIN_VALUE;
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0186, code lost:
    
        r7 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0189, code lost:
    
        r7 = r5;
        r5 = r15 >> 3;
        r34 = r3[r5];
        r6 = (r15 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x019a, code lost:
    
        if (((r34 >> r6) & 255) != r17) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x019c, code lost:
    
        r3[r5] = (r34 & (~(255 << r6))) | ((r13 & 127) << r6);
        r3[r6] = (r3[r6] & (~(255 << r10))) | (r17 << r10);
        r9[r15] = r9[r7];
        r9[r7] = r36;
        r5 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01db, code lost:
    
        r3[r3.length - 1] = (r3[0] & 72057594037927935L) | Long.MIN_VALUE;
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01c0, code lost:
    
        r3[r5] = ((r13 & 127) << r6) | (r34 & (~(255 << r6)));
        r5 = r9[r15];
        r9[r15] = r9[r7];
        r9[r7] = r5;
        r5 = r7 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x013d, code lost:
    
        r5 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01e9, code lost:
    
        r33 = r7;
        r4.f57846e = y.S.a(r4.f57844c) - r4.f57845d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0279, code lost:
    
        r3 = r4.b(r32);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x027d, code lost:
    
        r32 = r3;
        r4.f57845d++;
        r3 = r4.f57846e;
        r5 = r4.f57842a;
        r6 = r32 >> 3;
        r7 = r5[r6];
        r9 = (r32 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0297, code lost:
    
        if (((r7 >> r9) & 255) != r17) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0299, code lost:
    
        r21 = r33 ? 1 : 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x029b, code lost:
    
        r4.f57846e = r3 - r21;
        r3 = r4.f57844c;
        r7 = (r7 & (~(255 << r9))) | (r11 << r9);
        r5[r6] = r7;
        r5[(((r32 - 7) & r3) + (r3 & 7)) >> 3] = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01fa, code lost:
    
        r17 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01fc, code lost:
    
        r32 = r6;
        r33 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0204, code lost:
    
        r3 = y.S.b(r4.f57844c);
        r5 = r4.f57842a;
        r6 = r4.f57843b;
        r7 = r4.f57844c;
        r4.c(r3);
        r3 = r4.f57842a;
        r8 = r4.f57843b;
        r9 = r4.f57844c;
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x021b, code lost:
    
        if (r10 >= r7) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x022a, code lost:
    
        if (((r5[r10 >> 3] >> ((r10 & 7) << 3)) & 255) >= r17) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x022c, code lost:
    
        r13 = r6[r10];
        r15 = java.lang.Long.hashCode(r13) * r31;
        r15 = r15 ^ (r15 << 16);
        r16 = r3;
        r3 = r4.b(r15 >>> 7);
        r19 = r5;
        r20 = r6;
        r5 = r15 & 127;
        r15 = r3 >> 3;
        r22 = (r3 & 7) << 3;
        r5 = (r16[r15] & (~(255 << r22))) | (r5 << r22);
        r16[r15] = r5;
        r16[(((r3 - 7) & r9) + (r9 & 7)) >> 3] = r5;
        r8[r3] = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0270, code lost:
    
        r10 = r10 + 1;
        r3 = r16;
        r5 = r19;
        r6 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x026a, code lost:
    
        r16 = r3;
        r19 = r5;
        r20 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0201, code lost:
    
        r17 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x00c0, code lost:
    
        r33 = true;
        r17 = 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(android.view.KeyEvent r41) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.l.i(android.view.KeyEvent):boolean");
    }
}
