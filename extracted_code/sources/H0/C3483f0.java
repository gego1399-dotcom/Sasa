package h0;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import y.C5253K;
import y.C5255M;

/* renamed from: h0.f0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3483f0 {

    /* renamed from: a, reason: collision with root package name */
    public final C3513y f45798a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC3510v f45799b;

    /* renamed from: c, reason: collision with root package name */
    public final C3507s f45800c;

    /* renamed from: d, reason: collision with root package name */
    public final Function2 f45801d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f45802e;

    /* renamed from: f, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f45803f;

    /* renamed from: g, reason: collision with root package name */
    public final Object f45804g;

    /* renamed from: h, reason: collision with root package name */
    public final AtomicReference f45805h = new AtomicReference(EnumC3485g0.f45812c);

    /* renamed from: i, reason: collision with root package name */
    public C5253K f45806i;

    /* renamed from: j, reason: collision with root package name */
    public final p0.i f45807j;

    /* renamed from: k, reason: collision with root package name */
    public final C3506r0 f45808k;

    public C3483f0(C3513y c3513y, AbstractC3510v abstractC3510v, C3507s c3507s, C5255M c5255m, Function2 function2, boolean z5, com.google.android.gms.auth.api.signin.internal.i iVar, Object obj) {
        this.f45798a = c3513y;
        this.f45799b = abstractC3510v;
        this.f45800c = c3507s;
        this.f45801d = function2;
        this.f45802e = z5;
        this.f45803f = iVar;
        this.f45804g = obj;
        C5253K c5253k = y.T.f57899a;
        Intrinsics.b(c5253k, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
        this.f45806i = c5253k;
        p0.i iVar2 = new p0.i();
        iVar2.g(c5255m, c3507s.y());
        this.f45807j = iVar2;
        this.f45808k = new C3506r0(iVar.f28679d);
    }

    public final void a() {
        AtomicReference atomicReference = this.f45805h;
        try {
            switch (((EnumC3485g0) atomicReference.get()).ordinal()) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                case 3:
                case 4:
                    throw new IllegalStateException("The paused composition has not completed yet");
                case 5:
                    b();
                    EnumC3485g0 enumC3485g0 = EnumC3485g0.f45815f;
                    EnumC3485g0 enumC3485g02 = EnumC3485g0.f45816g;
                    while (!atomicReference.compareAndSet(enumC3485g0, enumC3485g02)) {
                        if (atomicReference.get() != enumC3485g0) {
                            AbstractC3491j0.b("Unexpected state change from: " + enumC3485g0 + " to: " + enumC3485g02 + '.');
                            return;
                        }
                    }
                    return;
                case 6:
                    throw new IllegalStateException("The paused composition has already been applied");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e10) {
            atomicReference.set(EnumC3485g0.f45810a);
            throw e10;
        }
    }

    public final void b() {
        synchronized (this.f45804g) {
            try {
                this.f45808k.a(this.f45803f, this.f45807j);
                this.f45807j.c();
                this.f45807j.d();
                this.f45807j.b();
                this.f45798a.f46004q = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                this.f45807j.b();
                this.f45798a.f46004q = null;
                throw th2;
            }
        }
    }

    public final boolean c() {
        return ((EnumC3485g0) this.f45805h.get()).compareTo(EnumC3485g0.f45815f) >= 0;
    }

    public final void d() {
        boolean z5;
        EnumC3485g0 enumC3485g0 = EnumC3485g0.f45813d;
        EnumC3485g0 enumC3485g02 = EnumC3485g0.f45815f;
        while (true) {
            AtomicReference atomicReference = this.f45805h;
            if (atomicReference.compareAndSet(enumC3485g0, enumC3485g02)) {
                z5 = true;
                break;
            } else if (atomicReference.get() != enumC3485g0) {
                z5 = false;
                break;
            }
        }
        if (z5) {
            return;
        }
        AbstractC3491j0.b("Unexpected state change from: " + enumC3485g0 + " to: " + enumC3485g02 + '.');
    }

    public final void e() {
        boolean z5;
        AtomicReference atomicReference = this.f45805h;
        Object obj = atomicReference.get();
        EnumC3485g0 enumC3485g0 = EnumC3485g0.f45813d;
        if (obj == enumC3485g0) {
            return;
        }
        EnumC3485g0 enumC3485g02 = EnumC3485g0.f45815f;
        while (true) {
            if (atomicReference.compareAndSet(enumC3485g02, enumC3485g0)) {
                z5 = true;
                break;
            } else if (atomicReference.get() != enumC3485g02) {
                z5 = false;
                break;
            }
        }
        if (z5) {
            return;
        }
        AbstractC3491j0.b("Unexpected state change from: " + enumC3485g02 + " to: " + enumC3485g0 + '.');
    }

    public final boolean f(K2.D d7) {
        AtomicReference atomicReference = this.f45805h;
        try {
            int ordinal = ((EnumC3485g0) atomicReference.get()).ordinal();
            C3513y c3513y = this.f45798a;
            AbstractC3510v abstractC3510v = this.f45799b;
            switch (ordinal) {
                case 0:
                    throw new IllegalStateException("The paused composition is invalid because of a previous exception");
                case 1:
                    throw new IllegalStateException("The paused composition has been cancelled");
                case 2:
                    C3507s c3507s = this.f45800c;
                    boolean z5 = this.f45802e;
                    if (z5) {
                        c3507s.f45950z = 100;
                        c3507s.f45949y = true;
                    }
                    try {
                        this.f45806i = abstractC3510v.b(c3513y, d7, this.f45801d);
                        EnumC3485g0 enumC3485g0 = EnumC3485g0.f45812c;
                        EnumC3485g0 enumC3485g02 = EnumC3485g0.f45813d;
                        while (true) {
                            if (!atomicReference.compareAndSet(enumC3485g0, enumC3485g02)) {
                                if (atomicReference.get() != enumC3485g0) {
                                    AbstractC3491j0.b("Unexpected state change from: " + enumC3485g0 + " to: " + enumC3485g02 + '.');
                                }
                            }
                        }
                        if (this.f45806i.g()) {
                            d();
                        }
                        return c();
                    } finally {
                        if (z5) {
                            c3507s.s();
                        }
                    }
                case 3:
                    EnumC3485g0 enumC3485g03 = EnumC3485g0.f45813d;
                    EnumC3485g0 enumC3485g04 = EnumC3485g0.f45814e;
                    while (true) {
                        if (!atomicReference.compareAndSet(enumC3485g03, enumC3485g04)) {
                            if (atomicReference.get() != enumC3485g03) {
                                AbstractC3491j0.b("Unexpected state change from: " + enumC3485g03 + " to: " + enumC3485g04 + '.');
                            }
                        }
                    }
                    try {
                        this.f45806i = abstractC3510v.m(c3513y, d7, this.f45806i);
                        EnumC3485g0 enumC3485g05 = EnumC3485g0.f45814e;
                        EnumC3485g0 enumC3485g06 = EnumC3485g0.f45813d;
                        while (true) {
                            if (!atomicReference.compareAndSet(enumC3485g05, enumC3485g06)) {
                                if (atomicReference.get() != enumC3485g05) {
                                    AbstractC3491j0.b("Unexpected state change from: " + enumC3485g05 + " to: " + enumC3485g06 + '.');
                                }
                            }
                        }
                        if (this.f45806i.g()) {
                            d();
                        }
                        return c();
                    } catch (Throwable th2) {
                        EnumC3485g0 enumC3485g07 = EnumC3485g0.f45814e;
                        EnumC3485g0 enumC3485g08 = EnumC3485g0.f45813d;
                        while (true) {
                            if (!atomicReference.compareAndSet(enumC3485g07, enumC3485g08)) {
                                if (atomicReference.get() != enumC3485g07) {
                                    AbstractC3491j0.b("Unexpected state change from: " + enumC3485g07 + " to: " + enumC3485g08 + '.');
                                }
                            }
                        }
                        throw th2;
                    }
                case 4:
                    AbstractC3508t.d("Recursive call to resume()");
                    throw new KotlinNothingValueException();
                case 5:
                    throw new IllegalStateException("Pausable composition is complete and apply() should be applied");
                case 6:
                    throw new IllegalStateException("The paused composition has been applied");
                default:
                    throw new NoWhenBranchMatchedException();
            }
        } catch (Exception e10) {
            atomicReference.set(EnumC3485g0.f45810a);
            throw e10;
        }
    }
}
