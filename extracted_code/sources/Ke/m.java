package Ke;

import gl.InterfaceC3448j;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C4079a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final /* synthetic */ class m implements InterfaceC3448j, kotlin.jvm.internal.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f9167a;

    public m(AtomicReference atomicReference) {
        this.f9167a = atomicReference;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        this.f9167a.set((i) obj);
        Unit unit = Unit.INSTANCE;
        Bj.h.getCOROUTINE_SUSPENDED();
        return unit;
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC3448j) && (obj instanceof kotlin.jvm.internal.f)) {
            return Intrinsics.areEqual(getFunctionDelegate(), ((kotlin.jvm.internal.f) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // kotlin.jvm.internal.f
    public final kotlin.e getFunctionDelegate() {
        return new C4079a(2, 4, AtomicReference.class, this.f9167a, "set", "set(Ljava/lang/Object;)V");
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
