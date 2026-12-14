package Gi;

import java.io.IOException;
import kotlin.jvm.internal.u;
import ql.C4673a;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final C4673a f5779a = new C4673a(0, AbstractC5192a.N("\r\n", kotlin.text.a.f50919a));

    /* renamed from: b, reason: collision with root package name */
    public static final C4673a f5780b = new C4673a(new byte[]{45, 45});

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0196, code lost:
    
        if (r0 == r7) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x017d, code lost:
    
        if (r2 == r7) goto L74;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
    /* JADX WARN: Type inference failed for: r2v10, types: [io.ktor.utils.io.S, io.ktor.utils.io.m] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(ql.C4673a r27, io.ktor.utils.io.S r28, io.ktor.utils.io.C3790m r29, Gi.d r30, long r31, Cj.c r33) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Gi.n.a(ql.a, io.ktor.utils.io.S, io.ktor.utils.io.m, Gi.d, long, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c A[Catch: all -> 0x002c, TryCatch #1 {all -> 0x002c, blocks: (B:11:0x0028, B:12:0x0057, B:16:0x005c, B:17:0x0063), top: B:10:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(io.ktor.utils.io.S r9, Cj.c r10) {
        /*
            boolean r0 = r10 instanceof Gi.l
            if (r0 == 0) goto L13
            r0 = r10
            Gi.l r0 = (Gi.l) r0
            int r1 = r0.f5775l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5775l = r1
            goto L18
        L13:
            Gi.l r0 = new Gi.l
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.f5774k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f5775l
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            Hi.c r9 = r0.f5773j
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L2c
            goto L57
        L2c:
            r10 = move-exception
            goto L6a
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            kotlin.ResultKt.a(r10)
            Hi.c r10 = new Hi.c
            r10.<init>()
            r0.f5773j = r10     // Catch: java.lang.Throwable -> L68
            r0.f5775l = r4     // Catch: java.lang.Throwable -> L68
            java.util.Set r2 = Gi.h.f5758a     // Catch: java.lang.Throwable -> L68
            Hi.g r2 = new Hi.g     // Catch: java.lang.Throwable -> L68
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L68
            r2.f6663b = r3     // Catch: java.lang.Throwable -> L68
            r2.f6664c = r3     // Catch: java.lang.Throwable -> L68
            java.lang.Object r9 = Gi.h.c(r9, r10, r2, r0)     // Catch: java.lang.Throwable -> L68
            if (r9 != r1) goto L54
            return r1
        L54:
            r8 = r10
            r10 = r9
            r9 = r8
        L57:
            Gi.d r10 = (Gi.d) r10     // Catch: java.lang.Throwable -> L2c
            if (r10 == 0) goto L5c
            return r10
        L5c:
            java.io.EOFException r10 = new java.io.EOFException     // Catch: java.lang.Throwable -> L2c
            java.lang.String r0 = "Failed to parse multipart headers: unexpected end of stream"
            r10.<init>(r0)     // Catch: java.lang.Throwable -> L2c
            throw r10     // Catch: java.lang.Throwable -> L2c
        L64:
            r8 = r10
            r10 = r9
            r9 = r8
            goto L6a
        L68:
            r9 = move-exception
            goto L64
        L6a:
            Ui.c r0 = r9.f6653a
            java.util.ArrayList r1 = r9.f6654b
            r2 = 0
            if (r1 == 0) goto L84
            r9.f6655c = r2
            int r5 = r1.size()
            r6 = r3
        L78:
            if (r6 >= r5) goto L8d
            java.lang.Object r7 = r1.get(r6)
            r0.c2(r7)
            int r6 = r6 + 1
            goto L78
        L84:
            char[] r1 = r9.f6655c
            if (r1 == 0) goto L8b
            r0.c2(r1)
        L8b:
            r9.f6655c = r2
        L8d:
            r9.f6657e = r4
            r9.f6654b = r2
            r9.f6656d = r2
            r9.f6659g = r3
            r9.f6658f = r3
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: Gi.n.b(io.ktor.utils.io.S, Cj.c):java.lang.Object");
    }

    public static final void c(u uVar, byte[] bArr, byte b7) {
        int i10 = uVar.f50900a;
        if (i10 >= bArr.length) {
            throw new IOException("Failed to parse multipart: boundary shouldn't be longer than 70 characters");
        }
        uVar.f50900a = i10 + 1;
        bArr[i10] = b7;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(io.ktor.utils.io.InterfaceC3796t r4, ql.C4673a r5, Cj.c r6) {
        /*
            boolean r0 = r6 instanceof Gi.m
            if (r0 == 0) goto L13
            r0 = r6
            Gi.m r0 = (Gi.m) r0
            int r1 = r0.f5778l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5778l = r1
            goto L18
        L13:
            Gi.m r0 = new Gi.m
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f5777k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f5778l
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            ql.a r5 = r0.f5776j
            kotlin.ResultKt.a(r6)
            goto L41
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.a(r6)
            r0.f5776j = r5
            r0.f5778l = r3
            java.lang.Object r6 = io.ktor.utils.io.J.p(r4, r5, r0)
            if (r6 != r1) goto L41
            return r1
        L41:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r4 = r6.booleanValue()
            if (r4 == 0) goto L4e
            byte[] r4 = r5.f54414a
            int r4 = r4.length
            long r4 = (long) r4
            goto L50
        L4e:
            r4 = 0
        L50:
            java.lang.Long r6 = new java.lang.Long
            r6.<init>(r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: Gi.n.d(io.ktor.utils.io.t, ql.a, Cj.c):java.lang.Object");
    }
}
