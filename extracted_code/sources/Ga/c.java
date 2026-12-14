package Ga;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f5716a;

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f5717b = LazyKt.lazy(b.f5715c);

    /* renamed from: c, reason: collision with root package name */
    public static HashSet f5718c;

    public static final void a(Bundle bundle) {
        if (!f5716a || bundle == null || bundle.isEmpty() || f5718c == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Set<String> keySet = bundle.keySet();
        Intrinsics.c(keySet, "parameters.keySet()");
        for (String param : keySet) {
            HashSet hashSet = f5718c;
            Intrinsics.checkNotNull(hashSet);
            if (!hashSet.contains(param)) {
                Intrinsics.c(param, "param");
                arrayList.add(param);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            bundle.remove((String) it.next());
        }
        bundle.putString("pm", "1");
    }
}
