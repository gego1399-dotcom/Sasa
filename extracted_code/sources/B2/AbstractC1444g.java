package b2;

/* renamed from: b2.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1444g {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0088 -> B:13:0x006b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x008b -> B:13:0x006b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(java.util.List r6, b2.P r7, Cj.c r8) {
        /*
            boolean r0 = r8 instanceof b2.C1442e
            if (r0 == 0) goto L13
            r0 = r8
            b2.e r0 = (b2.C1442e) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            b2.e r0 = new b2.e
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f22728l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.util.Iterator r6 = r0.f22727k
            java.io.Serializable r7 = r0.f22726j
            kotlin.jvm.internal.Ref$ObjectRef r7 = (kotlin.jvm.internal.Ref.ObjectRef) r7
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L32
            goto L6b
        L32:
            r8 = move-exception
            goto L84
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            java.io.Serializable r6 = r0.f22726j
            java.util.List r6 = (java.util.List) r6
            kotlin.ResultKt.a(r8)
            goto L60
        L44:
            kotlin.ResultKt.a(r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            b2.f r2 = new b2.f
            r5 = 0
            r2.<init>(r6, r8, r5)
            r0.f22726j = r8
            r0.m = r4
            b2.k r7 = (b2.C1448k) r7
            java.lang.Object r6 = r7.a(r2, r0)
            if (r6 != r1) goto L5f
            goto L9c
        L5f:
            r6 = r8
        L60:
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L6b:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L94
            java.lang.Object r8 = r6.next()
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r0.f22726j = r7     // Catch: java.lang.Throwable -> L32
            r0.f22727k = r6     // Catch: java.lang.Throwable -> L32
            r0.m = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r8 = r8.invoke(r0)     // Catch: java.lang.Throwable -> L32
            if (r8 != r1) goto L6b
            goto L9c
        L84:
            java.lang.Object r2 = r7.f50892a
            if (r2 != 0) goto L8b
            r7.f50892a = r8
            goto L6b
        L8b:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Throwable r2 = (java.lang.Throwable) r2
            kotlin.jvm.internal.k.i(r2, r8)
            goto L6b
        L94:
            java.lang.Object r6 = r7.f50892a
            java.lang.Throwable r6 = (java.lang.Throwable) r6
            if (r6 != 0) goto L9d
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
        L9c:
            return r1
        L9d:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.AbstractC1444g.a(java.util.List, b2.P, Cj.c):java.lang.Object");
    }
}
