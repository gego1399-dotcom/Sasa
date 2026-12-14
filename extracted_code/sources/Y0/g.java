package y0;

import A.C0043l;
import Q0.j0;
import S0.AbstractC0880o;
import S0.AbstractC0881p;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import t0.AbstractC4836q;
import z0.C5365c;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f57985a = new int[2];

    /* JADX WARN: Removed duplicated region for block: B:13:0x007c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(y0.x r7, A.C0043l r8) {
        /*
            y0.u r0 = r7.M0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L89
            r1 = 3
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L37
            if (r0 == r3) goto L89
            if (r0 != r1) goto L31
            boolean r0 = i(r7, r8)
            if (r0 != 0) goto L7d
            y0.o r0 = r7.L0()
            boolean r0 = r0.f58006a
            if (r0 == 0) goto L2d
            java.lang.Object r7 = r8.invoke(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L2e
        L2d:
            r7 = r2
        L2e:
            if (r7 == 0) goto L7c
            goto L7d
        L31:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L37:
            y0.x r0 = g(r7)
            java.lang.String r5 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L83
            y0.u r6 = r0.M0()
            int r6 = r6.ordinal()
            if (r6 == 0) goto L7e
            if (r6 == r4) goto L5b
            if (r6 == r3) goto L7e
            if (r6 == r1) goto L55
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L55:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L5b:
            boolean r1 = a(r0, r8)
            if (r1 != 0) goto L7d
            boolean r7 = f(r7, r0, r3, r8)
            if (r7 != 0) goto L7d
            y0.o r7 = r0.L0()
            boolean r7 = r7.f58006a
            if (r7 == 0) goto L7c
            java.lang.Object r7 = r8.invoke(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L7c
            goto L7d
        L7c:
            return r2
        L7d:
            return r4
        L7e:
            boolean r7 = f(r7, r0, r3, r8)
            return r7
        L83:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L89:
            boolean r7 = i(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.g.a(y0.x, A.l):boolean");
    }

    public static final C5365c b(View view, AndroidComposeView androidComposeView) {
        int[] iArr = f57985a;
        view.getLocationInWindow(iArr);
        int i10 = iArr[0];
        int i11 = iArr[1];
        androidComposeView.getLocationInWindow(iArr);
        float f6 = i10 - iArr[0];
        float f10 = i11 - iArr[1];
        return new C5365c(f6, f10, view.getWidth() + f6, view.getHeight() + f10);
    }

    public static final x c(x xVar) {
        x xVar2 = ((l) AbstractC0880o.h(xVar).getFocusOwner()).f58001h;
        if (xVar2 == null || !xVar2.n) {
            return null;
        }
        return xVar2;
    }

    public static final C5365c d(x xVar) {
        NodeCoordinator nodeCoordinator = xVar.f55005h;
        return nodeCoordinator != null ? j0.h(nodeCoordinator).v(nodeCoordinator, false) : C5365c.f58659e;
    }

    public static final boolean e(x xVar, C0043l c0043l) {
        int ordinal = xVar.M0().ordinal();
        if (ordinal != 0) {
            if (ordinal == 1) {
                x g8 = g(xVar);
                if (g8 != null) {
                    return e(g8, c0043l) || f(xVar, g8, 1, c0043l);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (ordinal != 2) {
                if (ordinal == 3) {
                    return xVar.L0().f58006a ? ((Boolean) c0043l.invoke(xVar)).booleanValue() : j(xVar, c0043l);
                }
                throw new NoWhenBranchMatchedException();
            }
        }
        return j(xVar, c0043l);
    }

    public static final boolean f(x xVar, x xVar2, int i10, C0043l c0043l) {
        if (m(xVar, xVar2, i10, c0043l)) {
            return true;
        }
        Boolean bool = (Boolean) l(xVar, i10, new C5280A(((l) AbstractC0880o.h(xVar).getFocusOwner()).f58001h, xVar, xVar2, i10, c0043l, 0));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0026, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final y0.x g(y0.x r8) {
        /*
            t0.q r0 = r8.f54998a
            boolean r0 = r0.n
            r1 = 0
            if (r0 != 0) goto L9
            goto Lac
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitChildren called on an unattached node"
            P0.a.b(r0)
        L10:
            j0.e r0 = new j0.e
            r2 = 16
            t0.q[] r3 = new t0.AbstractC4836q[r2]
            r0.<init>(r3)
            t0.q r8 = r8.f54998a
            t0.q r3 = r8.f55003f
            if (r3 != 0) goto L23
            S0.AbstractC0880o.a(r0, r8)
            goto L26
        L23:
            r0.b(r3)
        L26:
            int r8 = r0.f49737c
            if (r8 == 0) goto Lac
            int r8 = r8 + (-1)
            java.lang.Object r8 = r0.n(r8)
            t0.q r8 = (t0.AbstractC4836q) r8
            int r3 = r8.f55001d
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L3c
            S0.AbstractC0880o.a(r0, r8)
            goto L26
        L3c:
            if (r8 == 0) goto L26
            int r3 = r8.f55000c
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto La9
            r3 = r1
        L45:
            if (r8 == 0) goto L26
            boolean r4 = r8 instanceof y0.x
            r5 = 1
            if (r4 == 0) goto L6e
            y0.x r8 = (y0.x) r8
            t0.q r4 = r8.f54998a
            boolean r4 = r4.n
            if (r4 == 0) goto La4
            y0.u r4 = r8.M0()
            int r4 = r4.ordinal()
            if (r4 == 0) goto L6d
            if (r4 == r5) goto L6d
            r5 = 2
            if (r4 == r5) goto L6d
            r8 = 3
            if (r4 != r8) goto L67
            goto La4
        L67:
            kotlin.NoWhenBranchMatchedException r8 = new kotlin.NoWhenBranchMatchedException
            r8.<init>()
            throw r8
        L6d:
            return r8
        L6e:
            int r4 = r8.f55000c
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto La4
            boolean r4 = r8 instanceof S0.AbstractC0881p
            if (r4 == 0) goto La4
            r4 = r8
            S0.p r4 = (S0.AbstractC0881p) r4
            t0.q r4 = r4.f14868p
            r6 = 0
        L7e:
            if (r4 == 0) goto La1
            int r7 = r4.f55000c
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L9e
            int r6 = r6 + 1
            if (r6 != r5) goto L8c
            r8 = r4
            goto L9e
        L8c:
            if (r3 != 0) goto L95
            j0.e r3 = new j0.e
            t0.q[] r7 = new t0.AbstractC4836q[r2]
            r3.<init>(r7)
        L95:
            if (r8 == 0) goto L9b
            r3.b(r8)
            r8 = r1
        L9b:
            r3.b(r4)
        L9e:
            t0.q r4 = r4.f55003f
            goto L7e
        La1:
            if (r6 != r5) goto La4
            goto L45
        La4:
            t0.q r8 = S0.AbstractC0880o.b(r3)
            goto L45
        La9:
            t0.q r8 = r8.f55003f
            goto L3c
        Lac:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.g.g(y0.x):y0.x");
    }

    public static final boolean h(x xVar) {
        LayoutNode layoutNode;
        NodeCoordinator nodeCoordinator;
        LayoutNode layoutNode2;
        NodeCoordinator nodeCoordinator2 = xVar.f55005h;
        return (nodeCoordinator2 == null || (layoutNode = nodeCoordinator2.f20990p) == null || !layoutNode.K() || (nodeCoordinator = xVar.f55005h) == null || (layoutNode2 = nodeCoordinator.f20990p) == null || !layoutNode2.J()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean i(x xVar, C0043l c0043l) {
        x[] xVarArr = new x[16];
        if (!xVar.f54998a.n) {
            P0.a.b("visitChildren called on an unattached node");
        }
        j0.e eVar = new j0.e(new AbstractC4836q[16]);
        AbstractC4836q abstractC4836q = xVar.f54998a;
        AbstractC4836q abstractC4836q2 = abstractC4836q.f55003f;
        if (abstractC4836q2 == null) {
            AbstractC0880o.a(eVar, abstractC4836q);
        } else {
            eVar.b(abstractC4836q2);
        }
        int i10 = 0;
        while (true) {
            int i11 = eVar.f49737c;
            if (i11 == 0) {
                break;
            }
            AbstractC4836q abstractC4836q3 = (AbstractC4836q) eVar.n(i11 - 1);
            if ((abstractC4836q3.f55001d & 1024) == 0) {
                AbstractC0880o.a(eVar, abstractC4836q3);
            } else {
                while (true) {
                    if (abstractC4836q3 == null) {
                        break;
                    }
                    if ((abstractC4836q3.f55000c & 1024) != 0) {
                        j0.e eVar2 = null;
                        while (abstractC4836q3 != null) {
                            if (abstractC4836q3 instanceof x) {
                                x xVar2 = (x) abstractC4836q3;
                                int i12 = i10 + 1;
                                if (xVarArr.length < i12) {
                                    int length = xVarArr.length;
                                    ?? r10 = new Object[Math.max(i12, length * 2)];
                                    System.arraycopy(xVarArr, 0, r10, 0, length);
                                    xVarArr = r10;
                                }
                                xVarArr[i10] = xVar2;
                                i10 = i12;
                            } else if ((abstractC4836q3.f55000c & 1024) != 0 && (abstractC4836q3 instanceof AbstractC0881p)) {
                                int i13 = 0;
                                for (AbstractC4836q abstractC4836q4 = ((AbstractC0881p) abstractC4836q3).f14868p; abstractC4836q4 != null; abstractC4836q4 = abstractC4836q4.f55003f) {
                                    if ((abstractC4836q4.f55000c & 1024) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            abstractC4836q3 = abstractC4836q4;
                                        } else {
                                            if (eVar2 == null) {
                                                eVar2 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC4836q3 != null) {
                                                eVar2.b(abstractC4836q3);
                                                abstractC4836q3 = null;
                                            }
                                            eVar2.b(abstractC4836q4);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            abstractC4836q3 = AbstractC0880o.b(eVar2);
                        }
                    } else {
                        abstractC4836q3 = abstractC4836q3.f55003f;
                    }
                }
            }
        }
        ArraysKt.b0(xVarArr, z.f58033a, 0, i10);
        int i14 = i10 - 1;
        if (i14 < xVarArr.length) {
            while (i14 >= 0) {
                x xVar3 = xVarArr[i14];
                if (h(xVar3) && a(xVar3, c0043l)) {
                    return true;
                }
                i14--;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean j(x xVar, C0043l c0043l) {
        x[] xVarArr = new x[16];
        if (!xVar.f54998a.n) {
            P0.a.b("visitChildren called on an unattached node");
        }
        j0.e eVar = new j0.e(new AbstractC4836q[16]);
        AbstractC4836q abstractC4836q = xVar.f54998a;
        AbstractC4836q abstractC4836q2 = abstractC4836q.f55003f;
        if (abstractC4836q2 == null) {
            AbstractC0880o.a(eVar, abstractC4836q);
        } else {
            eVar.b(abstractC4836q2);
        }
        int i10 = 0;
        while (true) {
            int i11 = eVar.f49737c;
            if (i11 == 0) {
                break;
            }
            AbstractC4836q abstractC4836q3 = (AbstractC4836q) eVar.n(i11 - 1);
            if ((abstractC4836q3.f55001d & 1024) == 0) {
                AbstractC0880o.a(eVar, abstractC4836q3);
            } else {
                while (true) {
                    if (abstractC4836q3 == null) {
                        break;
                    }
                    if ((abstractC4836q3.f55000c & 1024) != 0) {
                        j0.e eVar2 = null;
                        while (abstractC4836q3 != null) {
                            if (abstractC4836q3 instanceof x) {
                                x xVar2 = (x) abstractC4836q3;
                                int i12 = i10 + 1;
                                if (xVarArr.length < i12) {
                                    int length = xVarArr.length;
                                    ?? r10 = new Object[Math.max(i12, length * 2)];
                                    System.arraycopy(xVarArr, 0, r10, 0, length);
                                    xVarArr = r10;
                                }
                                xVarArr[i10] = xVar2;
                                i10 = i12;
                            } else if ((abstractC4836q3.f55000c & 1024) != 0 && (abstractC4836q3 instanceof AbstractC0881p)) {
                                int i13 = 0;
                                for (AbstractC4836q abstractC4836q4 = ((AbstractC0881p) abstractC4836q3).f14868p; abstractC4836q4 != null; abstractC4836q4 = abstractC4836q4.f55003f) {
                                    if ((abstractC4836q4.f55000c & 1024) != 0) {
                                        i13++;
                                        if (i13 == 1) {
                                            abstractC4836q3 = abstractC4836q4;
                                        } else {
                                            if (eVar2 == null) {
                                                eVar2 = new j0.e(new AbstractC4836q[16]);
                                            }
                                            if (abstractC4836q3 != null) {
                                                eVar2.b(abstractC4836q3);
                                                abstractC4836q3 = null;
                                            }
                                            eVar2.b(abstractC4836q4);
                                        }
                                    }
                                }
                                if (i13 == 1) {
                                }
                            }
                            abstractC4836q3 = AbstractC0880o.b(eVar2);
                        }
                    } else {
                        abstractC4836q3 = abstractC4836q3.f55003f;
                    }
                }
            }
        }
        ArraysKt.b0(xVarArr, z.f58033a, 0, i10);
        for (int i14 = 0; i14 < i10; i14++) {
            x xVar3 = xVarArr[i14];
            if (h(xVar3) && e(xVar3, c0043l)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean k(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if (viewGroup.isFocusable() && !viewGroup.hasFocus()) {
            return viewGroup.requestFocus(num.intValue(), rect);
        }
        if (view instanceof AndroidComposeView) {
            return ((AndroidComposeView) view).requestFocus(num.intValue(), rect);
        }
        if (rect != null) {
            View findNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
            return findNextFocusFromRect != null ? findNextFocusFromRect.requestFocus(num.intValue(), rect) : viewGroup.requestFocus(num.intValue(), rect);
        }
        View findNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, viewGroup.hasFocus() ? viewGroup.findFocus() : null, num.intValue());
        return findNextFocus != null ? findNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x009d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual((Q0.InterfaceC0699e) r5.a(r0), (Q0.InterfaceC0699e) r12.a(r0)) != false) goto L116;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object l(y0.x r12, int r13, kotlin.jvm.functions.Function1 r14) {
        /*
            Method dump skipped, instructions count: 529
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.g.l(y0.x, int, kotlin.jvm.functions.Function1):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x019b A[EDGE_INSN: B:151:0x019b->B:132:0x019b BREAK  A[LOOP:5: B:91:0x012c->B:146:0x012c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012e  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m(y0.x r12, y0.x r13, int r14, A.C0043l r15) {
        /*
            Method dump skipped, instructions count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y0.g.m(y0.x, y0.x, int, A.l):boolean");
    }

    public static final Integer n(int i10) {
        if (i10 == 5) {
            return 33;
        }
        if (i10 == 6) {
            return 130;
        }
        if (i10 == 3) {
            return 17;
        }
        if (i10 == 4) {
            return 66;
        }
        if (i10 == 1) {
            return 2;
        }
        return i10 == 2 ? 1 : null;
    }

    public static final C5286d o(int i10) {
        if (i10 == 1) {
            return new C5286d(2);
        }
        if (i10 == 2) {
            return new C5286d(1);
        }
        if (i10 == 17) {
            return new C5286d(3);
        }
        if (i10 == 33) {
            return new C5286d(5);
        }
        if (i10 == 66) {
            return new C5286d(4);
        }
        if (i10 != 130) {
            return null;
        }
        return new C5286d(6);
    }
}
