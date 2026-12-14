package kl;

import il.u;
import java.util.concurrent.TimeUnit;

/* renamed from: kl.k, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC4067k {

    /* renamed from: a, reason: collision with root package name */
    public static final String f50782a;

    /* renamed from: b, reason: collision with root package name */
    public static final long f50783b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f50784c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f50785d;

    /* renamed from: e, reason: collision with root package name */
    public static final long f50786e;

    /* renamed from: f, reason: collision with root package name */
    public static final C4063g f50787f;

    static {
        String str;
        int i10 = u.f47255a;
        try {
            str = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str == null) {
            str = "DefaultDispatcher";
        }
        f50782a = str;
        f50783b = il.h.i("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i11 = u.f47255a;
        if (i11 < 2) {
            i11 = 2;
        }
        f50784c = il.h.j(i11, 8, "kotlinx.coroutines.scheduler.core.pool.size");
        f50785d = il.h.j(2097150, 4, "kotlinx.coroutines.scheduler.max.pool.size");
        f50786e = TimeUnit.SECONDS.toNanos(il.h.i("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f50787f = C4063g.f50777a;
    }
}
