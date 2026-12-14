package h0;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import y.C5247E;
import y.C5252J;

/* renamed from: h0.m0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3497m0 {

    /* renamed from: a, reason: collision with root package name */
    public C3513y f45843a;

    /* renamed from: b, reason: collision with root package name */
    public int f45844b;

    /* renamed from: c, reason: collision with root package name */
    public C3472a f45845c;

    /* renamed from: d, reason: collision with root package name */
    public Function2 f45846d;

    /* renamed from: e, reason: collision with root package name */
    public int f45847e;

    /* renamed from: f, reason: collision with root package name */
    public C5247E f45848f;

    /* renamed from: g, reason: collision with root package name */
    public C5252J f45849g;

    public C3497m0(C3513y c3513y) {
        this.f45843a = c3513y;
    }

    public static boolean a(F f6, C5252J c5252j) {
        Intrinsics.b(f6, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        I0 i02 = f6.f45721c;
        if (i02 == null) {
            i02 = W.f45776f;
        }
        return !i02.a(f6.g().f45716f, c5252j.g(f6));
    }

    public final boolean b() {
        if (this.f45843a != null) {
            C3472a c3472a = this.f45845c;
            if (c3472a != null ? c3472a.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final P c(Object obj) {
        P s6;
        C3513y c3513y = this.f45843a;
        return (c3513y == null || (s6 = c3513y.s(this, obj)) == null) ? P.f45755a : s6;
    }

    public final void d() {
        C3513y c3513y = this.f45843a;
        if (c3513y != null) {
            c3513y.f46002o = true;
            c3513y.f46007t.g();
        }
        this.f45843a = null;
        this.f45848f = null;
        this.f45849g = null;
        this.f45846d = null;
    }

    public final void e(boolean z5) {
        int i10 = this.f45844b;
        this.f45844b = z5 ? i10 | 32 : i10 & (-33);
    }
}
