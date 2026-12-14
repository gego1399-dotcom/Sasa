package T8;

import gl.C3434V;
import gl.a0;
import gl.l0;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final l0 f15675a;

    /* renamed from: b, reason: collision with root package name */
    public final C3434V f15676b;

    /* renamed from: c, reason: collision with root package name */
    public final l0 f15677c;

    /* renamed from: d, reason: collision with root package name */
    public final C3434V f15678d;

    public b() {
        l0 c2 = a0.c(null);
        this.f15675a = c2;
        this.f15676b = new C3434V(c2);
        l0 c4 = a0.c(null);
        this.f15677c = c4;
        this.f15678d = new C3434V(c4);
    }

    public final void a(R8.f fVar) {
        l0 l0Var;
        Object value;
        do {
            l0Var = this.f15675a;
            value = l0Var.getValue();
        } while (!l0Var.h(value, fVar));
    }
}
