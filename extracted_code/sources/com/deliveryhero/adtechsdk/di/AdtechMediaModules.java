package com.deliveryhero.adtechsdk.di;

import io.sentry.SentryEvent;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007J\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\fJ\u0006\u0010\r\u001a\u00020\tR\"\u0010\u0004\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/deliveryhero/adtechsdk/di/AdtechMediaModules;", "", "<init>", "()V", SentryEvent.JsonKeys.MODULES, "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lcom/deliveryhero/adtechsdk/di/MediaModule;", "register", "", "module", "all", "", "clear", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes.dex */
public final class AdtechMediaModules {
    public static final AdtechMediaModules INSTANCE = new AdtechMediaModules();
    private static final ConcurrentHashMap<Class<? extends MediaModule>, MediaModule> modules = new ConcurrentHashMap<>();

    private AdtechMediaModules() {
    }

    public final List<MediaModule> all() {
        Collection<MediaModule> values = modules.values();
        Intrinsics.c(values, "<get-values>(...)");
        return CollectionsKt.G0(values);
    }

    public final void clear() {
        modules.clear();
    }

    public final void register(MediaModule module) {
        Intrinsics.d(module, "module");
        modules.put(module.getClass(), module);
    }
}
