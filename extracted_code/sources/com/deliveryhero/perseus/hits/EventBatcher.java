package com.deliveryhero.perseus.hits;

import Bj.h;
import Cj.e;
import Cj.i;
import Rd.A0;
import com.deliveryhero.perseus.PerseusEvent;
import com.deliveryhero.perseus.hits.EventBatcher;
import dl.G;
import dl.InterfaceC3065s;
import dl.J;
import fl.m;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001$B]\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012(\u0010\u0010\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000e¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\nH\u0086@¢\u0006\u0004\b\u001b\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u001eR6\u0010\u0010\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001fR\u001a\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/deliveryhero/perseus/hits/EventBatcher;", "", "Ldl/G;", "scope", "", "windowMillis", "", "flushThreshold", "Lkotlin/Function1;", "", "", "onError", "Lkotlin/Function2;", "", "Lcom/deliveryhero/perseus/PerseusEvent;", "Lkotlin/coroutines/Continuation;", "onBatch", "<init>", "(Ldl/G;JILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)V", "consume", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "first", "deliverBatchStartingWith", "(Lcom/deliveryhero/perseus/PerseusEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "event", "submit", "(Lcom/deliveryhero/perseus/PerseusEvent;)V", "flush", "J", "I", "Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function2;", "Lfl/m;", "Lcom/deliveryhero/perseus/hits/EventBatcher$Submission;", "submissions", "Lfl/m;", "Submission", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class EventBatcher {
    private final int flushThreshold;
    private final Function2 onBatch;
    private final Function1<Throwable, Unit> onError;
    private final m submissions;
    private final long windowMillis;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Ldl/G;", "", "<anonymous>", "(Ldl/G;)V"}, k = 3, mv = {2, 2, 0})
    @e(c = "com.deliveryhero.perseus.hits.EventBatcher$1", f = "EventBatcher.kt", l = {44}, m = "invokeSuspend", v = 1)
    /* renamed from: com.deliveryhero.perseus.hits.EventBatcher$1, reason: invalid class name */
    public static final class AnonymousClass1 extends i implements Function2 {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // Cj.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EventBatcher.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(G g8, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // Cj.a
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.a(obj);
                EventBatcher eventBatcher = EventBatcher.this;
                this.label = 1;
                if (eventBatcher.consume(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.a(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\br\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/hits/EventBatcher$Submission;", "", "Track", "Flush", "Lcom/deliveryhero/perseus/hits/EventBatcher$Submission$Flush;", "Lcom/deliveryhero/perseus/hits/EventBatcher$Submission$Track;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public interface Submission {

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/deliveryhero/perseus/hits/EventBatcher$Submission$Flush;", "Lcom/deliveryhero/perseus/hits/EventBatcher$Submission;", "Ldl/s;", "", "flushed", "<init>", "(Ldl/s;)V", "Ldl/s;", "getFlushed", "()Ldl/s;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        /* loaded from: classes3.dex */
        public static final class Flush implements Submission {
            private final InterfaceC3065s flushed;

            public Flush(InterfaceC3065s flushed) {
                Intrinsics.d(flushed, "flushed");
                this.flushed = flushed;
            }

            public final InterfaceC3065s getFlushed() {
                return this.flushed;
            }
        }

        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/deliveryhero/perseus/hits/EventBatcher$Submission$Track;", "Lcom/deliveryhero/perseus/hits/EventBatcher$Submission;", "event", "Lcom/deliveryhero/perseus/PerseusEvent;", "<init>", "(Lcom/deliveryhero/perseus/PerseusEvent;)V", "getEvent", "()Lcom/deliveryhero/perseus/PerseusEvent;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class Track implements Submission {
            private final PerseusEvent event;

            public Track(PerseusEvent event) {
                Intrinsics.d(event, "event");
                this.event = event;
            }

            public final PerseusEvent getEvent() {
                return this.event;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.deliveryhero.perseus.hits.a] */
    public EventBatcher(G scope, long j10, int i10, Function1<? super Throwable, Unit> onError, Function2 onBatch) {
        Intrinsics.d(scope, "scope");
        Intrinsics.d(onError, "onError");
        Intrinsics.d(onBatch, "onBatch");
        this.windowMillis = j10;
        this.flushThreshold = i10;
        this.onError = onError;
        this.onBatch = onBatch;
        this.submissions = A0.a(Integer.MAX_VALUE, null, new Function1() { // from class: com.deliveryhero.perseus.hits.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit submissions$lambda$0;
                submissions$lambda$0 = EventBatcher.submissions$lambda$0(EventBatcher.this, (EventBatcher.Submission) obj);
                return submissions$lambda$0;
            }
        }, 2);
        J.x(scope, null, null, new AnonymousClass1(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005e, code lost:
    
        if (deliverBatchStartingWith(r7, r0) == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
    
        if (r7 == r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005e -> B:19:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0065 -> B:19:0x003d). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object consume(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.hits.EventBatcher$consume$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.hits.EventBatcher$consume$1 r0 = (com.deliveryhero.perseus.hits.EventBatcher$consume$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.hits.EventBatcher$consume$1 r0 = new com.deliveryhero.perseus.hits.EventBatcher$consume$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3a
            if (r2 == r5) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r2 = r0.L$0
            com.deliveryhero.perseus.hits.EventBatcher$Submission r2 = (com.deliveryhero.perseus.hits.EventBatcher.Submission) r2
            goto L3a
        L2e:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L36:
            kotlin.ResultKt.a(r7)
            goto L4a
        L3a:
            kotlin.ResultKt.a(r7)
        L3d:
            fl.m r7 = r6.submissions
            r0.L$0 = r3
            r0.label = r5
            java.lang.Object r7 = r7.s(r0)
            if (r7 != r1) goto L4a
            goto L60
        L4a:
            com.deliveryhero.perseus.hits.EventBatcher$Submission r7 = (com.deliveryhero.perseus.hits.EventBatcher.Submission) r7
            boolean r2 = r7 instanceof com.deliveryhero.perseus.hits.EventBatcher.Submission.Track
            if (r2 == 0) goto L61
            com.deliveryhero.perseus.hits.EventBatcher$Submission$Track r7 = (com.deliveryhero.perseus.hits.EventBatcher.Submission.Track) r7
            com.deliveryhero.perseus.PerseusEvent r7 = r7.getEvent()
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r7 = r6.deliverBatchStartingWith(r7, r0)
            if (r7 != r1) goto L3d
        L60:
            return r1
        L61:
            boolean r2 = r7 instanceof com.deliveryhero.perseus.hits.EventBatcher.Submission.Flush
            if (r2 == 0) goto L73
            com.deliveryhero.perseus.hits.EventBatcher$Submission$Flush r7 = (com.deliveryhero.perseus.hits.EventBatcher.Submission.Flush) r7
            dl.s r7 = r7.getFlushed()
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            dl.t r7 = (dl.C3067t) r7
            r7.U(r2)
            goto L3d
        L73:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.EventBatcher.consume(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008e, code lost:
    
        if (r9 != 0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0090, code lost:
    
        ((dl.C3067t) r9).U(kotlin.Unit.INSTANCE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00ad, code lost:
    
        return kotlin.Unit.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0087, code lost:
    
        if (r10.invoke(r2, r0) != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0089, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0076, code lost:
    
        if (dl.N0.d(r6, r10, r0) == r1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a8, code lost:
    
        if (r9 == null) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX WARN: Type inference failed for: r9v15, types: [dl.s] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deliverBatchStartingWith(com.deliveryhero.perseus.PerseusEvent r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.deliveryhero.perseus.hits.EventBatcher$deliverBatchStartingWith$1
            if (r0 == 0) goto L13
            r0 = r10
            com.deliveryhero.perseus.hits.EventBatcher$deliverBatchStartingWith$1 r0 = (com.deliveryhero.perseus.hits.EventBatcher$deliverBatchStartingWith$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.hits.EventBatcher$deliverBatchStartingWith$1 r0 = new com.deliveryhero.perseus.hits.EventBatcher$deliverBatchStartingWith$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L53
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            java.lang.Object r9 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            java.lang.Object r1 = r0.L$1
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r1 = r0.L$0
            com.deliveryhero.perseus.PerseusEvent r1 = (com.deliveryhero.perseus.PerseusEvent) r1
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L39
            goto L8a
        L39:
            r10 = move-exception
            goto L98
        L3b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L43:
            java.lang.Object r9 = r0.L$2
            kotlin.jvm.internal.Ref$ObjectRef r9 = (kotlin.jvm.internal.Ref.ObjectRef) r9
            java.lang.Object r2 = r0.L$1
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r4 = r0.L$0
            com.deliveryhero.perseus.PerseusEvent r4 = (com.deliveryhero.perseus.PerseusEvent) r4
            kotlin.ResultKt.a(r10)
            goto L79
        L53:
            kotlin.ResultKt.a(r10)
            com.deliveryhero.perseus.PerseusEvent[] r9 = new com.deliveryhero.perseus.PerseusEvent[]{r9}
            java.util.ArrayList r2 = kotlin.collections.CollectionsKt.f0(r9)
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            long r6 = r8.windowMillis
            com.deliveryhero.perseus.hits.EventBatcher$deliverBatchStartingWith$2 r10 = new com.deliveryhero.perseus.hits.EventBatcher$deliverBatchStartingWith$2
            r10.<init>(r2, r8, r9, r5)
            r0.L$0 = r5
            r0.L$1 = r2
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r10 = dl.N0.d(r6, r10, r0)
            if (r10 != r1) goto L79
            goto L89
        L79:
            kotlin.jvm.functions.Function2 r10 = r8.onBatch     // Catch: java.lang.Throwable -> L39
            r0.L$0 = r5     // Catch: java.lang.Throwable -> L39
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L39
            r0.L$2 = r9     // Catch: java.lang.Throwable -> L39
            r0.label = r3     // Catch: java.lang.Throwable -> L39
            java.lang.Object r10 = r10.invoke(r2, r0)     // Catch: java.lang.Throwable -> L39
            if (r10 != r1) goto L8a
        L89:
            return r1
        L8a:
            java.lang.Object r9 = r9.f50892a
            dl.s r9 = (dl.InterfaceC3065s) r9
            if (r9 == 0) goto Lab
        L90:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            dl.t r9 = (dl.C3067t) r9
            r9.U(r10)
            goto Lab
        L98:
            Aj.k r0 = r0.getContext()     // Catch: java.lang.Throwable -> Lae
            dl.J.m(r0)     // Catch: java.lang.Throwable -> Lae
            kotlin.jvm.functions.Function1<java.lang.Throwable, kotlin.Unit> r0 = r8.onError     // Catch: java.lang.Throwable -> Lae
            r0.invoke(r10)     // Catch: java.lang.Throwable -> Lae
            java.lang.Object r9 = r9.f50892a
            dl.s r9 = (dl.InterfaceC3065s) r9
            if (r9 == 0) goto Lab
            goto L90
        Lab:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        Lae:
            r10 = move-exception
            java.lang.Object r9 = r9.f50892a
            dl.s r9 = (dl.InterfaceC3065s) r9
            if (r9 == 0) goto Lbc
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            dl.t r9 = (dl.C3067t) r9
            r9.U(r0)
        Lbc:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.EventBatcher.deliverBatchStartingWith(com.deliveryhero.perseus.PerseusEvent, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit submissions$lambda$0(EventBatcher eventBatcher, Submission submission) {
        Intrinsics.d(submission, "submission");
        eventBatcher.submissions.n(submission);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (((dl.C3067t) r2).g(r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0066, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (r7.t(r5, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object flush(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.deliveryhero.perseus.hits.EventBatcher$flush$1
            if (r0 == 0) goto L13
            r0 = r7
            com.deliveryhero.perseus.hits.EventBatcher$flush$1 r0 = (com.deliveryhero.perseus.hits.EventBatcher$flush$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.deliveryhero.perseus.hits.EventBatcher$flush$1 r0 = new com.deliveryhero.perseus.hits.EventBatcher$flush$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            java.lang.Object r0 = r0.L$0
            dl.s r0 = (dl.InterfaceC3065s) r0
            kotlin.ResultKt.a(r7)
            goto L67
        L30:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L38:
            java.lang.Object r2 = r0.L$0
            dl.s r2 = (dl.InterfaceC3065s) r2
            kotlin.ResultKt.a(r7)
            goto L59
        L40:
            kotlin.ResultKt.a(r7)
            dl.t r2 = dl.J.a()
            fl.m r7 = r6.submissions
            com.deliveryhero.perseus.hits.EventBatcher$Submission$Flush r5 = new com.deliveryhero.perseus.hits.EventBatcher$Submission$Flush
            r5.<init>(r2)
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r7.t(r5, r0)
            if (r7 != r1) goto L59
            goto L66
        L59:
            r7 = 0
            r0.L$0 = r7
            r0.label = r3
            dl.t r2 = (dl.C3067t) r2
            java.lang.Object r7 = r2.g(r0)
            if (r7 != r1) goto L67
        L66:
            return r1
        L67:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.deliveryhero.perseus.hits.EventBatcher.flush(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void submit(PerseusEvent event) {
        Intrinsics.d(event, "event");
        this.submissions.n(new Submission.Track(event));
    }
}
