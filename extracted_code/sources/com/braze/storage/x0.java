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
public final class x0 extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f25309d;

    /* renamed from: a, reason: collision with root package name */
    public final String f25310a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25311b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25312c;

    static {
        new DustDataStoreProvider$Companion(null);
        f25309d = new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Context context, String str, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25310a = str;
        this.f25311b = apiKey;
        this.f25312c = LazyKt.lazy(new C0197x(28, context, this));
    }

    public static final String a(Context context, x0 x0Var) {
        return StringUtils.getCacheFileSuffix(context, x0Var.f25310a, x0Var.f25311b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(kotlin.collections.o.h(e2.k.a(getContext(), C.p("com.braze.managers.dust.metadata", (String) this.f25312c.getValue()), kotlin.collections.o.i(DataStoreKey.MITE_KEY.getKey()))));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25309d;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.dust", (String) this.f25312c.getValue());
    }
}
