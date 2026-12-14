package com.braze.storage;

import d2.C2849e;
import f2.AbstractC3257g;
import kotlin.jvm.internal.C4079a;

/* loaded from: classes3.dex */
public final /* synthetic */ class g2 extends C4079a implements Kj.n {
    public g2(SdkMetadataDataStoreProvider$Companion sdkMetadataDataStoreProvider$Companion) {
        super(3, 4, SdkMetadataDataStoreProvider$Companion.class, sdkMetadataDataStoreProvider$Companion, "migrateMetadataToJson", "migrateMetadataToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;");
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((SdkMetadataDataStoreProvider$Companion) this.receiver).migrateMetadataToJson((C2849e) obj, (AbstractC3257g) obj2);
    }
}
