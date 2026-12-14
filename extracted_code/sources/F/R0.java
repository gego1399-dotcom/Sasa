package F;

import B.C0136g;
import M0.C0596o;
import dl.InterfaceC3061p0;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public abstract class R0 {

    /* renamed from: a, reason: collision with root package name */
    public static final K f4595a = new K(3, null, 2);

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052 A[LOOP:0: B:11:0x0050->B:12:0x0052, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0040 -> B:10:0x0043). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(M0.N r8, Cj.a r9) {
        /*
            boolean r0 = r9 instanceof F.I0
            if (r0 == 0) goto L13
            r0 = r9
            F.I0 r0 = (F.I0) r0
            int r1 = r0.f4548l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4548l = r1
            goto L18
        L13:
            F.I0 r0 = new F.I0
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f4547k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f4548l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            M0.N r8 = r0.f4546j
            kotlin.ResultKt.a(r9)
            goto L43
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            kotlin.ResultKt.a(r9)
        L36:
            r0.f4546j = r8
            r0.f4548l = r3
            M0.p r9 = M0.p.f10017b
            java.lang.Object r9 = r8.b(r9, r0)
            if (r9 != r1) goto L43
            return r1
        L43:
            M0.o r9 = (M0.C0596o) r9
            java.util.List r2 = r9.f10011a
            r4 = r2
            java.util.Collection r4 = (java.util.Collection) r4
            int r4 = r4.size()
            r5 = 0
            r6 = r5
        L50:
            if (r6 >= r4) goto L5e
            java.lang.Object r7 = r2.get(r6)
            M0.w r7 = (M0.w) r7
            r7.a()
            int r6 = r6 + 1
            goto L50
        L5e:
            java.util.List r9 = r9.f10011a
            r2 = r9
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
        L67:
            if (r5 >= r2) goto L77
            java.lang.Object r4 = r9.get(r5)
            M0.w r4 = (M0.w) r4
            boolean r4 = r4.f10029d
            if (r4 == 0) goto L74
            goto L36
        L74:
            int r5 = r5 + 1
            goto L67
        L77:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: F.R0.a(M0.N, Cj.a):java.lang.Object");
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0055  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004a -> B:10:0x004d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(M0.N r5, boolean r6, M0.p r7, Cj.a r8) {
        /*
            boolean r0 = r8 instanceof F.G0
            if (r0 == 0) goto L13
            r0 = r8
            F.G0 r0 = (F.G0) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            F.G0 r0 = new F.G0
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            boolean r5 = r0.f4532l
            M0.p r6 = r0.f4531k
            M0.N r7 = r0.f4530j
            kotlin.ResultKt.a(r8)
            r4 = r6
            r6 = r5
            r5 = r7
            r7 = r4
            goto L4d
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.a(r8)
        L3e:
            r0.f4530j = r5
            r0.f4531k = r7
            r0.f4532l = r6
            r0.n = r3
            java.lang.Object r8 = r5.b(r7, r0)
            if (r8 != r1) goto L4d
            return r1
        L4d:
            M0.o r8 = (M0.C0596o) r8
            boolean r2 = e(r8, r6)
            if (r2 == 0) goto L3e
            java.util.List r5 = r8.f10011a
            r6 = 0
            java.lang.Object r5 = r5.get(r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: F.R0.b(M0.N, boolean, M0.p, Cj.a):java.lang.Object");
    }

    public static Object d(M0.A a2, Function1 function1, Continuation continuation) {
        Object k10 = dl.J.k(new C0136g(a2, f4595a, null, null, function1, null), continuation);
        return k10 == Bj.h.getCOROUTINE_SUSPENDED() ? k10 : Unit.INSTANCE;
    }

    public static boolean e(C0596o c0596o, boolean z5) {
        List list = c0596o.f10011a;
        int size = list.size();
        int i10 = 0;
        while (true) {
            boolean z6 = true;
            if (i10 >= size) {
                return true;
            }
            M0.w wVar = (M0.w) list.get(i10);
            if (!z5) {
                z6 = M0.v.a(wVar);
            } else if (wVar.b() || wVar.f10033h || !wVar.f10029d) {
                z6 = false;
            }
            if (!z6) {
                return false;
            }
            i10++;
        }
    }

    public static dl.E0 f(dl.G g8, InterfaceC3061p0 interfaceC3061p0, Function2 function2) {
        return dl.J.x(g8, null, dl.H.f42935d, new A.F(interfaceC3061p0, function2, (Continuation) null), 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object g(M0.N r7, M0.p r8, Cj.a r9) {
        /*
            boolean r0 = r9 instanceof F.O0
            if (r0 == 0) goto L13
            r0 = r9
            F.O0 r0 = (F.O0) r0
            int r1 = r0.f4586l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4586l = r1
            goto L18
        L13:
            F.O0 r0 = new F.O0
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.f4585k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f4586l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.jvm.internal.Ref$ObjectRef r7 = r0.f4584j
            kotlin.ResultKt.a(r9)     // Catch: M0.q -> L5c
            goto L59
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            kotlin.ResultKt.a(r9)
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            F.T r2 = F.T.f4602a
            r9.f50892a = r2
            T0.c1 r2 = r7.e()     // Catch: M0.q -> L5c
            long r4 = r2.b()     // Catch: M0.q -> L5c
            F.P0 r2 = new F.P0     // Catch: M0.q -> L5c
            r6 = 0
            r2.<init>(r8, r9, r6)     // Catch: M0.q -> L5c
            r0.f4584j = r9     // Catch: M0.q -> L5c
            r0.f4586l = r3     // Catch: M0.q -> L5c
            java.lang.Object r7 = r7.f(r4, r2, r0)     // Catch: M0.q -> L5c
            if (r7 != r1) goto L58
            return r1
        L58:
            r7 = r9
        L59:
            java.lang.Object r7 = r7.f50892a
            return r7
        L5c:
            F.V r7 = F.V.f4612a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: F.R0.g(M0.N, M0.p, Cj.a):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a6, code lost:
    
        if (r15 == r1) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a6 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object h(M0.N r13, M0.p r14, Cj.a r15) {
        /*
            Method dump skipped, instructions count: 208
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.R0.h(M0.N, M0.p, Cj.a):java.lang.Object");
    }
}
