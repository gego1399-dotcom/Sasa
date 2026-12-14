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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class v2 extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final TriggerDataStoreProvider$Companion f25289d = new TriggerDataStoreProvider$Companion(null);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f25290e = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f25291a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25292b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25293c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(Context context, String str, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25291a = str;
        this.f25292b = apiKey;
        this.f25293c = LazyKt.lazy(new C0197x(27, context, this));
    }

    public static final String a(Context context, v2 v2Var) {
        return StringUtils.getCacheFileSuffix(context, v2Var.f25291a, v2Var.f25292b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        Context context = getContext();
        String p10 = C.p("com.appboy.storage.triggers.actions", (String) this.f25293c.getValue());
        TriggerDataStoreProvider$Companion triggerDataStoreProvider$Companion = f25289d;
        return createOrGetDataStore(CollectionsKt.listOf(new C2847c(context, p10, (Mg.r) null, new t2(triggerDataStoreProvider$Companion), 12), new C2847c(getContext(), C.p("com.appboy.storage.triggers.re_eligibility", (String) this.f25293c.getValue()), (Mg.r) null, new u2(triggerDataStoreProvider$Companion), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25290e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.triggers.", (String) this.f25293c.getValue());
    }
}
