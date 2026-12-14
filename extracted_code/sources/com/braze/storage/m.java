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
public final class m extends DataStoreProvider {

    /* renamed from: d, reason: collision with root package name */
    public static final ContentCardsDataStoreProvider$Companion f25213d = new ContentCardsDataStoreProvider$Companion(null);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f25214e = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final String f25215a;

    /* renamed from: b, reason: collision with root package name */
    public final String f25216b;

    /* renamed from: c, reason: collision with root package name */
    public final Lazy f25217c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(Context context, String str, String apiKey) {
        super(context);
        Intrinsics.d(context, "context");
        Intrinsics.d(apiKey, "apiKey");
        this.f25215a = str;
        this.f25216b = apiKey;
        this.f25217c = LazyKt.lazy(new C0197x(23, context, this));
    }

    public static final String a(Context context, m mVar) {
        return StringUtils.getCacheFileSuffix(context, mVar.f25215a, mVar.f25216b);
    }

    @Override // com.braze.storage.DataStoreProvider
    public final InterfaceC1445h getDataStore() {
        Context context = getContext();
        String p10 = C.p("com.appboy.storage.content_cards_storage_provider.cards", (String) this.f25217c.getValue());
        ContentCardsDataStoreProvider$Companion contentCardsDataStoreProvider$Companion = f25213d;
        return createOrGetDataStore(CollectionsKt.listOf(new C2847c(context, p10, (Mg.r) null, new k(contentCardsDataStoreProvider$Companion), 12), new C2847c(getContext(), C.p("com.braze.storage.content_cards_storage_provider.metadata", (String) this.f25217c.getValue()), (Mg.r) null, new l(contentCardsDataStoreProvider$Companion), 12)));
    }

    @Override // com.braze.storage.DataStoreProvider
    public final ConcurrentHashMap getDataStoreCache() {
        return f25214e;
    }

    @Override // com.braze.storage.DataStoreProvider
    public final String getDataStoreFileName() {
        return C.p("com.braze.contentcards.", (String) this.f25217c.getValue());
    }
}
