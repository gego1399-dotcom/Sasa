package hl;

import gl.InterfaceC3448j;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* renamed from: hl.A, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3609A implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final fl.z f46432a;

    public C3609A(fl.w wVar) {
        this.f46432a = wVar;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        Object t9 = this.f46432a.t(obj, continuation);
        return t9 == Bj.h.getCOROUTINE_SUSPENDED() ? t9 : Unit.INSTANCE;
    }
}
