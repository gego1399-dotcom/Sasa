package Ie;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f7934a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f7935b = Collections.synchronizedMap(new LinkedHashMap());

    public static a a(d dVar) {
        Map dependencies = f7935b;
        Intrinsics.c(dependencies, "dependencies");
        Object obj = dependencies.get(dVar);
        if (obj != null) {
            return (a) obj;
        }
        throw new IllegalStateException("Cannot get dependency " + dVar + ". Dependencies should be added at class load time.");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00d0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b2 A[Catch: all -> 0x00cb, TRY_ENTER, TryCatch #0 {all -> 0x00cb, blocks: (B:12:0x009d, B:23:0x00b2, B:24:0x00ca), top: B:11:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x009b -> B:10:0x009c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(Cj.c r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof Ie.b
            if (r0 == 0) goto L13
            r0 = r11
            Ie.b r0 = (Ie.b) r0
            int r1 = r0.f7933r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f7933r = r1
            goto L18
        L13:
            Ie.b r0 = new Ie.b
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f7931p
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f7933r
            r3 = 1
            if (r2 == 0) goto L41
            if (r2 != r3) goto L39
            java.lang.Object r2 = r0.f7930o
            java.util.Map r4 = r0.n
            java.util.Map r4 = (java.util.Map) r4
            nl.c r5 = r0.m
            Ie.d r6 = r0.f7929l
            java.util.Iterator r7 = r0.f7928k
            java.util.Map r8 = r0.f7927j
            java.util.Map r8 = (java.util.Map) r8
            kotlin.ResultKt.a(r11)
            goto L9c
        L39:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L41:
            kotlin.ResultKt.a(r11)
            java.lang.String r11 = "dependencies"
            java.util.Map r2 = Ie.c.f7935b
            kotlin.jvm.internal.Intrinsics.c(r2, r11)
            java.util.LinkedHashMap r11 = new java.util.LinkedHashMap
            int r4 = r2.size()
            int r4 = kotlin.collections.z.l(r4)
            r11.<init>(r4)
            java.util.Set r2 = r2.entrySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            r4 = r11
            r7 = r2
        L64:
            boolean r11 = r7.hasNext()
            if (r11 == 0) goto Ld0
            java.lang.Object r11 = r7.next()
            java.util.Map$Entry r11 = (java.util.Map.Entry) r11
            java.lang.Object r2 = r11.getKey()
            java.lang.Object r5 = r11.getKey()
            r6 = r5
            Ie.d r6 = (Ie.d) r6
            java.lang.Object r11 = r11.getValue()
            Ie.a r11 = (Ie.a) r11
            nl.c r5 = r11.f7925a
            r11 = r4
            java.util.Map r11 = (java.util.Map) r11
            r0.f7927j = r11
            r0.f7928k = r7
            r0.f7929l = r6
            r0.m = r5
            r0.n = r11
            r0.f7930o = r2
            r0.f7933r = r3
            java.lang.Object r11 = r5.a(r0)
            if (r11 != r1) goto L9b
            return r1
        L9b:
            r8 = r4
        L9c:
            r11 = 0
            java.lang.String r9 = "subscriberName"
            kotlin.jvm.internal.Intrinsics.d(r6, r9)     // Catch: java.lang.Throwable -> Lcb
            Ie.a r9 = a(r6)     // Catch: java.lang.Throwable -> Lcb
            Od.i r9 = r9.f7926b     // Catch: java.lang.Throwable -> Lcb
            if (r9 == 0) goto Lb2
            r5.c(r11)
            r4.put(r2, r9)
            r4 = r8
            goto L64
        Lb2:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lcb
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r2 = "Subscriber "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lcb
            r1.append(r6)     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r2 = " has not been registered."
            r1.append(r2)     // Catch: java.lang.Throwable -> Lcb
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lcb
            r0.<init>(r1)     // Catch: java.lang.Throwable -> Lcb
            throw r0     // Catch: java.lang.Throwable -> Lcb
        Lcb:
            r0 = move-exception
            r5.c(r11)
            throw r0
        Ld0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: Ie.c.b(Cj.c):java.lang.Object");
    }
}
