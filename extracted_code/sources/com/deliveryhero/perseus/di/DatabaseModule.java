package com.deliveryhero.perseus.di;

import Rd.A0;
import androidx.room.A;
import c6.C1594g;
import com.deliveryhero.perseus.data.local.LocalStorage;
import com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge;
import com.deliveryhero.perseus.data.local.db.TrackingDatabase;
import com.deliveryhero.perseus.data.local.db.migration.AddAppBuildVersionMigration;
import com.deliveryhero.perseus.data.local.db.migration.AddCompositeIndex;
import com.deliveryhero.perseus.data.local.db.migration.AddContextualInformationColumnsMigration;
import com.deliveryhero.perseus.data.local.db.migration.AddEnhancedEcommerceObjectsMigration;
import com.deliveryhero.perseus.data.local.db.migration.AddEventActionForLoggingMigration;
import com.deliveryhero.perseus.data.local.db.migration.AddFirebaseInstanceIdMigration;
import com.deliveryhero.perseus.data.local.db.migration.AddHitNumberToHitEventMigration;
import com.deliveryhero.perseus.data.local.db.migration.AddHitsInOneTable;
import com.deliveryhero.perseus.data.local.db.migration.AddIdToHitEventTimestampMigration;
import com.deliveryhero.perseus.data.local.db.migration.AddIsDebugMigration;
import com.deliveryhero.perseus.data.local.db.migration.AddPriorityMigration;
import com.deliveryhero.perseus.data.local.db.migration.AddRechargeToMigration;
import com.deliveryhero.perseus.data.local.db.migration.AlterAnalyticsColumnNotRequiredMigration;
import com.deliveryhero.persistence.cache.MemoryCache;
import com.deliveryhero.persistence.cache.MemoryCacheImpl;
import f2.AbstractC3257g;
import f2.C3255e;
import java.util.Calendar;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R+\u0010\u0018\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0012\u0012\u0004\u0012\u00020\u00130\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/deliveryhero/perseus/di/DatabaseModule;", "", "<init>", "()V", "Ljava/util/Calendar;", "clock", "()Ljava/util/Calendar;", "", "PERSEUS_SDK_PREFERENCES", "Ljava/lang/String;", "Lcom/deliveryhero/perseus/data/local/db/TrackingDatabase;", "trackingDatabase", "Lcom/deliveryhero/perseus/data/local/db/TrackingDatabase;", "getTrackingDatabase", "()Lcom/deliveryhero/perseus/data/local/db/TrackingDatabase;", "setTrackingDatabase", "(Lcom/deliveryhero/perseus/data/local/db/TrackingDatabase;)V", "Lcom/deliveryhero/perseus/data/local/LocalStorage;", "Lf2/e;", "Lf2/g;", "unencryptedLocalStorage$delegate", "Lkotlin/Lazy;", "getUnencryptedLocalStorage", "()Lcom/deliveryhero/perseus/data/local/LocalStorage;", "unencryptedLocalStorage", "Lcom/deliveryhero/persistence/cache/MemoryCache;", "memoryCache$delegate", "getMemoryCache", "()Lcom/deliveryhero/persistence/cache/MemoryCache;", "memoryCache", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DatabaseModule {
    public static final DatabaseModule INSTANCE = new DatabaseModule();
    private static final String PERSEUS_SDK_PREFERENCES = "perseus-sdk-pref";

    /* renamed from: memoryCache$delegate, reason: from kotlin metadata */
    private static final Lazy memoryCache;
    private static TrackingDatabase trackingDatabase;

    /* renamed from: unencryptedLocalStorage$delegate, reason: from kotlin metadata */
    private static final Lazy unencryptedLocalStorage;

    static {
        A q5 = A0.q(PerseusAppComponent.INSTANCE.getApplicationContext(), "pandora.db.perseus", TrackingDatabase.class);
        q5.f22362p = false;
        q5.f22363q = true;
        q5.a(new AddHitNumberToHitEventMigration(), new AddContextualInformationColumnsMigration(), new AddIdToHitEventTimestampMigration(), new AddHitsInOneTable(), new AddEnhancedEcommerceObjectsMigration(), new AddIsDebugMigration(), new AddEventActionForLoggingMigration(), new AlterAnalyticsColumnNotRequiredMigration(), new AddAppBuildVersionMigration(), new AddRechargeToMigration(), new AddFirebaseInstanceIdMigration(), new AddPriorityMigration(), new AddCompositeIndex());
        trackingDatabase = (TrackingDatabase) q5.b();
        unencryptedLocalStorage = LazyKt.lazy(new C1594g(28));
        memoryCache = LazyKt.lazy(new C1594g(29));
    }

    private DatabaseModule() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MemoryCacheImpl memoryCache_delegate$lambda$0() {
        return new MemoryCacheImpl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferenceToDataStoreBridge unencryptedLocalStorage_delegate$lambda$0() {
        return new SharedPreferenceToDataStoreBridge(PerseusAppComponent.INSTANCE.getApplicationContext(), PERSEUS_SDK_PREFERENCES);
    }

    public final Calendar clock() {
        Calendar calendar = Calendar.getInstance();
        Intrinsics.c(calendar, "getInstance(...)");
        return calendar;
    }

    public final MemoryCache getMemoryCache() {
        return (MemoryCache) memoryCache.getValue();
    }

    public final TrackingDatabase getTrackingDatabase() {
        return trackingDatabase;
    }

    public final LocalStorage<C3255e, AbstractC3257g> getUnencryptedLocalStorage() {
        return (LocalStorage) unencryptedLocalStorage.getValue();
    }

    public final void setTrackingDatabase(TrackingDatabase trackingDatabase2) {
        Intrinsics.d(trackingDatabase2, "<set-?>");
        trackingDatabase = trackingDatabase2;
    }
}
