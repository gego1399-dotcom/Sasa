package q1;

import Rh.C;
import android.os.Build;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import nc.C4421w;
import ug.C4947t;
import xi.EnumC5214e;

/* loaded from: classes3.dex */
public abstract class w {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(java.lang.StringBuilder r5, Fi.C0382g r6, io.ktor.utils.io.InterfaceC3796t r7, Cj.c r8) {
        /*
            boolean r0 = r8 instanceof xi.x
            if (r0 == 0) goto L13
            r0 = r8
            xi.x r0 = (xi.x) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            xi.x r0 = new xi.x
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.f57651l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.nio.charset.Charset r5 = r0.f57650k
            java.lang.StringBuilder r6 = r0.f57649j
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Throwable -> L2d
            goto L72
        L2d:
            r5 = r6
            goto L7a
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.a(r8)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r2 = "BODY Content-Type: "
            r8.<init>(r2)
            r8.append(r6)
            java.lang.String r8 = r8.toString()
            r5.append(r8)
            r8 = 10
            r5.append(r8)
            java.lang.String r2 = "BODY START"
            r5.append(r2)
            r5.append(r8)
            if (r6 == 0) goto L60
            java.nio.charset.Charset r6 = im.c.j(r6)
            if (r6 != 0) goto L62
        L60:
            java.nio.charset.Charset r6 = kotlin.text.a.f50919a
        L62:
            r0.f57649j = r5     // Catch: java.lang.Throwable -> L7a
            r0.f57650k = r6     // Catch: java.lang.Throwable -> L7a
            r0.m = r3     // Catch: java.lang.Throwable -> L7a
            java.lang.Object r8 = io.ktor.utils.io.J.m(r7, r0)     // Catch: java.lang.Throwable -> L7a
            if (r8 != r1) goto L6f
            return r1
        L6f:
            r4 = r6
            r6 = r5
            r5 = r4
        L72:
            pl.i r8 = (pl.InterfaceC4609i) r8     // Catch: java.lang.Throwable -> L2d
            r7 = 2
            java.lang.String r5 = x8.AbstractC5192a.K(r8, r5, r7)     // Catch: java.lang.Throwable -> L2d
            goto L7e
        L7a:
            r6 = 0
            r4 = r6
            r6 = r5
            r5 = r4
        L7e:
            if (r5 != 0) goto L82
            java.lang.String r5 = "[response body omitted]"
        L82:
            r6.append(r5)
            java.lang.String r5 = "\nBODY END"
            r6.append(r5)
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.w.a(java.lang.StringBuilder, Fi.g, io.ktor.utils.io.t, Cj.c):java.lang.Object");
    }

    public static C4947t c(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Long");
        return new C4947t(((Long) obj).longValue(), (byte[]) list.get(1), (byte[]) list.get(2));
    }

    public static Integer d() {
        return Integer.valueOf(Build.VERSION.SDK_INT);
    }

    public static final long f(double d7) {
        return l((float) d7, 4294967296L);
    }

    public static final long g(int i10) {
        return l(i10, 4294967296L);
    }

    public static final void h(StringBuilder sb2, String key, String value) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        sb2.append((CharSequence) ("-> " + key + ": " + value)).append('\n');
    }

    public static final void i(StringBuilder sb2, Set headers, List sanitizedHeaders) {
        Intrinsics.d(headers, "headers");
        Intrinsics.d(sanitizedHeaders, "sanitizedHeaders");
        for (Map.Entry entry : CollectionsKt.w0(CollectionsKt.G0(headers), new xi.y())) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            Iterator it = sanitizedHeaders.iterator();
            if (it.hasNext()) {
                throw C.h(it);
            }
            h(sb2, str, CollectionsKt.T(list, "; ", null, null, null, 62));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
    
        if (r8.d(r9, r0) != r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a6, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a4, code lost:
    
        if (r8.d(r9, r0) == r1) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006c, code lost:
    
        if (a(r10, r2, r9, r0) == r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object j(xi.C5213d r8, Ci.c r9, Cj.c r10) {
        /*
            boolean r0 = r10 instanceof xi.z
            if (r0 == 0) goto L13
            r0 = r10
            xi.z r0 = (xi.z) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            xi.z r0 = new xi.z
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f57654l
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            java.lang.String r3 = "toString(...)"
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r2 == 0) goto L52
            if (r2 == r6) goto L45
            if (r2 == r5) goto L41
            if (r2 == r4) goto L41
            r8 = 4
            if (r2 == r8) goto L39
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            xi.d r8 = r0.f57652j
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            kotlin.ResultKt.a(r10)
            throw r8
        L41:
            kotlin.ResultKt.a(r10)
            goto La7
        L45:
            java.lang.StringBuilder r8 = r0.f57653k
            xi.d r9 = r0.f57652j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L4f
            r10 = r8
            r8 = r9
            goto L6f
        L4f:
            r10 = r8
            r8 = r9
            goto L8b
        L52:
            kotlin.ResultKt.a(r10)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            Fi.g r2 = jc.g.p(r9)     // Catch: java.lang.Throwable -> L8b
            io.ktor.utils.io.t r9 = r9.c()     // Catch: java.lang.Throwable -> L8b
            r0.f57652j = r8     // Catch: java.lang.Throwable -> L8b
            r0.f57653k = r10     // Catch: java.lang.Throwable -> L8b
            r0.m = r6     // Catch: java.lang.Throwable -> L8b
            java.lang.Object r9 = a(r10, r2, r9, r0)     // Catch: java.lang.Throwable -> L8b
            if (r9 != r1) goto L6f
            goto La6
        L6f:
            java.lang.String r9 = r10.toString()
            kotlin.jvm.internal.Intrinsics.c(r9, r3)
            java.lang.CharSequence r9 = kotlin.text.StringsKt.g2(r9)
            java.lang.String r9 = r9.toString()
            r0.f57652j = r7
            r0.f57653k = r7
            r0.m = r5
            java.lang.Object r8 = r8.d(r9, r0)
            if (r8 != r1) goto La7
            goto La6
        L8b:
            java.lang.String r9 = r10.toString()
            kotlin.jvm.internal.Intrinsics.c(r9, r3)
            java.lang.CharSequence r9 = kotlin.text.StringsKt.g2(r9)
            java.lang.String r9 = r9.toString()
            r0.f57652j = r7
            r0.f57653k = r7
            r0.m = r4
            java.lang.Object r8 = r8.d(r9, r0)
            if (r8 != r1) goto La7
        La6:
            return r1
        La7:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.w.j(xi.d, Ci.c, Cj.c):java.lang.Object");
    }

    public static final void k(StringBuilder sb2, Ci.c cVar, EnumC5214e level, List sanitizedHeaders) {
        Intrinsics.d(level, "level");
        Intrinsics.d(sanitizedHeaders, "sanitizedHeaders");
        if (level.f57581a) {
            sb2.append("RESPONSE: " + cVar.f());
            sb2.append('\n');
            sb2.append("METHOD: " + cVar.b().c().getMethod());
            sb2.append('\n');
            sb2.append("FROM: " + cVar.b().c().getUrl());
            sb2.append('\n');
        }
        if (level.f57582b) {
            sb2.append("COMMON HEADERS");
            sb2.append('\n');
            i(sb2, cVar.a().d(), sanitizedHeaders);
        }
    }

    public static final long l(float f6, long j10) {
        long floatToRawIntBits = j10 | (Float.floatToRawIntBits(f6) & 4294967295L);
        x[] xVarArr = v.f54263b;
        return floatToRawIntBits;
    }

    public abstract C4421w b();

    public abstract byte[] e();
}
