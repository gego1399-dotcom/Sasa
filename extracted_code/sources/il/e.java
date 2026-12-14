package il;

import el.C3223b;
import java.util.Arrays;
import java.util.Collection;
import java.util.ServiceConfigurationError;

/* loaded from: classes4.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Collection f47217a;

    static {
        try {
            f47217a = al.m.p2(al.m.a2(Arrays.asList(new C3223b()).iterator()));
        } catch (Throwable th2) {
            throw new ServiceConfigurationError(th2.getMessage(), th2);
        }
    }
}
