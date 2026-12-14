package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class E0 implements J0 {

    /* renamed from: b, reason: collision with root package name */
    public static final C2215k0 f29640b = new C2215k0(5);

    /* renamed from: c, reason: collision with root package name */
    public static final E8 f29641c = new E8();

    /* renamed from: a, reason: collision with root package name */
    public final Object f29642a;

    public /* synthetic */ E0(Object obj) {
        this.f29642a = obj;
    }

    public static void d(String str, D8 d8) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(d8.f29631b))));
        sb2.append(": logging error [");
        K8 k82 = d8.f29633d;
        if (k82 == null) {
            throw new IllegalStateException("cannot request log site information prior to postProcess()");
        }
        A8.c(1, k82, sb2);
        sb2.append("]: ");
        sb2.append(str);
        System.err.println(sb2);
        System.err.flush();
    }

    @Override // com.google.android.gms.internal.measurement.J0
    public boolean a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (((J0[]) this.f29642a)[i10].a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.J0
    public S0 b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            J0 j02 = ((J0[]) this.f29642a)[i10];
            if (j02.a(cls)) {
                return j02.b(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    public C2281q6 c(String str, boolean z5) {
        return new C2281q6(str, (H6) this.f29642a, z5);
    }

    public E0(int i10) {
        switch (i10) {
            case 5:
                this.f29642a = new ConcurrentHashMap();
                break;
            case 6:
                this.f29642a = new AtomicInteger();
                break;
            default:
                int i11 = O.f29847a;
                this.f29642a = new E0(new J0[]{C2215k0.f30284b, f29640b});
                break;
        }
    }

    public E0(Context context) {
        new ConcurrentHashMap();
        AbstractC2280q5.b(context != null, "Context cannot be null", new Object[0]);
        this.f29642a = context.getApplicationContext();
    }
}
