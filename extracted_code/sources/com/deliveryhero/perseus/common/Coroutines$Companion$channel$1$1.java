package com.deliveryhero.perseus.common;

import Cj.e;
import Cj.i;
import dl.G;
import fl.m;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
@e(c = "com.deliveryhero.perseus.common.Coroutines$Companion$channel$1$1", f = "Coroutines.kt", l = {53, 21}, m = "invokeSuspend", v = 1)
/* loaded from: classes.dex */
public final class Coroutines$Companion$channel$1$1 extends i implements Function2 {
    final /* synthetic */ m $this_apply;
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Coroutines$Companion$channel$1$1(m mVar, Continuation<? super Coroutines$Companion$channel$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = mVar;
    }

    @Override // Cj.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new Coroutines$Companion$channel$1$1(this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(G g8, Continuation<? super Unit> continuation) {
        return ((Coroutines$Companion$channel$1$1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ac, code lost:
    
        if (r13.p(r12) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008c A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002a, B:9:0x0063, B:15:0x0084, B:17:0x008c, B:19:0x00af, B:26:0x0053, B:28:0x005c), top: B:2:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00af A[Catch: all -> 0x0032, TRY_LEAVE, TryCatch #0 {all -> 0x0032, blocks: (B:7:0x002a, B:9:0x0063, B:15:0x0084, B:17:0x008c, B:19:0x00af, B:26:0x0053, B:28:0x005c), top: B:2:0x000a }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00ac -> B:8:0x002d). Please report as a decompilation issue!!! */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 2
            r3 = 1
            r4 = 0
            r5 = 0
            if (r1 == 0) goto L57
            if (r1 == r3) goto L3d
            if (r1 != r2) goto L35
            int r1 = r12.I$2
            int r6 = r12.I$1
            int r7 = r12.I$0
            java.lang.Object r8 = r12.L$5
            dl.p0 r8 = (dl.InterfaceC3061p0) r8
            java.lang.Object r8 = r12.L$3
            fl.c r8 = (fl.c) r8
            java.lang.Object r9 = r12.L$2
            fl.y r9 = (fl.y) r9
            java.lang.Object r9 = r12.L$1
            fl.y r9 = (fl.y) r9
            java.lang.Object r10 = r12.L$0
            fl.y r10 = (fl.y) r10
            kotlin.ResultKt.a(r13)     // Catch: java.lang.Throwable -> L32
        L2d:
            r13 = r7
            r7 = r1
            r1 = r13
            r13 = r8
            goto L63
        L32:
            r13 = move-exception
            goto Lb7
        L35:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L3d:
            int r1 = r12.I$2
            int r6 = r12.I$1
            int r7 = r12.I$0
            java.lang.Object r8 = r12.L$3
            fl.c r8 = (fl.c) r8
            java.lang.Object r9 = r12.L$2
            fl.y r9 = (fl.y) r9
            java.lang.Object r9 = r12.L$1
            fl.y r9 = (fl.y) r9
            java.lang.Object r10 = r12.L$0
            fl.y r10 = (fl.y) r10
            kotlin.ResultKt.a(r13)     // Catch: java.lang.Throwable -> L32
            goto L84
        L57:
            kotlin.ResultKt.a(r13)
            fl.m r9 = r12.$this_apply
            fl.c r13 = r9.iterator()     // Catch: java.lang.Throwable -> L32
            r1 = r4
            r6 = r1
            r7 = r6
        L63:
            r12.L$0 = r5     // Catch: java.lang.Throwable -> L32
            r12.L$1 = r9     // Catch: java.lang.Throwable -> L32
            r12.L$2 = r5     // Catch: java.lang.Throwable -> L32
            r12.L$3 = r13     // Catch: java.lang.Throwable -> L32
            r12.L$4 = r5     // Catch: java.lang.Throwable -> L32
            r12.L$5 = r5     // Catch: java.lang.Throwable -> L32
            r12.I$0 = r1     // Catch: java.lang.Throwable -> L32
            r12.I$1 = r6     // Catch: java.lang.Throwable -> L32
            r12.I$2 = r7     // Catch: java.lang.Throwable -> L32
            r12.label = r3     // Catch: java.lang.Throwable -> L32
            java.lang.Object r8 = r13.c(r12)     // Catch: java.lang.Throwable -> L32
            if (r8 != r0) goto L7e
            goto Lae
        L7e:
            r11 = r8
            r8 = r13
            r13 = r11
            r11 = r7
            r7 = r1
            r1 = r11
        L84:
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch: java.lang.Throwable -> L32
            boolean r13 = r13.booleanValue()     // Catch: java.lang.Throwable -> L32
            if (r13 == 0) goto Laf
            java.lang.Object r13 = r8.d()     // Catch: java.lang.Throwable -> L32
            dl.p0 r13 = (dl.InterfaceC3061p0) r13     // Catch: java.lang.Throwable -> L32
            r12.L$0 = r5     // Catch: java.lang.Throwable -> L32
            r12.L$1 = r9     // Catch: java.lang.Throwable -> L32
            r12.L$2 = r5     // Catch: java.lang.Throwable -> L32
            r12.L$3 = r8     // Catch: java.lang.Throwable -> L32
            r12.L$4 = r5     // Catch: java.lang.Throwable -> L32
            r12.L$5 = r5     // Catch: java.lang.Throwable -> L32
            r12.I$0 = r7     // Catch: java.lang.Throwable -> L32
            r12.I$1 = r6     // Catch: java.lang.Throwable -> L32
            r12.I$2 = r1     // Catch: java.lang.Throwable -> L32
            r12.I$3 = r4     // Catch: java.lang.Throwable -> L32
            r12.label = r2     // Catch: java.lang.Throwable -> L32
            java.lang.Object r13 = r13.p(r12)     // Catch: java.lang.Throwable -> L32
            if (r13 != r0) goto L2d
        Lae:
            return r0
        Laf:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L32
            r9.b(r5)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        Lb7:
            throw r13     // Catch: java.lang.Throwable -> Lb8
        Lb8:
            r0 = move-exception
            Vb.c.f(r9, r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.common.Coroutines$Companion$channel$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
