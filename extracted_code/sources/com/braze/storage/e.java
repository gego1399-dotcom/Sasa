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
public final class e extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final BannersDataStoreProvider$Companion f25159d = new BannersDataStoreProvider$Companion(null);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f25160e = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f25161a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25162b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25163c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Context context, String str, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25161a = str;
        this.f25162b = apiKey;
        this.f25163c = LazyKt.lazy(new C0197x(18, context, this));
    }

    public static final String a(Context context, e eVar) {
        return StringUtils.getCacheFileSuffix(context, eVar.f25161a, eVar.f25162b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        C2847c a2 = e2.k.a(getContext(), C.p("com.braze.managers.banners.eligibility", (String) this.f25163c.getValue()), kotlin.collections.o.i(DataStoreKey.LAST_REFRESH_IN_SECONDS.getKey()));
        Context context = getContext();
        String p10 = C.p("com.braze.managers.banners.storage", (String) this.f25163c.getValue());
        BannersDataStoreProvider$Companion bannersDataStoreProvider$Companion = f25159d;
        return createOrGetDataStore(CollectionsKt.listOf(a2, new C2847c(context, p10, (Mg.r) null, new c(bannersDataStoreProvider$Companion), 12), new C2847c(getContext(), C.p("com.braze.managers.banners.impressions", (String) this.f25163c.getValue()), (Mg.r) null, new d(bannersDataStoreProvider$Companion), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25160e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.banners", (String) this.f25163c.getValue());
    }
}
