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
public final class h2 extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final SdkMetadataDataStoreProvider$Companion f25188d = new SdkMetadataDataStoreProvider$Companion(null);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f25189e = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f25190a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25191b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25192c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(Context context, String str, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25190a = str;
        this.f25191b = apiKey;
        this.f25192c = LazyKt.lazy(new C0197x(21, context, this));
    }

    public static final String a(Context context, h2 h2Var) {
        return StringUtils.getCacheFileSuffix(context, h2Var.f25190a, h2Var.f25191b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(kotlin.collections.o.h(new C2847c(getContext(), C.p("com.braze.storage.sdk_metadata_cache", (String) this.f25192c.getValue()), (Mg.r) null, new g2(f25188d), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25189e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.sdk_metadata", (String) this.f25192c.getValue());
    }
}
