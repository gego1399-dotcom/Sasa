package G;

import fl.EnumC3320a;
import gl.C3438Z;
import gl.a0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final C3438Z f5281a = a0.b(0, 16, EnumC3320a.f44790b, 1);

    public final Object a(i iVar, Continuation continuation) {
        Object emit = this.f5281a.emit(iVar, continuation);
        return emit == Bj.h.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    public final void b(i iVar) {
        this.f5281a.b(iVar);
    }
}
