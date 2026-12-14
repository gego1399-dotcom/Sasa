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
public final class t1 extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final r1 f25273d = new r1();

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f25274e = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f25275a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25276b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25277c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(Context context, String str, String str2) {
        super(context);
        Intrinsics.d(context, "context");
        this.f25275a = str;
        this.f25276b = str2;
        this.f25277c = LazyKt.lazy(new C0197x(26, context, this));
    }

    public static final String a(Context context, t1 t1Var) {
        return StringUtils.getCacheFileSuffix(context, t1Var.f25275a, t1Var.f25276b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        return createOrGetDataStore(kotlin.collections.o.h(new C2847c(getContext(), C.p("com.braze.storage.push_identifier_storage", (String) this.f25277c.getValue()), (Mg.r) null, new s1(), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25274e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.push_identifier", (String) this.f25277c.getValue());
    }
}
