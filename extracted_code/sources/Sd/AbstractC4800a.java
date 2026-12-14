package sd;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;

/* renamed from: sd.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4800a {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f54871a = Logger.getLogger(AbstractC4800a.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f54872b = new AtomicBoolean(false);

    public static boolean a() {
        return f54872b.get();
    }
}
