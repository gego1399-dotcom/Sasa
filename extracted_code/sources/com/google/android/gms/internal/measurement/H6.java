package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.IntentFilter;
import androidx.appcompat.widget.C1243n0;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

/* loaded from: classes.dex */
public final class H6 {

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f29726a = null;

    /* renamed from: b, reason: collision with root package name */
    public Object f29727b;

    public H6(C1243n0 c1243n0) {
        this.f29727b = c1243n0;
    }

    public Object a(Context context) {
        if (this.f29726a == null) {
            synchronized (this) {
                try {
                    if (this.f29726a == null) {
                        this.f29726a = ((C1243n0) this.f29727b).a(context);
                    }
                } finally {
                }
            }
        }
        return this.f29726a;
    }

    public G6 b(final C2369z5 c2369z5) {
        final C2350x6 c2350x6 = (C2350x6) this.f29726a;
        C2350x6 c2350x62 = G6.f29690j;
        if (c2350x6 != c2350x62) {
            E0 e02 = G6.f29689i;
            e02.getClass();
            final C2.U u = new C2.U();
            u.f2317a = false;
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) e02.f29642a;
            Context context = c2369z5.f30523b;
            String str = c2350x6.f30500d;
            if (str == null) {
                str = (String) c2350x6.f30497a.apply(context);
                c2350x6.f30500d = str;
            }
            C2360y6 c2360y6 = (C2360y6) concurrentHashMap.computeIfAbsent(str, new Function() { // from class: com.google.android.gms.internal.measurement.F6
                @Override // java.util.function.Function
                public final /* synthetic */ Object apply(Object obj) {
                    C2360y6 c2360y62 = new C2360y6(new G6(C2369z5.this, c2350x6));
                    u.f2317a = true;
                    return c2360y62;
                }
            });
            if (u.f2317a) {
                Context context2 = c2369z5.f30523b;
                E0 e03 = new E0(e02);
                if (W6.f30057a == null) {
                    synchronized (W6.class) {
                        try {
                            if (W6.f30057a == null) {
                                if (!Objects.equals(context2.getPackageName(), "com.google.android.gms")) {
                                    if (PlatformVersion.isAtLeastT()) {
                                        context2.registerReceiver(new W6(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"), 2);
                                    } else {
                                        context2.registerReceiver(new W6(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"));
                                    }
                                }
                                W6.f30057a = e03;
                            }
                        } finally {
                        }
                    }
                }
            }
            this.f29727b = c2360y6.f30509a;
            this.f29726a = c2350x62;
        }
        return (G6) this.f29727b;
    }
}
