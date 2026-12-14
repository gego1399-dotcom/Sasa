package F;

import M0.C0596o;
import java.util.List;

/* renamed from: F.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0367z {

    /* renamed from: a, reason: collision with root package name */
    public static final float f4777a = ((float) 0.125d) / 18;

    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c7, code lost:
    
        if (z0.C5364b.b(M0.v.g(r11, true), 0) == false) goto L47;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x0062 -> B:10:0x0067). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(M0.N r17, long r18, Cj.c r20) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: F.AbstractC0367z.a(M0.N, long, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00a3 A[Catch: q -> 0x00ac, TRY_LEAVE, TryCatch #0 {q -> 0x00ac, blocks: (B:11:0x002c, B:12:0x009f, B:14:0x00a3, B:34:0x0085), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    /* JADX WARN: Type inference failed for: r10v3, types: [kotlin.jvm.internal.Ref$ObjectRef] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(M0.N r9, long r10, Cj.c r12) {
        /*
            boolean r0 = r12 instanceof F.C0362v
            if (r0 == 0) goto L13
            r0 = r12
            F.v r0 = (F.C0362v) r0
            int r1 = r0.n
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.n = r1
            goto L18
        L13:
            F.v r0 = new F.v
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.n
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            kotlin.jvm.internal.s r9 = r0.f4735l
            kotlin.jvm.internal.Ref$ObjectRef r10 = r0.f4734k
            M0.w r11 = r0.f4733j
            kotlin.ResultKt.a(r12)     // Catch: M0.q -> Lac
            goto L9f
        L31:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L39:
            kotlin.ResultKt.a(r12)
            M0.O r12 = r9.f9963f
            M0.o r12 = r12.f9968s
            boolean r12 = d(r12, r10)
            if (r12 == 0) goto L47
            goto Lab
        L47:
            M0.O r12 = r9.f9963f
            M0.o r12 = r12.f9968s
            java.util.List r12 = r12.f10011a
            r2 = r12
            java.util.Collection r2 = (java.util.Collection) r2
            int r2 = r2.size()
            r5 = 0
        L55:
            if (r5 >= r2) goto L6a
            java.lang.Object r6 = r12.get(r5)
            r7 = r6
            M0.w r7 = (M0.w) r7
            long r7 = r7.f10026a
            boolean r7 = M0.v.d(r7, r10)
            if (r7 == 0) goto L67
            goto L6b
        L67:
            int r5 = r5 + 1
            goto L55
        L6a:
            r6 = r4
        L6b:
            r11 = r6
            M0.w r11 = (M0.w) r11
            if (r11 != 0) goto L71
            goto Lab
        L71:
            kotlin.jvm.internal.Ref$ObjectRef r10 = new kotlin.jvm.internal.Ref$ObjectRef
            r10.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r12 = new kotlin.jvm.internal.Ref$ObjectRef
            r12.<init>()
            r12.f50892a = r11
            T0.c1 r2 = r9.e()
            long r5 = r2.b()
            kotlin.jvm.internal.s r2 = new kotlin.jvm.internal.s     // Catch: M0.q -> Lac
            r2.<init>()     // Catch: M0.q -> Lac
            F.w r7 = new F.w     // Catch: M0.q -> Lac
            r7.<init>(r2, r12, r10, r4)     // Catch: M0.q -> Lac
            r0.f4733j = r11     // Catch: M0.q -> Lac
            r0.f4734k = r10     // Catch: M0.q -> Lac
            r0.f4735l = r2     // Catch: M0.q -> Lac
            r0.n = r3     // Catch: M0.q -> Lac
            java.lang.Object r9 = r9.f(r5, r7, r0)     // Catch: M0.q -> Lac
            if (r9 != r1) goto L9e
            return r1
        L9e:
            r9 = r2
        L9f:
            boolean r9 = r9.f50898a     // Catch: M0.q -> Lac
            if (r9 == 0) goto Lab
            java.lang.Object r9 = r10.f50892a     // Catch: M0.q -> Lac
            M0.w r9 = (M0.w) r9     // Catch: M0.q -> Lac
            if (r9 != 0) goto Laa
            return r11
        Laa:
            return r9
        Lab:
            return r4
        Lac:
            java.lang.Object r9 = r10.f50892a
            M0.w r9 = (M0.w) r9
            if (r9 != 0) goto Lb3
            goto Lb4
        Lb3:
            r11 = r9
        Lb4:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: F.AbstractC0367z.b(M0.N, long, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0049 -> B:10:0x004c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(M0.N r4, long r5, kotlin.jvm.functions.Function1 r7, Cj.c r8) {
        /*
            boolean r0 = r8 instanceof F.C0366y
            if (r0 == 0) goto L13
            r0 = r8
            F.y r0 = (F.C0366y) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            F.y r0 = new F.y
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f4765l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            kotlin.jvm.functions.Function1 r4 = r0.f4764k
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            M0.N r5 = r0.f4763j
            kotlin.ResultKt.a(r8)
            r7 = r4
            r4 = r5
            goto L4c
        L31:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L39:
            kotlin.ResultKt.a(r8)
        L3c:
            r0.f4763j = r4
            r8 = r7
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r0.f4764k = r8
            r0.m = r3
            java.lang.Object r8 = a(r4, r5, r0)
            if (r8 != r1) goto L4c
            return r1
        L4c:
            M0.w r8 = (M0.w) r8
            if (r8 != 0) goto L53
            java.lang.Boolean r4 = java.lang.Boolean.FALSE
            return r4
        L53:
            boolean r5 = M0.v.c(r8)
            if (r5 == 0) goto L5c
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            return r4
        L5c:
            r7.invoke(r8)
            long r5 = r8.f10026a
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: F.AbstractC0367z.c(M0.N, long, kotlin.jvm.functions.Function1, Cj.c):java.lang.Object");
    }

    public static final boolean d(C0596o c0596o, long j10) {
        Object obj;
        List list = c0596o.f10011a;
        int size = list.size();
        boolean z5 = false;
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                obj = null;
                break;
            }
            obj = list.get(i10);
            if (M0.v.d(((M0.w) obj).f10026a, j10)) {
                break;
            }
            i10++;
        }
        M0.w wVar = (M0.w) obj;
        if (wVar != null && wVar.f10029d) {
            z5 = true;
        }
        return true ^ z5;
    }
}
