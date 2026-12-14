package com.deliveryhero.perseus.internal.concurrency;

import Cj.e;
import Cj.i;
import Rd.A0;
import ci.r;
import com.huawei.hms.adapter.internal.AvailableCode;
import dl.AbstractC3026C;
import dl.G;
import dl.J;
import fl.m;
import il.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nJ+\u0010\r\u001a\u00020\u00072\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ.\u0010\u000f\u001a\u00020\u00072\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0005H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R0\u0010\u0017\u001a\u001e\u0012\u001a\u0012\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00050\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lcom/deliveryhero/perseus/internal/concurrency/SerialCoroutineWorker;", "", "Lkotlin/Function0;", "Ldl/C;", "dispatcherProvider", "Lkotlin/Function1;", "", "", "onError", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/coroutines/Continuation;", "task", "submit", "(Lkotlin/jvm/functions/Function1;)V", "submitAndAwait", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function0;", "Lkotlin/jvm/functions/Function1;", "Ldl/G;", "scope", "Ldl/G;", "Lfl/m;", "queue", "Lfl/m;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class SerialCoroutineWorker {
    private final Function0<AbstractC3026C> dispatcherProvider;
    private final Function1<Throwable, Unit> onError;
    private final m queue;
    private final G scope;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$2", f = "SerialCoroutineWorker.kt", l = {63, AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE}, m = "invokeSuspend", v = 1)
    /* renamed from: com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$2, reason: invalid class name */
    public static final class AnonymousClass2 extends i implements Function2 {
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
        Object L$6;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // Cj.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SerialCoroutineWorker.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(G g8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:20:0x00d0, code lost:
        
            if (dl.J.C(r11, r12, r14) == r0) goto L29;
         */
        /* JADX WARN: Removed duplicated region for block: B:12:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:18:0x009f A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #2 {all -> 0x005c, blocks: (B:10:0x0071, B:16:0x0097, B:18:0x009f, B:22:0x00e3, B:27:0x00db, B:31:0x0058, B:33:0x006a, B:8:0x002e, B:19:0x00a5), top: B:2:0x000a, inners: #0 }] */
        /* JADX WARN: Removed duplicated region for block: B:22:0x00e3 A[Catch: all -> 0x005c, TRY_LEAVE, TryCatch #2 {all -> 0x005c, blocks: (B:10:0x0071, B:16:0x0097, B:18:0x009f, B:22:0x00e3, B:27:0x00db, B:31:0x0058, B:33:0x006a, B:8:0x002e, B:19:0x00a5), top: B:2:0x000a, inners: #0 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00d0 -> B:9:0x00d3). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00db -> B:9:0x00d3). Please report as a decompilation issue!!! */
        @Override // Cj.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 241
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SerialCoroutineWorker(Function0<? extends AbstractC3026C> dispatcherProvider, Function1<? super Throwable, Unit> onError) {
        Intrinsics.d(dispatcherProvider, "dispatcherProvider");
        Intrinsics.d(onError, "onError");
        this.dispatcherProvider = dispatcherProvider;
        this.onError = onError;
        d b7 = J.b(J.d());
        this.scope = b7;
        this.queue = A0.a(Integer.MAX_VALUE, null, null, 6);
        J.x(b7, null, null, new AnonymousClass2(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _init_$lambda$0(Throwable it) {
        Intrinsics.d(it, "it");
        return Unit.INSTANCE;
    }

    public final void submit(Function1<? super Continuation<? super Unit>, ? extends Object> task) {
        Intrinsics.d(task, "task");
        this.queue.n(task);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
    
        if (((dl.C3067t) r8).g(r0) != r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object submitAndAwait(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r8, kotlin.coroutines.Continuation<? super kotlin.Unit> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$submitAndAwait$1
            if (r0 == 0) goto L13
            r0 = r9
            com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$submitAndAwait$1 r0 = (com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$submitAndAwait$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$submitAndAwait$1 r0 = new com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$submitAndAwait$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L49
            if (r2 == r4) goto L3d
            if (r2 != r3) goto L35
            java.lang.Object r8 = r0.L$1
            dl.s r8 = (dl.InterfaceC3065s) r8
            java.lang.Object r8 = r0.L$0
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            kotlin.ResultKt.a(r9)
            goto L74
        L35:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3d:
            java.lang.Object r8 = r0.L$1
            dl.s r8 = (dl.InterfaceC3065s) r8
            java.lang.Object r2 = r0.L$0
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            kotlin.ResultKt.a(r9)
            goto L65
        L49:
            kotlin.ResultKt.a(r9)
            dl.t r9 = dl.J.a()
            fl.m r2 = r7.queue
            com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$submitAndAwait$2 r6 = new com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker$submitAndAwait$2
            r6.<init>(r8, r9, r5)
            r0.L$0 = r5
            r0.L$1 = r9
            r0.label = r4
            java.lang.Object r8 = r2.t(r6, r0)
            if (r8 != r1) goto L64
            goto L73
        L64:
            r8 = r9
        L65:
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            dl.t r8 = (dl.C3067t) r8
            java.lang.Object r8 = r8.g(r0)
            if (r8 != r1) goto L74
        L73:
            return r1
        L74:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.internal.concurrency.SerialCoroutineWorker.submitAndAwait(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public /* synthetic */ SerialCoroutineWorker(Function0 function0, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i10 & 2) != 0 ? new r(13) : function1);
    }
}
