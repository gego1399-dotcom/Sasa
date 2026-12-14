package Pi;

import Kj.n;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m extends f {

    /* renamed from: b, reason: collision with root package name */
    public final List f12478b;

    /* renamed from: c, reason: collision with root package name */
    public final l f12479c;

    /* renamed from: d, reason: collision with root package name */
    public Object f12480d;

    /* renamed from: e, reason: collision with root package name */
    public final Continuation[] f12481e;

    /* renamed from: f, reason: collision with root package name */
    public int f12482f;

    /* renamed from: g, reason: collision with root package name */
    public int f12483g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Object initial, Object context, List blocks) {
        super(context);
        Intrinsics.d(initial, "initial");
        Intrinsics.d(context, "context");
        Intrinsics.d(blocks, "blocks");
        this.f12478b = blocks;
        this.f12479c = new l(this);
        this.f12480d = initial;
        this.f12481e = new Continuation[blocks.size()];
        this.f12482f = -1;
    }

    @Override // Pi.f
    public final Object a(Object obj, Cj.c cVar) {
        this.f12483g = 0;
        if (this.f12478b.size() == 0) {
            return obj;
        }
        Intrinsics.d(obj, "<set-?>");
        this.f12480d = obj;
        if (this.f12482f < 0) {
            return c(cVar);
        }
        throw new IllegalStateException("Already started");
    }

    @Override // Pi.f
    public final Object b() {
        return this.f12480d;
    }

    @Override // Pi.f
    public final Object c(Continuation continuation) {
        Object coroutine_suspended;
        if (this.f12483g == this.f12478b.size()) {
            coroutine_suspended = this.f12480d;
        } else {
            Continuation continuation2 = Bj.g.intercepted(continuation);
            Intrinsics.d(continuation2, "continuation");
            int i10 = this.f12482f + 1;
            this.f12482f = i10;
            Continuation[] continuationArr = this.f12481e;
            continuationArr[i10] = continuation2;
            if (e(true)) {
                int i11 = this.f12482f;
                if (i11 < 0) {
                    throw new IllegalStateException("No more continuations to resume");
                }
                this.f12482f = i11 - 1;
                continuationArr[i11] = null;
                coroutine_suspended = this.f12480d;
            } else {
                coroutine_suspended = Bj.h.getCOROUTINE_SUSPENDED();
            }
        }
        if (coroutine_suspended == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        return coroutine_suspended;
    }

    @Override // Pi.f
    public final Object d(Object obj, Continuation continuation) {
        Intrinsics.d(obj, "<set-?>");
        this.f12480d = obj;
        return c(continuation);
    }

    public final boolean e(boolean z5) {
        n interceptor;
        Object subject;
        l continuation;
        do {
            int i10 = this.f12483g;
            List list = this.f12478b;
            if (i10 == list.size()) {
                if (z5) {
                    return true;
                }
                Result.Companion companion = Result.INSTANCE;
                f(Result.m66constructorimpl(this.f12480d));
                return false;
            }
            this.f12483g = i10 + 1;
            interceptor = (n) list.get(i10);
            try {
                subject = this.f12480d;
                continuation = this.f12479c;
                Intrinsics.d(interceptor, "interceptor");
                Intrinsics.d(subject, "subject");
                Intrinsics.d(continuation, "continuation");
                A.e(3, interceptor);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                f(Result.m66constructorimpl(ResultKt.createFailure(th2)));
                return false;
            }
        } while (interceptor.invoke(this, subject, continuation) != Bj.h.getCOROUTINE_SUSPENDED());
        return false;
    }

    public final void f(Object obj) {
        int i10 = this.f12482f;
        if (i10 < 0) {
            throw new IllegalStateException("No more continuations to resume");
        }
        Continuation[] continuationArr = this.f12481e;
        Continuation continuation = continuationArr[i10];
        Intrinsics.checkNotNull(continuation);
        int i11 = this.f12482f;
        this.f12482f = i11 - 1;
        continuationArr[i11] = null;
        if (!Result.m72isFailureimpl(obj)) {
            continuation.resumeWith(obj);
            return;
        }
        Throwable exception = Result.m69exceptionOrNullimpl(obj);
        Intrinsics.checkNotNull(exception);
        Intrinsics.d(exception, "exception");
        Intrinsics.d(continuation, "continuation");
        try {
            exception.getCause();
        } catch (Throwable unused) {
        }
        Result.Companion companion = Result.INSTANCE;
        continuation.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(exception)));
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        return this.f12479c.getContext();
    }
}
