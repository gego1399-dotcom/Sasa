package com.braze.storage;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import nl.C4457h;
import nl.InterfaceC4454e;

/* loaded from: classes3.dex */
public final class a extends Cj.i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC4454e f25129a;

    /* renamed from: b, reason: collision with root package name */
    public int f25130b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f25131c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(2, continuation);
        this.f25131c = bVar;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f25131c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new a(this.f25131c, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        int i10 = this.f25130b;
        if (i10 == 0) {
            ResultKt.a(obj);
            InterfaceC4454e interfaceC4454e = this.f25131c.f25136a;
            this.f25129a = interfaceC4454e;
            this.f25130b = 1;
            if (((C4457h) interfaceC4454e).d(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            obj2 = interfaceC4454e;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj2 = this.f25129a;
            ResultKt.a(obj);
        }
        try {
            return Unit.INSTANCE;
        } finally {
            ((C4457h) obj2).f();
        }
    }
}
