package hl;

import java.util.Arrays;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hl.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC3612b {

    /* renamed from: a, reason: collision with root package name */
    public d[] f46436a;

    /* renamed from: b, reason: collision with root package name */
    public int f46437b;

    /* renamed from: c, reason: collision with root package name */
    public int f46438c;

    /* renamed from: d, reason: collision with root package name */
    public C f46439d;

    public final d c() {
        d dVar;
        C c2;
        synchronized (this) {
            try {
                d[] dVarArr = this.f46436a;
                if (dVarArr == null) {
                    dVarArr = e();
                    this.f46436a = dVarArr;
                } else if (this.f46437b >= dVarArr.length) {
                    Object[] copyOf = Arrays.copyOf(dVarArr, dVarArr.length * 2);
                    Intrinsics.c(copyOf, "copyOf(...)");
                    this.f46436a = (d[]) copyOf;
                    dVarArr = (d[]) copyOf;
                }
                int i10 = this.f46438c;
                do {
                    dVar = dVarArr[i10];
                    if (dVar == null) {
                        dVar = d();
                        dVarArr[i10] = dVar;
                    }
                    i10++;
                    if (i10 >= dVarArr.length) {
                        i10 = 0;
                    }
                } while (!dVar.a(this));
                this.f46438c = i10;
                this.f46437b++;
                c2 = this.f46439d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (c2 != null) {
            c2.u(1);
        }
        return dVar;
    }

    public abstract d d();

    public abstract d[] e();

    public final void f(d dVar) {
        C c2;
        int i10;
        Continuation[] b7;
        synchronized (this) {
            try {
                int i11 = this.f46437b - 1;
                this.f46437b = i11;
                c2 = this.f46439d;
                if (i11 == 0) {
                    this.f46438c = 0;
                }
                Intrinsics.b(dVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                b7 = dVar.b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (Continuation continuation : b7) {
            if (continuation != null) {
                Result.Companion companion = Result.INSTANCE;
                continuation.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
            }
        }
        if (c2 != null) {
            c2.u(-1);
        }
    }

    public final C g() {
        C c2;
        synchronized (this) {
            c2 = this.f46439d;
            if (c2 == null) {
                c2 = new C(this.f46437b);
                this.f46439d = c2;
            }
        }
        return c2;
    }
}
