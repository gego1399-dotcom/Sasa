package com.braze.storage;

import B5.C0197x;
import Rh.C;
import android.content.Context;
import b2.InterfaceC1445h;
import com.braze.support.StringUtils;
import d2.C2847c;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class q1 extends DataStoreProvider {

    /* renamed from: c, reason: collision with root package name */
    public static final PushDeliveryDataStoreProvider$Companion f25257c = new PushDeliveryDataStoreProvider$Companion(null);

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f25258d = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f25259a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f25260b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(Context context, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25259a = apiKey;
        this.f25260b = LazyKt.lazy(new C0197x(25, context, this));
    }

    public static final String a(Context context, q1 q1Var) {
        return StringUtils.getCacheFileSuffix(context, null, q1Var.f25259a);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(kotlin.collections.o.h(new C2847c(getContext(), C.p("com.braze.storage.braze_push_delivery_storage", (String) this.f25260b.getValue()), (Mg.r) null, new p1(f25257c), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25258d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.push_delivery.", this.f25259a);
    }
}
