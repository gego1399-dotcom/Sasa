package com.braze.storage;

import Rh.C;
import android.content.Context;
import b2.InterfaceC1445h;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class s2 extends DataStoreProvider {

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f25267b;

    /* renamed from: a, reason: collision with root package name */
    public final String f25268a;

    static {
        new TriggerAssetDataStoreProvider$Companion(null);
        f25267b = new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(Context context, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25268a = apiKey;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(kotlin.collections.o.h(e2.k.a(getContext(), C.p("com.appboy.storage.triggers.local_assets.", this.f25268a), e2.k.f43914a)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25267b;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.triggers.assets.", this.f25268a);
    }
}
