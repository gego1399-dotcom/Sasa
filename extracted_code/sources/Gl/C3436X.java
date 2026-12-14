package gl;

import dl.C3056n;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gl.X, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3436X implements dl.Y {

    /* renamed from: a, reason: collision with root package name */
    public final C3438Z f45567a;

    /* renamed from: b, reason: collision with root package name */
    public final long f45568b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f45569c;

    /* renamed from: d, reason: collision with root package name */
    public final C3056n f45570d;

    public C3436X(C3438Z c3438z, long j10, Object obj, C3056n c3056n) {
        this.f45567a = c3438z;
        this.f45568b = j10;
        this.f45569c = obj;
        this.f45570d = c3056n;
    }

    @Override // dl.Y
    public final void dispose() {
        C3438Z c3438z = this.f45567a;
        synchronized (c3438z) {
            if (this.f45568b < c3438z.n()) {
                return;
            }
            Object[] objArr = c3438z.f45579h;
            Intrinsics.checkNotNull(objArr);
            if (a0.d(objArr, this.f45568b) != this) {
                return;
            }
            a0.f(objArr, this.f45568b, a0.f45587a);
            c3438z.i();
            Unit unit = Unit.INSTANCE;
        }
    }
}
