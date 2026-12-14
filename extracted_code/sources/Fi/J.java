package Fi;

import com.braze.managers.BrazeGeofenceManager;
import com.braze.storage.BannersDataStoreProvider$Companion;
import com.braze.storage.ContentCardsDataStoreProvider$Companion;
import com.braze.storage.TriggerDataStoreProvider$Companion;
import com.deliveryhero.perseus.PerseusApp;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes4.dex */
public final /* synthetic */ class J implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5190a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f5191b;

    public /* synthetic */ J(int i10, ArrayList arrayList) {
        this.f5190a = i10;
        this.f5191b = arrayList;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String registerGeofences$lambda$37$lambda$33;
        String migrateBannerStorageToJson$lambda$5$lambda$4;
        String migrateContentCardsStorageToJson$lambda$5$lambda$4;
        String migrateTriggersStorageToJson$lambda$6$lambda$5;
        Unit storeEventsForPublishing$lambda$1;
        switch (this.f5190a) {
            case 0:
                ArrayList arrayList = this.f5191b;
                if (arrayList.isEmpty()) {
                    return CollectionsKt.emptyList();
                }
                return arrayList.subList((((CharSequence) CollectionsKt.J(arrayList)).length() != 0 || arrayList.size() <= 1) ? 0 : 1, ((CharSequence) CollectionsKt.V(arrayList)).length() == 0 ? CollectionsKt.O(arrayList) : 1 + CollectionsKt.O(arrayList));
            case 1:
                registerGeofences$lambda$37$lambda$33 = BrazeGeofenceManager.registerGeofences$lambda$37$lambda$33(this.f5191b);
                return registerGeofences$lambda$37$lambda$33;
            case 2:
                return com.braze.managers.j.c(this.f5191b);
            case 3:
                migrateBannerStorageToJson$lambda$5$lambda$4 = BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$5$lambda$4(this.f5191b);
                return migrateBannerStorageToJson$lambda$5$lambda$4;
            case 4:
                migrateContentCardsStorageToJson$lambda$5$lambda$4 = ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$5$lambda$4(this.f5191b);
                return migrateContentCardsStorageToJson$lambda$5$lambda$4;
            case 5:
                migrateTriggersStorageToJson$lambda$6$lambda$5 = TriggerDataStoreProvider$Companion.migrateTriggersStorageToJson$lambda$6$lambda$5(this.f5191b);
                return migrateTriggersStorageToJson$lambda$6$lambda$5;
            case 6:
                storeEventsForPublishing$lambda$1 = PerseusApp.storeEventsForPublishing$lambda$1(this.f5191b);
                return storeEventsForPublishing$lambda$1;
            default:
                return ((Rj.y) this.f5191b.get(0)).b();
        }
    }
}
