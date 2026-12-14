package io.sentry.android.ndk;

import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.IDebugImagesLoader;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.ndk.NativeModuleListLoader;
import io.sentry.protocol.DebugImage;
import io.sentry.util.AutoClosableReentrantLock;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class a implements IDebugImagesLoader {

    /* renamed from: c, reason: collision with root package name */
    public static volatile ArrayList f48705c;

    /* renamed from: d, reason: collision with root package name */
    public static final AutoClosableReentrantLock f48706d = new AutoClosableReentrantLock();

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f48707a;

    /* renamed from: b, reason: collision with root package name */
    public final NativeModuleListLoader f48708b;

    public a(SentryAndroidOptions sentryAndroidOptions, NativeModuleListLoader nativeModuleListLoader) {
        this.f48707a = sentryAndroidOptions;
        this.f48708b = nativeModuleListLoader;
    }

    public static HashSet a(List list, Set set) {
        HashSet hashSet = new HashSet();
        int i10 = 0;
        while (i10 < list.size()) {
            DebugImage debugImage = (DebugImage) list.get(i10);
            i10++;
            DebugImage debugImage2 = i10 < list.size() ? (DebugImage) list.get(i10) : null;
            String imageAddr = debugImage2 != null ? debugImage2.getImageAddr() : null;
            Iterator it = set.iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                        long parseLong = Long.parseLong(((String) it.next()).replace("0x", ""), 16);
                        String imageAddr2 = debugImage.getImageAddr();
                        if (imageAddr2 != null) {
                            long parseLong2 = Long.parseLong(imageAddr2.replace("0x", ""), 16);
                            Long imageSize = debugImage.getImageSize();
                            long longValue = imageSize != null ? imageSize.longValue() + parseLong2 : imageAddr != null ? Long.parseLong(imageAddr.replace("0x", ""), 16) : Long.MAX_VALUE;
                            if (parseLong >= parseLong2 && parseLong < longValue) {
                                hashSet.add(debugImage);
                                break;
                            }
                        } else {
                            continue;
                        }
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
        return hashSet;
    }

    @Override // io.sentry.android.core.IDebugImagesLoader
    public final Set b(Set set) {
        AutoClosableReentrantLock autoClosableReentrantLock = f48706d;
        autoClosableReentrantLock.a();
        try {
            List c2 = c();
            if (c2 == null) {
                autoClosableReentrantLock.close();
                return null;
            }
            if (set.isEmpty()) {
                autoClosableReentrantLock.close();
                return null;
            }
            HashSet a2 = a(c2, set);
            if (!a2.isEmpty()) {
                autoClosableReentrantLock.close();
                return a2;
            }
            this.f48707a.getLogger().n(SentryLevel.WARNING, "No debug images found for any of the %d addresses.", Integer.valueOf(set.size()));
            autoClosableReentrantLock.close();
            return null;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    @Override // io.sentry.android.core.IDebugImagesLoader
    public final List c() {
        AutoClosableReentrantLock autoClosableReentrantLock = f48706d;
        autoClosableReentrantLock.a();
        try {
            if (f48705c == null) {
                try {
                    this.f48708b.getClass();
                    io.sentry.ndk.DebugImage[] nativeLoadModuleList = NativeModuleListLoader.nativeLoadModuleList();
                    if (nativeLoadModuleList != null) {
                        f48705c = new ArrayList(nativeLoadModuleList.length);
                        for (io.sentry.ndk.DebugImage debugImage : nativeLoadModuleList) {
                            DebugImage debugImage2 = new DebugImage();
                            debugImage2.setCodeFile(debugImage.getCodeFile());
                            debugImage2.setDebugFile(debugImage.getDebugFile());
                            debugImage2.setUuid(debugImage.getUuid());
                            debugImage2.setType(debugImage.getType());
                            debugImage2.setDebugId(debugImage.getDebugId());
                            debugImage2.setCodeId(debugImage.getCodeId());
                            debugImage2.setImageAddr(debugImage.getImageAddr());
                            debugImage2.setImageSize(debugImage.getImageSize());
                            debugImage2.setArch(debugImage.getArch());
                            f48705c.add(debugImage2);
                        }
                        this.f48707a.getLogger().n(SentryLevel.DEBUG, "Debug images loaded: %d", Integer.valueOf(f48705c.size()));
                    }
                } catch (Throwable th2) {
                    this.f48707a.getLogger().h(SentryLevel.ERROR, th2, "Failed to load debug images.", new Object[0]);
                }
            }
            autoClosableReentrantLock.close();
            return f48705c;
        } catch (Throwable th3) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }
}
