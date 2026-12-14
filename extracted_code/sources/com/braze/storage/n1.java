package com.braze.storage;

import android.content.Context;
import b2.InterfaceC1445h;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class n1 extends DataStoreProvider {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f25228a = new ConcurrentHashMap();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(Context context) {
        super(context);
        Intrinsics.d(context, "context");
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        Context applicationContext = getContext().getApplicationContext();
        Intrinsics.c(applicationContext, "getApplicationContext(...)");
        return createOrGetDataStore(kotlin.collections.o.h(e2.k.a(applicationContext, "com.appboy.storage.sessions.messaging_session", e2.k.f43914a)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25228a;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return "com.braze.messaging_session";
    }
}
