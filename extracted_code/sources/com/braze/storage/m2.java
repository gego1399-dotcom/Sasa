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
public final class m2 extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final SessionStorageDataStoreProvider$Companion f25219d = new SessionStorageDataStoreProvider$Companion(null);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f25220e = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f25221a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25222b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25223c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(Context context, String str, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25221a = str;
        this.f25222b = apiKey;
        this.f25223c = LazyKt.lazy(new C0197x(24, context, this));
    }

    public static final String a(Context context, m2 m2Var) {
        return StringUtils.getCacheFileSuffix(context, m2Var.f25221a, m2Var.f25222b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(CollectionsKt.listOf(e2.k.a(getContext(), C.p("com.appboy.storage.session_storage", (String) this.f25223c.getValue()), kotlin.collections.o.i(DataStoreKey.CURRENT_OPEN_SESSION_ID.getKey())), new C2847c(getContext(), C.p("com.appboy.storage.session_storage", (String) this.f25223c.getValue()), (Mg.r) null, new l2(f25219d), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25220e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.session_storage", (String) this.f25223c.getValue());
    }
}
