package al;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class l implements Iterator, Continuation, Lj.a {

    /* renamed from: a, reason: collision with root package name */
    public int f20082a;

    /* renamed from: b, reason: collision with root package name */
    public Object f20083b;

    /* renamed from: c, reason: collision with root package name */
    public Iterator f20084c;

    /* renamed from: d, reason: collision with root package name */
    public Continuation f20085d;

    public final RuntimeException b() {
        int i10 = this.f20082a;
        if (i10 == 4) {
            return new NoSuchElementException();
        }
        if (i10 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f20082a);
    }

    public final void c(Continuation continuation) {
        this.f20085d = continuation;
    }

    public final Object d(Object obj, Continuation continuation) {
        this.f20083b = obj;
        this.f20082a = 3;
        this.f20085d = continuation;
        Object coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
        if (coroutine_suspended == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        return coroutine_suspended == Bj.h.getCOROUTINE_SUSPENDED() ? coroutine_suspended : Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        return Aj.l.f841a;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i10 = this.f20082a;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2 || i10 == 3) {
                        return true;
                    }
                    if (i10 == 4) {
                        return false;
                    }
                    throw b();
                }
                Iterator it = this.f20084c;
                Intrinsics.checkNotNull(it);
                if (it.hasNext()) {
                    this.f20082a = 2;
                    return true;
                }
                this.f20084c = null;
            }
            this.f20082a = 5;
            Continuation continuation = this.f20085d;
            Intrinsics.checkNotNull(continuation);
            this.f20085d = null;
            continuation.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i10 = this.f20082a;
        if (i10 == 0 || i10 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i10 == 2) {
            this.f20082a = 1;
            Iterator it = this.f20084c;
            Intrinsics.checkNotNull(it);
            return it.next();
        }
        if (i10 != 3) {
            throw b();
        }
        this.f20082a = 0;
        Object obj = this.f20083b;
        this.f20083b = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        ResultKt.a(obj);
        this.f20082a = 4;
    }
}
