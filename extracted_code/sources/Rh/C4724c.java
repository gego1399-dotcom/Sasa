package rh;

/* renamed from: rh.c, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4724c implements InterfaceC4723b {

    /* renamed from: b, reason: collision with root package name */
    public static final C4724c f54620b = new C4724c(null);

    /* renamed from: a, reason: collision with root package name */
    public final Object f54621a;

    public C4724c(Object obj) {
        this.f54621a = obj;
    }

    public static C4724c a(Object obj) {
        if (obj != null) {
            return new C4724c(obj);
        }
        throw new NullPointerException("instance cannot be null");
    }

    public static C4724c b(Object obj) {
        return obj == null ? f54620b : new C4724c(obj);
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        return this.f54621a;
    }
}
