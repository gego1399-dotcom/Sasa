package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class A extends AbstractC2606a {
    private static Map<Object, A> defaultInstanceMap = new ConcurrentHashMap();
    protected int memoizedSerializedSize;
    protected i0 unknownFields;

    public A() {
        this.memoizedHashCode = 0;
        this.unknownFields = i0.f32934f;
        this.memoizedSerializedSize = -1;
    }

    public static A g(Class cls) {
        A a2 = defaultInstanceMap.get(cls);
        if (a2 == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                a2 = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (a2 != null) {
            return a2;
        }
        A a10 = (A) ((A) q0.b(cls)).f(6);
        if (a10 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, a10);
        return a10;
    }

    public static Object h(Method method, A a2, Object... objArr) {
        try {
            return method.invoke(a2, objArr);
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

    public static A j(A a2, AbstractC2615j abstractC2615j, r rVar) {
        C2613h c2613h = (C2613h) abstractC2615j;
        byte[] bArr = c2613h.f32933d;
        int x10 = c2613h.x();
        int size = c2613h.size();
        C2616k c2616k = new C2616k(bArr, x10, size, true);
        try {
            c2616k.M(size);
            A a10 = (A) a2.f(4);
            try {
                a0 a0Var = a0.f32911c;
                a0Var.getClass();
                e0 a11 = a0Var.a(a10.getClass());
                C2617l c2617l = (C2617l) c2616k.f30083c;
                if (c2617l == null) {
                    c2617l = new C2617l(c2616k);
                }
                a11.f(a10, c2617l, rVar);
                a11.a(a10);
                if (c2616k.f32948i != 0) {
                    throw new F("Protocol message end-group tag did not match expected tag.");
                }
                if (a10.i()) {
                    return a10;
                }
                throw new g0().a();
            } catch (F e10) {
                throw e10;
            } catch (IOException e11) {
                if (e11.getCause() instanceof F) {
                    throw ((F) e11.getCause());
                }
                throw new F(e11.getMessage(), e11);
            } catch (RuntimeException e12) {
                if (e12.getCause() instanceof F) {
                    throw ((F) e12.getCause());
                }
                throw e12;
            }
        } catch (F e13) {
            throw new IllegalArgumentException(e13);
        }
    }

    public static A k(A a2, byte[] bArr, r rVar) {
        int length = bArr.length;
        A a10 = (A) a2.f(4);
        try {
            a0 a0Var = a0.f32911c;
            a0Var.getClass();
            e0 a11 = a0Var.a(a10.getClass());
            C2609d c2609d = new C2609d();
            rVar.getClass();
            a11.e(a10, bArr, 0, length, c2609d);
            a11.a(a10);
            if (a10.memoizedHashCode != 0) {
                throw new RuntimeException();
            }
            if (a10.i()) {
                return a10;
            }
            throw new g0().a();
        } catch (F e10) {
            throw e10;
        } catch (IOException e11) {
            if (e11.getCause() instanceof F) {
                throw ((F) e11.getCause());
            }
            throw new F(e11.getMessage(), e11);
        } catch (IndexOutOfBoundsException unused) {
            throw F.f();
        }
    }

    public static void l(Class cls, A a2) {
        defaultInstanceMap.put(cls, a2);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2606a
    public final int a() {
        if (this.memoizedSerializedSize == -1) {
            a0 a0Var = a0.f32911c;
            a0Var.getClass();
            this.memoizedSerializedSize = a0Var.a(getClass()).i(this);
        }
        return this.memoizedSerializedSize;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2606a
    public final void d(C2618m c2618m) {
        a0 a0Var = a0.f32911c;
        a0Var.getClass();
        e0 a2 = a0Var.a(getClass());
        C2620o c2620o = c2618m.f32957c;
        if (c2620o == null) {
            c2620o = new C2620o(c2618m);
        }
        a2.d(this, c2620o);
    }

    public final AbstractC2629y e() {
        return (AbstractC2629y) f(5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a0 a0Var = a0.f32911c;
        a0Var.getClass();
        return a0Var.a(getClass()).g(this, (A) obj);
    }

    public abstract Object f(int i10);

    public final int hashCode() {
        int i10 = this.memoizedHashCode;
        if (i10 != 0) {
            return i10;
        }
        a0 a0Var = a0.f32911c;
        a0Var.getClass();
        int h6 = a0Var.a(getClass()).h(this);
        this.memoizedHashCode = h6;
        return h6;
    }

    public final boolean i() {
        byte byteValue = ((Byte) f(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        a0 a0Var = a0.f32911c;
        a0Var.getClass();
        boolean b7 = a0Var.a(getClass()).b(this);
        f(2);
        return b7;
    }

    public final String toString() {
        return T.e(this, super.toString());
    }
}
