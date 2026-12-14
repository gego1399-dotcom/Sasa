package com.google.android.gms.internal.auth;

import java.util.Arrays;

/* loaded from: classes3.dex */
public abstract class y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f29477a;

    /* renamed from: b, reason: collision with root package name */
    public static final B0 f29478b;

    /* renamed from: c, reason: collision with root package name */
    public static final B0 f29479c;

    static {
        Class<?> cls;
        Class<?> cls2;
        B0 b0 = null;
        try {
            cls = Class.forName("com.google.protobuf.GeneratedMessage");
        } catch (Throwable unused) {
            cls = null;
        }
        f29477a = cls;
        try {
            cls2 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused2) {
            cls2 = null;
        }
        if (cls2 != null) {
            try {
                b0 = (B0) cls2.getConstructor(null).newInstance(null);
            } catch (Throwable unused3) {
            }
        }
        f29478b = b0;
        f29479c = new B0();
    }

    public static void a(B0 b0, Object obj, Object obj2) {
        b0.getClass();
        Y y6 = (Y) obj;
        A0 a02 = y6.zzc;
        A0 a03 = ((Y) obj2).zzc;
        A0 a04 = A0.f29334e;
        if (!a04.equals(a03)) {
            if (a04.equals(a02)) {
                int i10 = a02.f29335a + a03.f29335a;
                int[] copyOf = Arrays.copyOf(a02.f29336b, i10);
                System.arraycopy(a03.f29336b, 0, copyOf, a02.f29335a, a03.f29335a);
                Object[] copyOf2 = Arrays.copyOf(a02.f29337c, i10);
                System.arraycopy(a03.f29337c, 0, copyOf2, a02.f29335a, a03.f29335a);
                a02 = new A0(i10, copyOf, copyOf2, true);
            } else {
                a02.getClass();
                if (!a03.equals(a04)) {
                    if (!a02.f29338d) {
                        throw new UnsupportedOperationException();
                    }
                    int i11 = a02.f29335a + a03.f29335a;
                    a02.c(i11);
                    System.arraycopy(a03.f29336b, 0, a02.f29336b, a02.f29335a, a03.f29335a);
                    System.arraycopy(a03.f29337c, 0, a02.f29337c, a02.f29335a, a03.f29335a);
                    a02.f29335a = i11;
                }
            }
        }
        y6.zzc = a02;
    }

    public static boolean b(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }
}
