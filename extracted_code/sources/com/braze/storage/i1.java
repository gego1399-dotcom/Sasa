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
public final class i1 extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final FeatureFlagsDataStoreProvider$Companion f25195d = new FeatureFlagsDataStoreProvider$Companion(null);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f25196e = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f25197a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25198b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25199c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(Context context, String str, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25197a = str;
        this.f25198b = apiKey;
        this.f25199c = LazyKt.lazy(new C0197x(22, context, this));
    }

    public static final String a(Context context, i1 i1Var) {
        return StringUtils.getCacheFileSuffix(context, i1Var.f25197a, i1Var.f25198b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        C2847c a2 = e2.k.a(getContext(), C.p("com.braze.managers.featureflags.eligibility", (String) this.f25199c.getValue()), kotlin.collections.o.i(DataStoreKey.LAST_REFRESH_IN_SECONDS.getKey()));
        Context context = getContext();
        String p10 = C.p("com.braze.managers.featureflags.storage", (String) this.f25199c.getValue());
        FeatureFlagsDataStoreProvider$Companion featureFlagsDataStoreProvider$Companion = f25195d;
        return createOrGetDataStore(CollectionsKt.listOf(a2, new C2847c(context, p10, (Mg.r) null, new g1(featureFlagsDataStoreProvider$Companion), 12), new C2847c(getContext(), C.p("com.braze.managers.featureflags.impressions", (String) this.f25199c.getValue()), (Mg.r) null, new h1(featureFlagsDataStoreProvider$Companion), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25196e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.featureflags.", (String) this.f25199c.getValue());
    }
}
