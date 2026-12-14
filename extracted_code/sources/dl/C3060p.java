package dl;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.p, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3060p extends AbstractC3066s0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f43022e;

    /* renamed from: f, reason: collision with root package name */
    public final C3056n f43023f;

    public /* synthetic */ C3060p(C3056n c3056n, int i10) {
        this.f43022e = i10;
        this.f43023f = c3056n;
    }

    @Override // dl.AbstractC3066s0
    public final boolean j() {
        switch (this.f43022e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    @Override // dl.AbstractC3066s0
    public final void k(Throwable th2) {
        int i10 = this.f43022e;
        C3056n c3056n = this.f43023f;
        switch (i10) {
            case 0:
                Throwable q5 = c3056n.q(h());
                if (c3056n.w()) {
                    Continuation continuation = c3056n.f43016d;
                    Intrinsics.b(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
                    il.g gVar = (il.g) continuation;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = il.g.f47219h;
                    while (true) {
                        Object obj = atomicReferenceFieldUpdater.get(gVar);
                        Od.w wVar = il.h.f47225b;
                        if (Intrinsics.areEqual(obj, wVar)) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, wVar, q5)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != wVar) {
                                    break;
                                }
                            }
                            break;
                        } else if (obj instanceof Throwable) {
                            break;
                        } else {
                            while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                                if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                                    break;
                                }
                            }
                        }
                    }
                }
                c3056n.a(q5);
                if (!c3056n.w()) {
                    c3056n.n();
                    break;
                }
                break;
            default:
                Result.Companion companion = Result.INSTANCE;
                c3056n.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
                break;
        }
    }
}
