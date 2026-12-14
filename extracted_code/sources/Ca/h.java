package Ca;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: f, reason: collision with root package name */
    public static final C5200d f2665f = new C5200d(1);

    /* renamed from: g, reason: collision with root package name */
    public static h f2666g;

    /* renamed from: a, reason: collision with root package name */
    public final Handler f2667a = new Handler(Looper.getMainLooper());

    /* renamed from: b, reason: collision with root package name */
    public final Set f2668b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f2669c;

    /* renamed from: d, reason: collision with root package name */
    public HashSet f2670d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f2671e;

    public h() {
        Set newSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        Intrinsics.c(newSetFromMap, "newSetFromMap(WeakHashMap())");
        this.f2668b = newSetFromMap;
        this.f2669c = new LinkedHashSet();
        this.f2670d = new HashSet();
        this.f2671e = new HashMap();
    }

    public final void a() {
        for (Activity activity : this.f2668b) {
            if (activity != null) {
                this.f2669c.add(new g(Ha.k.d(activity), this.f2667a, this.f2670d, activity.getClass().getSimpleName()));
            }
        }
    }
}
