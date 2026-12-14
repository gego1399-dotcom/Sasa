package ub;

import android.util.SparseArray;
import gb.d;
import j0.f;
import java.util.HashMap;

/* renamed from: ub.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4917a {

    /* renamed from: a, reason: collision with root package name */
    public static final SparseArray f55455a = new SparseArray();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f55456b;

    static {
        HashMap hashMap = new HashMap();
        f55456b = hashMap;
        hashMap.put(d.f45283a, 0);
        hashMap.put(d.f45284b, 1);
        hashMap.put(d.f45285c, 2);
        for (d dVar : hashMap.keySet()) {
            f55455a.append(((Integer) f55456b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) f55456b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i10) {
        d dVar = (d) f55455a.get(i10);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException(f.f(i10, "Unknown Priority for value "));
    }
}
