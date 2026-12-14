package com.braze.storage;

import B5.C0197x;
import Rh.C;
import android.content.Context;
import b2.InterfaceC1445h;
import com.braze.enums.DataStoreKey;
import com.braze.support.StringUtils;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class c2 extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f25149d;

    /* renamed from: a, reason: collision with root package name */
    public final String f25150a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25151b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25152c;

    static {
        new SdkAuthenticationDataStoreProvider$Companion(null);
        f25149d = new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(Context context, String str, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25150a = str;
        this.f25151b = apiKey;
        this.f25152c = LazyKt.lazy(new C0197x(17, context, this));
    }

    public static final String a(Context context, c2 c2Var) {
        return StringUtils.getCacheFileSuffix(context, c2Var.f25150a, c2Var.f25151b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(kotlin.collections.o.h(e2.k.a(getContext(), C.p("com.braze.storage.sdk_auth_cache", (String) this.f25152c.getValue()), kotlin.collections.o.i(DataStoreKey.SDK_AUTH.getKey()))));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25149d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.sdk_auth", (String) this.f25152c.getValue());
    }
}
