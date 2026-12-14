package androidx.datastore.preferences.protobuf;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: androidx.datastore.preferences.protobuf.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1290y extends AbstractC1267a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, AbstractC1290y> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected g0 unknownFields;

    public AbstractC1290y() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = g0.f21274f;
    }

    public static AbstractC1290y d(Class cls) {
        AbstractC1290y abstractC1290y = defaultInstanceMap.get(cls);
        if (abstractC1290y == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                abstractC1290y = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (abstractC1290y != null) {
            return abstractC1290y;
        }
        AbstractC1290y abstractC1290y2 = (AbstractC1290y) ((AbstractC1290y) n0.d(cls)).c(6);
        if (abstractC1290y2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, abstractC1290y2);
        return abstractC1290y2;
    }

    public static Object e(Method method, AbstractC1290y abstractC1290y, Object... objArr) {
        try {
            return method.invoke(abstractC1290y, objArr);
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

    public static final boolean f(AbstractC1290y abstractC1290y, boolean z5) {
        byte byteValue = ((Byte) abstractC1290y.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        X x10 = X.f21243c;
        x10.getClass();
        boolean b7 = x10.a(abstractC1290y.getClass()).b(abstractC1290y);
        if (z5) {
            abstractC1290y.c(2);
        }
        return b7;
    }

    public static void j(Class cls, AbstractC1290y abstractC1290y) {
        abstractC1290y.h();
        defaultInstanceMap.put(cls, abstractC1290y);
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1267a
    public final int a(a0 a0Var) {
        int g8;
        int g9;
        if (g()) {
            if (a0Var == null) {
                X x10 = X.f21243c;
                x10.getClass();
                g9 = x10.a(getClass()).g(this);
            } else {
                g9 = a0Var.g(this);
            }
            if (g9 >= 0) {
                return g9;
            }
            throw new IllegalStateException(j0.f.f(g9, "serialized size must be non-negative, was "));
        }
        int i10 = this.memoizedSerializedSize;
        if ((i10 & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i10 & Integer.MAX_VALUE;
        }
        if (a0Var == null) {
            X x11 = X.f21243c;
            x11.getClass();
            g8 = x11.a(getClass()).g(this);
        } else {
            g8 = a0Var.g(this);
        }
        k(g8);
        return g8;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1267a
    public final void b(C1279m c1279m) {
        X x10 = X.f21243c;
        x10.getClass();
        a0 a2 = x10.a(getClass());
        J j10 = c1279m.f21301c;
        if (j10 == null) {
            j10 = new J(c1279m);
        }
        a2.e(this, j10);
    }

    public abstract Object c(int i10);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        X x10 = X.f21243c;
        x10.getClass();
        return x10.a(getClass()).i(this, (AbstractC1290y) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (g()) {
            X x10 = X.f21243c;
            x10.getClass();
            return x10.a(getClass()).h(this);
        }
        if (this.memoizedHashCode == 0) {
            X x11 = X.f21243c;
            x11.getClass();
            this.memoizedHashCode = x11.a(getClass()).h(this);
        }
        return this.memoizedHashCode;
    }

    public final AbstractC1290y i() {
        return (AbstractC1290y) c(4);
    }

    public final void k(int i10) {
        if (i10 < 0) {
            throw new IllegalStateException(j0.f.f(i10, "serialized size must be non-negative, was "));
        }
        this.memoizedSerializedSize = (i10 & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
    }

    public final String toString() {
        return P.d(this, super.toString());
    }
}
