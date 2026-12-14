package Na;

import Rd.A0;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class D {

    /* renamed from: c, reason: collision with root package name */
    public static final io.sentry.util.g f10601c = new io.sentry.util.g(4);

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f10602d = new HashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f10603a;

    /* renamed from: b, reason: collision with root package name */
    public StringBuilder f10604b;

    public D() {
        A0.J("Request", "tag");
        this.f10603a = Intrinsics.j("Request", "FacebookSDK.");
        this.f10604b = new StringBuilder();
    }

    public final void a(Object value, String key) {
        Intrinsics.d(key, "key");
        Intrinsics.d(value, "value");
        b();
    }

    public final void b() {
        HashSet hashSet = ya.o.f58431a;
        synchronized (ya.o.f58431a) {
        }
    }
}
