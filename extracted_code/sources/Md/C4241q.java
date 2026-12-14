package md;

import java.security.AccessController;
import java.security.PrivilegedActionException;
import sun.misc.Unsafe;

/* renamed from: md.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4241q extends P4.y {

    /* renamed from: k, reason: collision with root package name */
    public static final Unsafe f51845k;

    /* renamed from: l, reason: collision with root package name */
    public static final long f51846l;
    public static final long m;
    public static final long n;

    /* renamed from: o, reason: collision with root package name */
    public static final long f51847o;

    /* renamed from: p, reason: collision with root package name */
    public static final long f51848p;

    static {
        Unsafe unsafe;
        try {
            try {
                unsafe = Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            unsafe = (Unsafe) AccessController.doPrivileged(new C4240p());
        }
        try {
            m = unsafe.objectFieldOffset(AbstractC4242s.class.getDeclaredField("c"));
            f51846l = unsafe.objectFieldOffset(AbstractC4242s.class.getDeclaredField("b"));
            n = unsafe.objectFieldOffset(AbstractC4242s.class.getDeclaredField("a"));
            f51847o = unsafe.objectFieldOffset(r.class.getDeclaredField("a"));
            f51848p = unsafe.objectFieldOffset(r.class.getDeclaredField("b"));
            f51845k = unsafe;
        } catch (NoSuchFieldException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // P4.y
    public final C4231g U(AbstractC4242s abstractC4242s) {
        C4231g c4231g;
        C4231g c4231g2 = C4231g.f51836d;
        do {
            c4231g = abstractC4242s.f51857b;
            if (c4231g2 == c4231g) {
                break;
            }
        } while (!c(abstractC4242s, c4231g, c4231g2));
        return c4231g;
    }

    @Override // P4.y
    public final r V(AbstractC4242s abstractC4242s) {
        r rVar;
        r rVar2 = r.f51849c;
        do {
            rVar = abstractC4242s.f51858c;
            if (rVar2 == rVar) {
                break;
            }
        } while (!e(abstractC4242s, rVar, rVar2));
        return rVar;
    }

    @Override // P4.y
    public final boolean c(AbstractC4242s abstractC4242s, C4231g c4231g, C4231g c4231g2) {
        return AbstractC4238n.a(f51845k, abstractC4242s, f51846l, c4231g, c4231g2);
    }

    @Override // P4.y
    public final boolean d(AbstractC4242s abstractC4242s, Object obj, Object obj2) {
        return AbstractC4239o.a(f51845k, abstractC4242s, n, obj, obj2);
    }

    @Override // P4.y
    public final boolean e(AbstractC4242s abstractC4242s, r rVar, r rVar2) {
        return AbstractC4237m.a(f51845k, abstractC4242s, m, rVar, rVar2);
    }

    @Override // P4.y
    public final void y0(r rVar, r rVar2) {
        f51845k.putObject(rVar, f51848p, rVar2);
    }

    @Override // P4.y
    public final void z0(r rVar, Thread thread) {
        f51845k.putObject(rVar, f51847o, thread);
    }
}
