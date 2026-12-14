package fl;

import dl.C3056n;
import dl.J;
import dl.R0;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c implements R0 {

    /* renamed from: a, reason: collision with root package name */
    public Object f44795a = k.f44832p;

    /* renamed from: b, reason: collision with root package name */
    public C3056n f44796b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f44797c;

    public c(i iVar) {
        this.f44797c = iVar;
    }

    public static final void a(c cVar) {
        C3056n c3056n = cVar.f44796b;
        Intrinsics.checkNotNull(c3056n);
        cVar.f44796b = null;
        cVar.f44795a = k.f44830l;
        Throwable m = cVar.f44797c.m();
        if (m == null) {
            Result.Companion companion = Result.INSTANCE;
            c3056n.resumeWith(Result.m66constructorimpl(Boolean.FALSE));
        } else {
            Result.Companion companion2 = Result.INSTANCE;
            c3056n.resumeWith(Result.m66constructorimpl(ResultKt.createFailure(m)));
        }
    }

    @Override // dl.R0
    public final void b(il.s sVar, int i10) {
        C3056n c3056n = this.f44796b;
        if (c3056n != null) {
            c3056n.b(sVar, i10);
        }
    }

    public final Object c(Cj.c cVar) {
        q qVar;
        Boolean bool;
        Object obj = this.f44795a;
        boolean z5 = true;
        if (obj == k.f44832p || obj == k.f44830l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = i.f44811i;
            i iVar = this.f44797c;
            q qVar2 = (q) atomicReferenceFieldUpdater.get(iVar);
            while (true) {
                if (iVar.y()) {
                    this.f44795a = k.f44830l;
                    Throwable m = iVar.m();
                    if (m != null) {
                        int i10 = il.t.f47254a;
                        throw m;
                    }
                    z5 = false;
                } else {
                    long andIncrement = i.f44807e.getAndIncrement(iVar);
                    long j10 = k.f44820b;
                    long j11 = andIncrement / j10;
                    int i11 = (int) (andIncrement % j10);
                    if (qVar2.f47253c != j11) {
                        qVar = iVar.l(j11, qVar2);
                        if (qVar == null) {
                            continue;
                        }
                    } else {
                        qVar = qVar2;
                    }
                    Object J10 = iVar.J(qVar, i11, andIncrement, null);
                    Od.w wVar = k.m;
                    if (J10 == wVar) {
                        throw new IllegalStateException("unreachable");
                    }
                    Od.w wVar2 = k.f44831o;
                    if (J10 == wVar2) {
                        if (andIncrement < iVar.u()) {
                            qVar.b();
                        }
                        qVar2 = qVar;
                    } else {
                        if (J10 == k.n) {
                            i iVar2 = this.f44797c;
                            C3056n r5 = J.r(Bj.g.intercepted(cVar));
                            try {
                                this.f44796b = r5;
                                Object J11 = iVar2.J(qVar, i11, andIncrement, this);
                                Function1 function1 = iVar2.f44816b;
                                if (J11 == wVar) {
                                    b(qVar, i11);
                                } else {
                                    int i12 = 4;
                                    F.A a2 = null;
                                    if (J11 == wVar2) {
                                        if (andIncrement < iVar2.u()) {
                                            qVar.b();
                                        }
                                        q qVar3 = (q) i.f44811i.get(iVar2);
                                        while (true) {
                                            if (iVar2.y()) {
                                                a(this);
                                                break;
                                            }
                                            long andIncrement2 = i.f44807e.getAndIncrement(iVar2);
                                            long j12 = k.f44820b;
                                            long j13 = andIncrement2 / j12;
                                            int i13 = (int) (andIncrement2 % j12);
                                            if (qVar3.f47253c != j13) {
                                                q l10 = iVar2.l(j13, qVar3);
                                                if (l10 != null) {
                                                    qVar3 = l10;
                                                }
                                            }
                                            Object J12 = iVar2.J(qVar3, i13, andIncrement2, this);
                                            if (J12 == k.m) {
                                                b(qVar3, i13);
                                                break;
                                            }
                                            if (J12 == k.f44831o) {
                                                if (andIncrement2 < iVar2.u()) {
                                                    qVar3.b();
                                                }
                                            } else {
                                                if (J12 == k.n) {
                                                    throw new IllegalStateException("unexpected");
                                                }
                                                qVar3.b();
                                                this.f44795a = J12;
                                                this.f44796b = null;
                                                bool = Boolean.TRUE;
                                                if (function1 != null) {
                                                    a2 = new F.A(i12, function1, J12);
                                                }
                                            }
                                        }
                                    } else {
                                        qVar.b();
                                        this.f44795a = J11;
                                        this.f44796b = null;
                                        bool = Boolean.TRUE;
                                        if (function1 != null) {
                                            a2 = new F.A(i12, function1, J11);
                                        }
                                    }
                                    r5.j(bool, a2);
                                }
                                Object r6 = r5.r();
                                Bj.h.getCOROUTINE_SUSPENDED();
                                return r6;
                            } catch (Throwable th2) {
                                r5.A();
                                throw th2;
                            }
                        }
                        qVar.b();
                        this.f44795a = J10;
                    }
                }
            }
        }
        return Boolean.valueOf(z5);
    }

    public final Object d() {
        Object obj = this.f44795a;
        Od.w wVar = k.f44832p;
        if (obj == wVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f44795a = wVar;
        if (obj != k.f44830l) {
            return obj;
        }
        Throwable o3 = this.f44797c.o();
        int i10 = il.t.f47254a;
        throw o3;
    }
}
