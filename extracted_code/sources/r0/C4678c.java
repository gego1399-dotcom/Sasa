package r0;

import java.util.Arrays;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import y.C5253K;

/* renamed from: r0.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4678c extends C4677b {

    /* renamed from: o, reason: collision with root package name */
    public final C4677b f54437o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f54438p;

    public C4678c(long j10, l lVar, Function1 function1, Function1 function12, C4677b c4677b) {
        super(j10, lVar, function1, function12);
        this.f54437o = c4677b;
        c4677b.k();
    }

    @Override // r0.C4677b, r0.AbstractC4681f
    public final void c() {
        if (this.f54445c) {
            return;
        }
        super.c();
        if (this.f54438p) {
            return;
        }
        this.f54438p = true;
        this.f54437o.l();
    }

    @Override // r0.C4677b
    public final j w() {
        C4678c c4678c;
        C4677b c4677b = this.f54437o;
        if (c4677b.m || c4677b.f54445c) {
            return new C4683h(this);
        }
        C5253K c5253k = this.f54432h;
        long j10 = this.f54444b;
        HashMap c2 = c5253k != null ? n.c(c4677b.g(), this, this.f54437o.d()) : null;
        Object obj = n.f54460c;
        synchronized (obj) {
            try {
                n.d(this);
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                if (c5253k == null || c5253k.f57879d == 0) {
                    c4678c = this;
                    a();
                    Unit unit = Unit.INSTANCE;
                } else {
                    c4678c = this;
                    j z5 = c4678c.z(this.f54437o.g(), c5253k, c2, this.f54437o.d());
                    if (!Intrinsics.areEqual(z5, i.f54448a)) {
                        return z5;
                    }
                    C5253K x10 = c4678c.f54437o.x();
                    if (x10 != null) {
                        x10.k(c5253k);
                    } else {
                        c4678c.f54437o.B(c5253k);
                        c4678c.f54432h = null;
                    }
                }
                if (Intrinsics.f(c4678c.f54437o.g(), j10) < 0) {
                    c4678c.f54437o.v();
                }
                C4677b c4677b2 = c4678c.f54437o;
                c4677b2.r(c4677b2.d().n(j10).f(c4678c.f54434j));
                c4678c.f54437o.A(j10);
                C4677b c4677b3 = c4678c.f54437o;
                int i10 = c4678c.f54446d;
                c4678c.f54446d = -1;
                if (i10 >= 0) {
                    int[] iArr = c4677b3.f54435k;
                    Intrinsics.d(iArr, "<this>");
                    int length = iArr.length;
                    int[] copyOf = Arrays.copyOf(iArr, length + 1);
                    copyOf[length] = i10;
                    Intrinsics.checkNotNull(copyOf);
                    c4677b3.f54435k = copyOf;
                } else {
                    c4677b3.getClass();
                }
                C4677b c4677b4 = c4678c.f54437o;
                l lVar = c4678c.f54434j;
                c4677b4.getClass();
                synchronized (obj) {
                    c4677b4.f54434j = c4677b4.f54434j.s(lVar);
                    Unit unit2 = Unit.INSTANCE;
                    C4677b c4677b5 = c4678c.f54437o;
                    int[] iArr2 = c4678c.f54435k;
                    c4677b5.getClass();
                    if (iArr2.length != 0) {
                        int[] iArr3 = c4677b5.f54435k;
                        if (iArr3.length != 0) {
                            int length2 = iArr3.length;
                            int length3 = iArr2.length;
                            int[] copyOf2 = Arrays.copyOf(iArr3, length2 + length3);
                            System.arraycopy(iArr2, 0, copyOf2, length2, length3);
                            Intrinsics.checkNotNull(copyOf2);
                            iArr2 = copyOf2;
                        }
                        c4677b5.f54435k = iArr2;
                    }
                }
                c4678c.m = true;
                if (!c4678c.f54438p) {
                    c4678c.f54438p = true;
                    c4678c.f54437o.l();
                }
                return i.f54448a;
            } catch (Throwable th3) {
                th = th3;
                throw th;
            }
        }
    }
}
