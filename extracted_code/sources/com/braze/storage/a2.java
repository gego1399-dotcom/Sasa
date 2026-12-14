package com.braze.storage;

import android.content.Context;
import b2.InterfaceC1445h;
import d2.C2847c;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class a2 extends DataStoreProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final y1 f25134a = new y1();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f25135b = new ConcurrentHashMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(Context context) {
        super(context);
        Intrinsics.d(context, "context");
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(kotlin.collections.o.h(new C2847c(getContext(), "com.appboy.override.configuration.cache", (Mg.r) null, new z1(), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25135b;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.override.runtime_config";
    }
}
