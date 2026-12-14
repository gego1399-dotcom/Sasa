package Ak;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: Ak.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0119p {

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0105b f938a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f939b;

    /* renamed from: c, reason: collision with root package name */
    public final AbstractC0105b f940c;

    /* renamed from: d, reason: collision with root package name */
    public final C0118o f941d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f942e;

    public C0119p(AbstractC0105b abstractC0105b, Object obj, AbstractC0105b abstractC0105b2, C0118o c0118o, Class cls) {
        if (abstractC0105b == null) {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
        }
        if (c0118o.f936b == T.f885f && abstractC0105b2 == null) {
            throw new IllegalArgumentException("Null messageDefaultInstance");
        }
        this.f938a = abstractC0105b;
        this.f939b = obj;
        this.f940c = abstractC0105b2;
        this.f941d = c0118o;
        if (!r.class.isAssignableFrom(cls)) {
            this.f942e = null;
            return;
        }
        try {
            this.f942e = cls.getMethod("valueOf", Integer.TYPE);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            throw new RuntimeException(Rh.C.u(new StringBuilder(name.length() + 52), "Generated message class \"", name, "\" missing method \"valueOf\"."), e10);
        }
    }

    public final Object a(Object obj) {
        if (this.f941d.f936b.f888a != U.f897i) {
            return obj;
        }
        try {
            return this.f942e.invoke(null, (Integer) obj);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public final Object b(Object obj) {
        return this.f941d.f936b.f888a == U.f897i ? Integer.valueOf(((r) obj).getNumber()) : obj;
    }
}
