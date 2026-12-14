package com.braze.storage;

import d2.C2849e;
import f2.AbstractC3257g;
import kotlin.jvm.internal.C4079a;

/* loaded from: classes.dex */
public final /* synthetic */ class w1 extends C4079a implements Kj.n {
    public w1(PushMaxDataStoreProvider$Companion pushMaxDataStoreProvider$Companion) {
        super(3, 4, PushMaxDataStoreProvider$Companion.class, pushMaxDataStoreProvider$Companion, "migratePushMaxStorageToJson", "migratePushMaxStorageToJson(Landroidx/datastore/migrations/SharedPreferencesView;Landroidx/datastore/preferences/core/Preferences;)Landroidx/datastore/preferences/core/Preferences;");
    }

    @Override // Kj.n
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return ((PushMaxDataStoreProvider$Companion) this.receiver).migratePushMaxStorageToJson((C2849e) obj, (AbstractC3257g) obj2);
    }
}
