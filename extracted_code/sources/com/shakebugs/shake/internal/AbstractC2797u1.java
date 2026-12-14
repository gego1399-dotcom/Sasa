package com.shakebugs.shake.internal;

import kl.C4061e;
import kl.ExecutorC4060d;

/* renamed from: com.shakebugs.shake.internal.u1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC2797u1 {

    /* renamed from: a, reason: collision with root package name */
    private final dl.G f41220a;

    public AbstractC2797u1() {
        C4061e c4061e = dl.W.f42970a;
        this.f41220a = dl.J.b(ExecutorC4060d.f50774b);
    }

    public final dl.G a() {
        return this.f41220a;
    }

    public abstract Object a(Object obj);

    public static /* synthetic */ Object a(AbstractC2797u1 abstractC2797u1, Object obj, int i10, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: execute");
        }
        if ((i10 & 1) != 0) {
            obj = null;
        }
        return abstractC2797u1.a(obj);
    }
}
