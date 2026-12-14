package dl;

/* loaded from: classes.dex */
public abstract class I0 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f42937a = new ThreadLocal();

    public static AbstractC3043g0 a() {
        ThreadLocal threadLocal = f42937a;
        AbstractC3043g0 abstractC3043g0 = (AbstractC3043g0) threadLocal.get();
        if (abstractC3043g0 != null) {
            return abstractC3043g0;
        }
        C3046i c3046i = new C3046i(Thread.currentThread());
        threadLocal.set(c3046i);
        return c3046i;
    }
}
