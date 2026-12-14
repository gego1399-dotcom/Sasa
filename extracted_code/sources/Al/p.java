package al;

import com.braze.storage.BannersDataStoreProvider$Companion;
import com.braze.storage.ContentCardsDataStoreProvider$Companion;
import com.braze.storage.PushMaxDataStoreProvider$Companion;
import com.braze.storage.SdkMetadataDataStoreProvider$Companion;
import com.braze.storage.z0;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public final /* synthetic */ class p implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20088a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20089b;

    public /* synthetic */ p(int i10, Object obj) {
        this.f20088a = i10;
        this.f20089b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object, java.util.Set] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String migrateBannerStorageToJson$lambda$3$lambda$2;
        String migrateContentCardsStorageToJson$lambda$3$lambda$2;
        String migratePushMaxStorageToJson$lambda$3$lambda$2;
        String migrateMetadataToJson$lambda$2;
        switch (this.f20088a) {
            case 0:
                return this.f20089b;
            case 1:
                migrateBannerStorageToJson$lambda$3$lambda$2 = BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$3$lambda$2(this.f20089b);
                return migrateBannerStorageToJson$lambda$3$lambda$2;
            case 2:
                migrateContentCardsStorageToJson$lambda$3$lambda$2 = ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$3$lambda$2(this.f20089b);
                return migrateContentCardsStorageToJson$lambda$3$lambda$2;
            case 3:
                migratePushMaxStorageToJson$lambda$3$lambda$2 = PushMaxDataStoreProvider$Companion.migratePushMaxStorageToJson$lambda$3$lambda$2(this.f20089b);
                return migratePushMaxStorageToJson$lambda$3$lambda$2;
            case 4:
                migrateMetadataToJson$lambda$2 = SdkMetadataDataStoreProvider$Companion.migrateMetadataToJson$lambda$2(this.f20089b);
                return migrateMetadataToJson$lambda$2;
            default:
                return z0.a(this.f20089b);
        }
    }
}
