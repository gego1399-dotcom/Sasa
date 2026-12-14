package com.incognia.internal;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.collections.o;

/* loaded from: classes.dex */
public final class L7E {

    /* renamed from: W, reason: collision with root package name */
    public final ccL f35830W;

    /* renamed from: b, reason: collision with root package name */
    public final String f35831b;

    /* renamed from: f9, reason: collision with root package name */
    public final W6 f35832f9;
    public final De0 sVU;

    public L7E(String str, ccL ccl, W6 w6) {
        De0 de0 = new De0(str);
        this.f35831b = str;
        this.f35830W = ccl;
        this.f35832f9 = w6;
        this.sVU = de0;
    }

    public final boolean W(List list) {
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            U91 u91 = (U91) it.next();
            Lazy lazy = U91.f36491b;
            AI b7 = this.f35830W.b(this.f35831b);
            List list2 = null;
            ArrayList arrayList = b7 != null ? b7.sVU : null;
            if (arrayList != null) {
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i10 = 0;
                while (i10 < size) {
                    Object obj = arrayList.get(i10);
                    i10++;
                    try {
                        arrayList2.add(kBc.b((String) obj));
                    } catch (Throwable unused) {
                    }
                }
                list2 = arrayList2;
            }
            if (list2 == null) {
                list2 = o.h(LUA.f35848W);
            }
            if (list2.contains(u91)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b(List list) {
        Boolean bool;
        Boolean bool2;
        AI b7 = this.f35830W.b(this.f35831b);
        if ((b7 == null || (bool2 = b7.f35137f9) == null) ? true : bool2.booleanValue()) {
            AI b8 = this.f35830W.b(this.f35831b);
            if (((b8 == null || (bool = b8.f35135W) == null) ? false : bool.booleanValue()) || b() || W(list)) {
                return true;
            }
        }
        return false;
    }

    public final boolean b() {
        Long l10;
        De0 de0 = this.sVU;
        de0.getClass();
        Long sVU = QHn.f36286b.sVU(de0.f35338b);
        this.f35832f9.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (sVU != null && elapsedRealtime >= sVU.longValue()) {
            long longValue = sVU.longValue();
            AI b7 = this.f35830W.b(this.f35831b);
            if (elapsedRealtime - longValue < ((b7 == null || (l10 = b7.f35136b) == null) ? TimeUnit.DAYS.toMillis(1L) : l10.longValue())) {
                return false;
            }
        }
        return true;
    }
}
