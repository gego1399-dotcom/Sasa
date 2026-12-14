package com.shakebugs.shake.internal;

import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public abstract class v8 {

    /* renamed from: a, reason: collision with root package name */
    private final dl.G f41283a;

    public v8() {
        C4061e c4061e = dl.W.f42970a;
        this.f41283a = dl.J.b(ExecutorC4060d.f50774b);
    }

    public final dl.G a() {
        return this.f41283a;
    }

    public abstract Object a(Object obj, Continuation continuation);

    public static /* synthetic */ Object a(v8 v8Var, Object obj, Continuation continuation, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return v8Var.a(obj, continuation);
    }
}
