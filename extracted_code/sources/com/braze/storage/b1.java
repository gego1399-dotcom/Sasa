package com.braze.storage;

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
public final class b1 extends DataStoreProvider {

    /* renamed from: b, reason: collision with root package name */
    public static final z0 f25139b = new z0();

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f25140c = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final Lazy f25141a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(Context context, String str, String str2) {
        super(context);
        Intrinsics.d(context, "context");
        this.f25141a = LazyKt.lazy(new D5.b(context, str, str2, 5));
    }

    public static final String a(Context context, String str, String str2) {
        return StringUtils.getCacheFileSuffix(context, str, str2);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(kotlin.collections.o.h(new C2847c(getContext(), C.p("com.appboy.storage.appboy_event_storage", (String) this.f25141a.getValue()), (Mg.r) null, new a1(), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25140c;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.events", (String) this.f25141a.getValue());
    }
}
