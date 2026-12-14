package za;

import android.preference.PreferenceManager;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final ReentrantReadWriteLock f59081a = new ReentrantReadWriteLock();

    /* renamed from: b, reason: collision with root package name */
    public static String f59082b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile boolean f59083c;

    public static void a() {
        if (f59083c) {
            return;
        }
        ReentrantReadWriteLock reentrantReadWriteLock = f59081a;
        reentrantReadWriteLock.writeLock().lock();
        try {
            if (!f59083c) {
                f59082b = PreferenceManager.getDefaultSharedPreferences(ya.o.a()).getString("com.facebook.appevents.AnalyticsUserIDStore.userID", null);
                f59083c = true;
            }
            reentrantReadWriteLock.writeLock().unlock();
        } catch (Throwable th2) {
            f59081a.writeLock().unlock();
            throw th2;
        }
    }
}
