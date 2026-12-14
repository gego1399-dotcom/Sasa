package com.deliveryhero.perseus.common;

import Bj.h;
import Rd.A0;
import dl.C3067t;
import dl.G;
import dl.H;
import dl.J;
import fl.i;
import fl.m;
import il.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/deliveryhero/perseus/common/Coroutines;", "", "<init>", "()V", "Companion", "perseus.common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class Coroutines {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final m channel;
    private static final G scope;

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\b\u001a\u00020\u00062\u001c\u0010\u0007\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006H\u0086@¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/deliveryhero/perseus/common/Coroutines$Companion;", "", "<init>", "()V", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "callback", "enqueue", "(Lkotlin/jvm/functions/Function1;)V", "awaitPending", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ldl/G;", "scope", "Ldl/G;", "Lfl/m;", "Ldl/p0;", "channel", "Lfl/m;", "perseus.common_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Object awaitPending(Continuation<? super Unit> continuation) {
            C3067t a2 = J.a();
            enqueue(new Coroutines$Companion$awaitPending$2(a2, null));
            Object g8 = a2.g(continuation);
            return g8 == h.getCOROUTINE_SUSPENDED() ? g8 : Unit.INSTANCE;
        }

        public final void enqueue(Function1<? super Continuation<? super Unit>, ? extends Object> callback) {
            Intrinsics.d(callback, "callback");
            Coroutines.channel.n(J.x(Coroutines.scope, null, H.f42933b, new Coroutines$Companion$enqueue$1(callback, null), 1));
        }

        private Companion() {
        }
    }

    static {
        d b7 = J.b(J.d());
        scope = b7;
        i a2 = A0.a(Integer.MAX_VALUE, null, null, 6);
        J.x(b7, null, null, new Coroutines$Companion$channel$1$1(a2, null), 3);
        channel = a2;
    }
}
