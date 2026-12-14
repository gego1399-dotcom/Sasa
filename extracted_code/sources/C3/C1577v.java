package c3;

import java.util.Objects;

/* renamed from: c3.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1577v extends r {

    /* renamed from: e, reason: collision with root package name */
    public static final Object f23521e = new Object();

    /* renamed from: c, reason: collision with root package name */
    public final Object f23522c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f23523d;

    public C1577v(z2.Q q5, Object obj, Object obj2) {
        super(q5);
        this.f23522c = obj;
        this.f23523d = obj2;
    }

    @Override // c3.r, z2.Q
    public final int b(Object obj) {
        Object obj2;
        if (f23521e.equals(obj) && (obj2 = this.f23523d) != null) {
            obj = obj2;
        }
        return this.f23506b.b(obj);
    }

    @Override // c3.r, z2.Q
    public final z2.O f(int i10, z2.O o3, boolean z5) {
        this.f23506b.f(i10, o3, z5);
        if (Objects.equals(o3.f58784b, this.f23523d) && z5) {
            o3.f58784b = f23521e;
        }
        return o3;
    }

    @Override // c3.r, z2.Q
    public final Object l(int i10) {
        Object l10 = this.f23506b.l(i10);
        return Objects.equals(l10, this.f23523d) ? f23521e : l10;
    }

    @Override // c3.r, z2.Q
    public final z2.P m(int i10, z2.P p10, long j10) {
        this.f23506b.m(i10, p10, j10);
        if (Objects.equals(p10.f58792a, this.f23522c)) {
            p10.f58792a = z2.P.f58790q;
        }
        return p10;
    }
}
