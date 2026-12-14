package Ki;

import al.m;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ServiceConfigurationError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final List f9240a;

    static {
        try {
            Iterator it = Arrays.asList(new Li.d()).iterator();
            Intrinsics.c(it, "iterator(...)");
            f9240a = m.p2(m.a2(it));
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
