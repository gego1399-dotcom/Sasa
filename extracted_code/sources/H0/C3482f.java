package h0;

import dl.C3056n;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p0.C4556a;
import y.C5248F;

/* renamed from: h0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3482f implements X {

    /* renamed from: a, reason: collision with root package name */
    public final com.deliveryhero.perseus.e f45792a;

    /* renamed from: c, reason: collision with root package name */
    public Throwable f45794c;

    /* renamed from: b, reason: collision with root package name */
    public final Object f45793b = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final C4556a f45795d = new C4556a(0);

    /* renamed from: e, reason: collision with root package name */
    public C5248F f45796e = new C5248F();

    /* renamed from: f, reason: collision with root package name */
    public C5248F f45797f = new C5248F();

    public C3482f(com.deliveryhero.perseus.e eVar) {
        this.f45792a = eVar;
    }

    public final void a(long j10) {
        int i10;
        C3056n c3056n;
        Object m66constructorimpl;
        synchronized (this.f45793b) {
            try {
                C5248F c5248f = this.f45796e;
                this.f45796e = this.f45797f;
                this.f45797f = c5248f;
                C4556a c4556a = this.f45795d;
                do {
                    i10 = c4556a.get();
                } while (!c4556a.compareAndSet(i10, ((((i10 >>> 27) & 15) + 1) & 15) << 27));
                int i11 = c5248f.f57894b;
                for (int i12 = 0; i12 < i11; i12++) {
                    C3478d c3478d = (C3478d) c5248f.b(i12);
                    Function1 function1 = c3478d.f45783a;
                    if (function1 != null && (c3056n = c3478d.f45784b) != null) {
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            m66constructorimpl = Result.m66constructorimpl(function1.invoke(Long.valueOf(j10)));
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
                        }
                        c3056n.resumeWith(m66constructorimpl);
                    }
                }
                c5248f.i();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return Rd.A0.u(this, jVar);
    }

    @Override // h0.X
    public final Object k(Function1 function1, Continuation continuation) {
        int i10;
        int i11;
        int i12;
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(continuation));
        c3056n.s();
        C3478d c3478d = new C3478d();
        c3478d.f45783a = function1;
        c3478d.f45784b = c3056n;
        kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
        uVar.f50900a = -1;
        synchronized (this.f45793b) {
            Throwable th2 = this.f45794c;
            if (th2 != null) {
                Result.Companion companion = Result.INSTANCE;
                c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th2)));
            } else {
                C4556a c4556a = this.f45795d;
                do {
                    i10 = c4556a.get();
                    i11 = i10 + 1;
                } while (!c4556a.compareAndSet(i10, i11));
                boolean z5 = (134217727 & i11) == 1;
                uVar.f50900a = (i11 >>> 27) & 15;
                this.f45796e.g(c3478d);
                c3056n.u(new C3480e(c3478d, this, uVar));
                if (z5) {
                    try {
                        this.f45792a.invoke();
                    } catch (Throwable th3) {
                        synchronized (this.f45793b) {
                            try {
                                if (this.f45794c == null) {
                                    this.f45794c = th3;
                                    C5248F c5248f = this.f45796e;
                                    Object[] objArr = c5248f.f57893a;
                                    int i13 = c5248f.f57894b;
                                    for (int i14 = 0; i14 < i13; i14++) {
                                        C3056n c3056n2 = ((C3478d) objArr[i14]).f45784b;
                                        if (c3056n2 != null) {
                                            Result.Companion companion2 = Result.INSTANCE;
                                            c3056n2.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(th3)));
                                        }
                                    }
                                    this.f45796e.i();
                                    C4556a c4556a2 = this.f45795d;
                                    do {
                                        i12 = c4556a2.get();
                                    } while (!c4556a2.compareAndSet(i12, ((((i12 >>> 27) & 15) + 1) & 15) << 27));
                                    Unit unit = Unit.INSTANCE;
                                }
                            } catch (Throwable th4) {
                                throw th4;
                            }
                        }
                    }
                }
            }
        }
        Object r5 = c3056n.r();
        if (r5 == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        return r5;
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return Rd.A0.G(this, jVar);
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return Rd.A0.L(this, kVar);
    }
}
