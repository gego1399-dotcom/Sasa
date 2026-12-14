package md;

import java.util.logging.Logger;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: a, reason: collision with root package name */
    public final Object f51808a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public final String f51809b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Logger f51810c;

    public T(Class cls) {
        this.f51809b = cls.getName();
    }

    public final Logger a() {
        Logger logger = this.f51810c;
        if (logger != null) {
            return logger;
        }
        synchronized (this.f51808a) {
            try {
                Logger logger2 = this.f51810c;
                if (logger2 != null) {
                    return logger2;
                }
                Logger logger3 = Logger.getLogger(this.f51809b);
                this.f51810c = logger3;
                return logger3;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
