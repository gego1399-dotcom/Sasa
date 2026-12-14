package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* loaded from: classes.dex */
public class P8 {

    /* renamed from: a, reason: collision with root package name */
    public final String f29930a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f29931b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f29932c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f29933d;

    /* renamed from: e, reason: collision with root package name */
    public final long f29934e;

    public P8(String str, Class cls, boolean z5, boolean z6) {
        char charAt = str.charAt(0);
        if ((charAt < 'a' || charAt > 'z') && (charAt < 'A' || charAt > 'Z')) {
            throw new IllegalArgumentException("identifier must start with an ASCII letter: ".concat(str));
        }
        for (int i10 = 1; i10 < str.length(); i10++) {
            char charAt2 = str.charAt(i10);
            if ((charAt2 < 'a' || charAt2 > 'z') && ((charAt2 < 'A' || charAt2 > 'Z') && ((charAt2 < '0' || charAt2 > '9') && charAt2 != '_'))) {
                throw new IllegalArgumentException("identifier must contain only ASCII letters, digits or underscore: ".concat(str));
            }
        }
        this.f29930a = str;
        this.f29931b = cls;
        this.f29932c = z5;
        this.f29933d = z6;
        int identityHashCode = System.identityHashCode(this);
        long j10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            j10 |= 1 << (identityHashCode & 63);
            identityHashCode >>>= 6;
        }
        this.f29934e = j10;
    }

    public void a(Iterator it, c9 c9Var) {
        while (it.hasNext()) {
            b(it.next(), c9Var);
        }
    }

    public void b(Object obj, c9 c9Var) {
        c9Var.a(obj, this.f29930a);
    }

    public final String toString() {
        String name = getClass().getName();
        String name2 = this.f29931b.getName();
        int length = name.length();
        int length2 = name2.length();
        String str = this.f29930a;
        StringBuilder sb2 = new StringBuilder(str.length() + length + 1 + 1 + length2 + 1);
        A.B.z(sb2, name, "/", str, "[");
        return A.B.q(sb2, name2, "]");
    }
}
