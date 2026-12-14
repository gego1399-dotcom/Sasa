package com.braze.storage;

import d2.C2849e;
import f2.AbstractC3257g;
import kotlin.jvm.internal.C4079a;

/* loaded from: classes.dex */
public final /* synthetic */ class d extends C4079a implements Kj.n {
    public d(BannersDataStoreProvider$Companion bannersDataStoreProvider$Companion) {
        super(3, 4, BannersDataStoreProvider$Companion.class, bannersDataStoreProvider$Companion, "migrateBannerImpressionMapToJson", "migrateBannerImpressionMapToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;");
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((BannersDataStoreProvider$Companion) this.receiver).migrateBannerImpressionMapToJson((C2849e) obj, (AbstractC3257g) obj2);
    }
}
