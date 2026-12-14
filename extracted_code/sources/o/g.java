package O;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final f f11000a;

    static {
        e eVar = new e(50);
        f11000a = new f(eVar, eVar, eVar, eVar);
    }

    public static final f a(float f6) {
        d dVar = new d(f6);
        return new f(dVar, dVar, dVar, dVar);
    }

    public static final f b(float f6, float f10, float f11, float f12) {
        return new f(new d(f6), new d(f10), new d(f11), new d(f12));
    }

    public static f c(float f6, float f10) {
        return b(f6, f10, 0, 0);
    }
}
