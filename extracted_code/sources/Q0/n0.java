package Q0;

/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final q0 f12639a;

    /* renamed from: b, reason: collision with root package name */
    public I f12640b;

    /* renamed from: c, reason: collision with root package name */
    public final m0 f12641c = new m0(this, 2);

    /* renamed from: d, reason: collision with root package name */
    public final m0 f12642d = new m0(this, 0);

    /* renamed from: e, reason: collision with root package name */
    public final m0 f12643e = new m0(this, 1);

    public n0(q0 q0Var) {
        this.f12639a = q0Var;
    }

    public final I a() {
        I i10 = this.f12640b;
        if (i10 != null) {
            return i10;
        }
        throw new IllegalArgumentException("SubcomposeLayoutState is not attached to SubcomposeLayout");
    }
}
