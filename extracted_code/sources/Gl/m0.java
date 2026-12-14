package gl;

import dl.C3056n;
import hl.AbstractC3612b;
import hl.AbstractC3613c;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m0 extends hl.d {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f45637a = new AtomicReference(null);

    @Override // hl.d
    public final boolean a(AbstractC3612b abstractC3612b) {
        AtomicReference atomicReference = this.f45637a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(a0.f45588b);
        return true;
    }

    @Override // hl.d
    public final Continuation[] b(AbstractC3612b abstractC3612b) {
        this.f45637a.set(null);
        return AbstractC3613c.f46440a;
    }

    public final Object c(k0 k0Var) {
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(k0Var));
        c3056n.s();
        Od.w wVar = a0.f45588b;
        while (true) {
            AtomicReference atomicReference = this.f45637a;
            if (atomicReference.compareAndSet(wVar, c3056n)) {
                break;
            }
            if (atomicReference.get() != wVar) {
                Result.Companion companion = Result.INSTANCE;
                c3056n.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                break;
            }
        }
        Object r5 = c3056n.r();
        Bj.h.getCOROUTINE_SUSPENDED();
        return r5 == Bj.h.getCOROUTINE_SUSPENDED() ? r5 : Unit.INSTANCE;
    }
}
