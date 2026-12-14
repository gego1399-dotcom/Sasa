package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import g0.AbstractC3328c;
import java.util.Comparator;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2303t implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30426a;

    public /* synthetic */ C2303t(int i10) {
        this.f30426a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f30426a) {
            case 0:
                int a2 = AbstractC1704b.a(obj);
                int a10 = AbstractC1704b.a(obj2);
                if (a2 != a10) {
                    return AbstractC3328c.b(a2, a10);
                }
                int d7 = AbstractC3328c.d(a2);
                if (d7 == 0) {
                    return ((Boolean) obj).compareTo((Boolean) obj2);
                }
                if (d7 == 1) {
                    return ((String) obj).compareTo((String) obj2);
                }
                if (d7 == 2) {
                    return ((Long) obj).compareTo((Long) obj2);
                }
                if (d7 == 3) {
                    return ((Double) obj).compareTo((Double) obj2);
                }
                throw null;
            default:
                return ((String) ((Map.Entry) obj).getKey()).compareTo((String) ((Map.Entry) obj2).getKey());
        }
    }
}
