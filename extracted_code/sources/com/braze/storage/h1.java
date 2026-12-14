package com.braze.storage;

import d2.C2849e;
import f2.AbstractC3257g;
import kotlin.jvm.internal.C4079a;

/* loaded from: classes.dex */
public final /* synthetic */ class h1 extends C4079a implements Kj.n {
    public h1(FeatureFlagsDataStoreProvider$Companion featureFlagsDataStoreProvider$Companion) {
        super(3, 4, FeatureFlagsDataStoreProvider$Companion.class, featureFlagsDataStoreProvider$Companion, "migrateFeatureFlagImpressionMapToJson", "migrateFeatureFlagImpressionMapToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;");
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((FeatureFlagsDataStoreProvider$Companion) this.receiver).migrateFeatureFlagImpressionMapToJson((C2849e) obj, (AbstractC3257g) obj2);
    }
}
