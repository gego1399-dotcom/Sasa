package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.data.db.models.DbChatMessage;
import com.shakebugs.shake.internal.data.db.models.DbTicket;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class O1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f40173j;

    /* renamed from: k, reason: collision with root package name */
    public int f40174k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ o9 f40175l;
    public final /* synthetic */ String m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ O1(o9 o9Var, String str, String str2, Continuation continuation, int i10) {
        super(2, continuation);
        this.f40173j = i10;
        this.f40175l = o9Var;
        this.m = str;
        this.n = str2;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40173j) {
            case 0:
                return new O1(this.f40175l, this.m, this.n, continuation, 0);
            default:
                return new O1(this.f40175l, this.m, this.n, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f40173j) {
        }
        return ((O1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object a2;
        Object a10;
        switch (this.f40173j) {
            case 0:
                o9 o9Var = this.f40175l;
                Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
                int i10 = this.f40174k;
                try {
                    if (i10 == 0) {
                        ResultKt.a(obj);
                        DbChatMessage message = o9Var.f40908a.c(this.m);
                        String str = this.n;
                        Intrinsics.c(message, "message");
                        this.f40174k = 1;
                        a2 = o9Var.a(str, message, this);
                        if (a2 == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                    }
                } catch (Exception unused) {
                }
                return Unit.INSTANCE;
            default:
                String str2 = this.m;
                o9 o9Var2 = this.f40175l;
                Object coroutine_suspended2 = Bj.h.getCOROUTINE_SUSPENDED();
                int i11 = this.f40174k;
                try {
                    if (i11 == 0) {
                        ResultKt.a(obj);
                        DbTicket ticket = o9Var2.f40908a.e(str2);
                        List messages = o9Var2.f40908a.d(str2);
                        Intrinsics.c(messages, "messages");
                        if (!(messages instanceof Collection) || !messages.isEmpty()) {
                            Iterator it = messages.iterator();
                            while (it.hasNext()) {
                                if (((DbChatMessage) it.next()).getRead() == 0) {
                                    String str3 = this.n;
                                    Intrinsics.c(ticket, "ticket");
                                    this.f40174k = 1;
                                    a10 = o9Var2.a(str3, ticket, this);
                                    if (a10 == coroutine_suspended2) {
                                        return coroutine_suspended2;
                                    }
                                }
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.a(obj);
                    }
                } catch (Exception unused2) {
                }
                return Unit.INSTANCE;
        }
    }
}
