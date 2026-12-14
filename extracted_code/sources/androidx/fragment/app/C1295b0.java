package androidx.fragment.app;

/* renamed from: androidx.fragment.app.b0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1295b0 {

    /* renamed from: b, reason: collision with root package name */
    public static final y.U f21479b = new y.U(0);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f21480a;

    public C1295b0(k0 k0Var) {
        this.f21480a = k0Var;
    }

    public static Class b(String str, ClassLoader classLoader) {
        y.U u = f21479b;
        y.U u6 = (y.U) u.get(classLoader);
        if (u6 == null) {
            u6 = new y.U(0);
            u.put(classLoader, u6);
        }
        Class cls = (Class) u6.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        u6.put(str, cls2);
        return cls2;
    }

    public static Class c(String str, ClassLoader classLoader) {
        try {
            return b(str, classLoader);
        } catch (ClassCastException e10) {
            throw new F(A.B.m("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), e10);
        } catch (ClassNotFoundException e11) {
            throw new F(A.B.m("Unable to instantiate fragment ", str, ": make sure class name exists"), e11);
        }
    }

    public final I a(String str) {
        return I.instantiate(this.f21480a.f21552x.f21463b, str, null);
    }
}
