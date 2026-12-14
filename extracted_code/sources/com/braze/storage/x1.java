package com.braze.storage;

import B5.C0197x;
import Rh.C;
import android.content.Context;
import b2.InterfaceC1445h;
import com.braze.enums.DataStoreKey;
import com.braze.support.StringUtils;
import d2.C2847c;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class x1 extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final PushMaxDataStoreProvider$Companion f25313d = new PushMaxDataStoreProvider$Companion(null);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f25314e = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f25315a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25316b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25317c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(Context context, String str, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25315a = str;
        this.f25316b = apiKey;
        this.f25317c = LazyKt.lazy(new C0197x(29, context, this));
    }

    public static final String a(Context context, x1 x1Var) {
        return StringUtils.getCacheFileSuffix(context, x1Var.f25315a, x1Var.f25316b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(CollectionsKt.listOf(e2.k.a(getContext(), C.p("com.braze.storage.braze_push_max_metadata", (String) this.f25317c.getValue()), kotlin.collections.o.i(DataStoreKey.PUSH_MAX_LAST_UPDATE.getKey())), new C2847c(getContext(), C.p("com.braze.storage.braze_push_max_storage", (String) this.f25317c.getValue()), (Mg.r) null, new w1(f25313d), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25314e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.pushmax", (String) this.f25317c.getValue());
    }
}
