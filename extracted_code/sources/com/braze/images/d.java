package com.braze.images;

import Bj.h;
import Cj.i;
import android.content.Context;
import com.braze.support.BrazeLogger;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class d extends i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f24560a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DefaultBrazeImageLoader f24561b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, DefaultBrazeImageLoader defaultBrazeImageLoader, Continuation continuation) {
        super(2, continuation);
        this.f24560a = context;
        this.f24561b = defaultBrazeImageLoader;
    }

    public static final String a() {
        return "Initializing disk cache";
    }

    public static final String b() {
        return "Disk cache initialized";
    }

    public static final String c() {
        return "Image loader was replaced. Disk cache shut down";
    }

    public static final String d() {
        return "Caught exception creating new disk cache. Unable to create new disk cache";
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f24560a, this.f24561b, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new d(this.f24560a, this.f24561b, (Continuation) obj2).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        ReentrantLock reentrantLock;
        String str;
        String str2;
        AtomicBoolean atomicBoolean;
        String str3;
        a aVar;
        String str4;
        h.getCOROUTINE_SUSPENDED();
        ResultKt.a(obj);
        c cVar = DefaultBrazeImageLoader.Companion;
        Context context = this.f24560a;
        cVar.getClass();
        File a2 = c.a(context, "appboy.imageloader.lru.cache");
        reentrantLock = this.f24561b.diskCacheLock;
        DefaultBrazeImageLoader defaultBrazeImageLoader = this.f24561b;
        reentrantLock.lock();
        try {
            try {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                str2 = DefaultBrazeImageLoader.TAG;
                BrazeLogger.brazelog$default(brazeLogger, str2, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.f(5), 14, (Object) null);
                defaultBrazeImageLoader.diskLruCache = new a(a2);
                atomicBoolean = defaultBrazeImageLoader.isOffline;
                if (atomicBoolean.get()) {
                    str3 = DefaultBrazeImageLoader.TAG;
                    BrazeLogger.brazelog$default(brazeLogger, str3, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.f(7), 14, (Object) null);
                    aVar = defaultBrazeImageLoader.diskLruCache;
                    if (aVar == null) {
                        Intrinsics.k("diskLruCache");
                        throw null;
                    }
                    aVar.a();
                } else {
                    str4 = DefaultBrazeImageLoader.TAG;
                    BrazeLogger.brazelog$default(brazeLogger, str4, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new H5.f(6), 14, (Object) null);
                    defaultBrazeImageLoader.isDiskCacheStarting = false;
                }
            } catch (Exception e10) {
                BrazeLogger brazeLogger2 = BrazeLogger.INSTANCE;
                str = DefaultBrazeImageLoader.TAG;
                BrazeLogger.brazelog$default(brazeLogger2, str, BrazeLogger.Priority.f25326E, (Throwable) e10, false, (Function0) new H5.f(8), 8, (Object) null);
            }
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
            return unit;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
