package b6;

import com.braze.storage.FeatureFlagsDataStoreProvider$Companion;
import com.braze.storage.PushDeliveryDataStoreProvider$Companion;
import com.braze.storage.PushMaxDataStoreProvider$Companion;
import com.braze.storage.SdkMetadataDataStoreProvider$Companion;
import com.braze.storage.ServerConfigDataStoreProvider$Companion;
import com.braze.storage.SessionStorageDataStoreProvider$Companion;
import com.braze.storage.TriggerDataStoreProvider$Companion;
import com.braze.storage.f1;
import com.braze.storage.j1;
import com.braze.storage.k2;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* renamed from: b6.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1479c implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22854a;

    public /* synthetic */ C1479c(int i10) {
        this.f22854a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String migrateFeatureFlagStorageToJson$lambda$9;
        String migrateFeatureFlagImpressionMapToJson$lambda$10;
        String migrateFeatureFlagImpressionMapToJson$lambda$14$lambda$13;
        String migrateFeatureFlagImpressionMapToJson$lambda$15;
        String migratePushDeliveryEventsToJson$lambda$0;
        String migratePushDeliveryEventsToJson$lambda$5;
        String migratePushMaxStorageToJson$lambda$0;
        String migratePushMaxStorageToJson$lambda$6;
        String migrateMetadataToJson$lambda$0;
        String migrateMetadataToJson$lambda$1;
        String migrateMetadataToJson$lambda$5;
        String migrateBlocklistedLists$lambda$0;
        String migrateBlocklistedLists$lambda$2;
        String migrateBlocklistedLists$lambda$3;
        String migrateBlocklistedLists$lambda$1;
        String migrateSealedSessionsMapToJson$lambda$0;
        String migrateSealedSessionsMapToJson$lambda$5;
        String migrateTriggersReeligibilityToJson$lambda$8;
        String migrateTriggersStorageToJson$lambda$7;
        String migrateTriggersReeligibilityToJson$lambda$9;
        String migrateTriggersReeligibilityToJson$lambda$13$lambda$12;
        String migrateTriggersReeligibilityToJson$lambda$14;
        String migrateTriggersStorageToJson$lambda$0;
        String migrateTriggersStorageToJson$lambda$1;
        switch (this.f22854a) {
            case 0:
                migrateFeatureFlagStorageToJson$lambda$9 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$9();
                return migrateFeatureFlagStorageToJson$lambda$9;
            case 1:
                migrateFeatureFlagImpressionMapToJson$lambda$10 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$10();
                return migrateFeatureFlagImpressionMapToJson$lambda$10;
            case 2:
                migrateFeatureFlagImpressionMapToJson$lambda$14$lambda$13 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$14$lambda$13();
                return migrateFeatureFlagImpressionMapToJson$lambda$14$lambda$13;
            case 3:
                migrateFeatureFlagImpressionMapToJson$lambda$15 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$15();
                return migrateFeatureFlagImpressionMapToJson$lambda$15;
            case 4:
                migratePushDeliveryEventsToJson$lambda$0 = PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$0();
                return migratePushDeliveryEventsToJson$lambda$0;
            case 5:
                migratePushDeliveryEventsToJson$lambda$5 = PushDeliveryDataStoreProvider$Companion.migratePushDeliveryEventsToJson$lambda$5();
                return migratePushDeliveryEventsToJson$lambda$5;
            case 6:
                migratePushMaxStorageToJson$lambda$0 = PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$0();
                return migratePushMaxStorageToJson$lambda$0;
            case 7:
                migratePushMaxStorageToJson$lambda$6 = PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$6();
                return migratePushMaxStorageToJson$lambda$6;
            case 8:
                migrateMetadataToJson$lambda$0 = SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$0();
                return migrateMetadataToJson$lambda$0;
            case 9:
                migrateMetadataToJson$lambda$1 = SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$1();
                return migrateMetadataToJson$lambda$1;
            case 10:
                migrateMetadataToJson$lambda$5 = SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$5();
                return migrateMetadataToJson$lambda$5;
            case 11:
                migrateBlocklistedLists$lambda$0 = ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$0();
                return migrateBlocklistedLists$lambda$0;
            case 12:
                migrateBlocklistedLists$lambda$2 = ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$2();
                return migrateBlocklistedLists$lambda$2;
            case 13:
                migrateBlocklistedLists$lambda$3 = ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$3();
                return migrateBlocklistedLists$lambda$3;
            case 14:
                migrateBlocklistedLists$lambda$1 = ServerConfigDataStoreProvider$Companion.migrateBlocklistedLists$lambda$1();
                return migrateBlocklistedLists$lambda$1;
            case 15:
                migrateSealedSessionsMapToJson$lambda$0 = SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$0();
                return migrateSealedSessionsMapToJson$lambda$0;
            case 16:
                migrateSealedSessionsMapToJson$lambda$5 = SessionStorageDataStoreProvider$Companion.migrateSealedSessionsMapToJson$lambda$5();
                return migrateSealedSessionsMapToJson$lambda$5;
            case 17:
                migrateTriggersReeligibilityToJson$lambda$8 = TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$8();
                return migrateTriggersReeligibilityToJson$lambda$8;
            case 18:
                migrateTriggersStorageToJson$lambda$7 = TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$7();
                return migrateTriggersStorageToJson$lambda$7;
            case 19:
                migrateTriggersReeligibilityToJson$lambda$9 = TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$9();
                return migrateTriggersReeligibilityToJson$lambda$9;
            case 20:
                migrateTriggersReeligibilityToJson$lambda$13$lambda$12 = TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$13$lambda$12();
                return migrateTriggersReeligibilityToJson$lambda$13$lambda$12;
            case 21:
                migrateTriggersReeligibilityToJson$lambda$14 = TriggerDataStoreProvider$Companion.migrateTriggersReeligibilityToJson$lambda$14();
                return migrateTriggersReeligibilityToJson$lambda$14;
            case 22:
                migrateTriggersStorageToJson$lambda$0 = TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$0();
                return migrateTriggersStorageToJson$lambda$0;
            case 23:
                migrateTriggersStorageToJson$lambda$1 = TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$1();
                return migrateTriggersStorageToJson$lambda$1;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return f1.d();
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return j1.a();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return j1.b();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return j1.c();
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return k2.Q();
            default:
                return com.braze.storage.p.b();
        }
    }
}
