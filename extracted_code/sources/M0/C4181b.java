package m0;

import kotlin.collections.AbstractC4077g;
import n0.C4333a;

/* renamed from: m0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C4181b extends AbstractC4077g {

    /* renamed from: c, reason: collision with root package name */
    public static final C4181b f51569c = new C4181b(C4189j.f51585e, 0);

    /* renamed from: a, reason: collision with root package name */
    public final C4189j f51570a;

    /* renamed from: b, reason: collision with root package name */
    public final int f51571b;

    public C4181b(C4189j c4189j, int i10) {
        this.f51570a = c4189j;
        this.f51571b = i10;
    }

    public final C4181b a(Object obj, C4333a c4333a) {
        C3.h u = this.f51570a.u(obj, obj != null ? obj.hashCode() : 0, c4333a, 0);
        return u == null ? this : new C4181b((C4189j) u.f2541c, this.f51571b + u.f2540b);
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f51570a.d(obj != null ? obj.hashCode() : 0, 0, obj);
    }

    @Override // java.util.Map
    public Object get(Object obj) {
        return this.f51570a.g(obj != null ? obj.hashCode() : 0, 0, obj);
    }
}
