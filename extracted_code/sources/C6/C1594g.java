package c6;

import F2.o;
import G2.w;
import O4.L;
import V2.n;
import com.deliveryhero.adtechsdk.data.data_source.DownloadDependenciesResolver;
import com.deliveryhero.adtechsdk.data.data_source.VideoAssetDataSource;
import com.deliveryhero.adtechsdk.di.MediaSourceFactoryProvider;
import com.deliveryhero.adtechsdk.di.VideoMediaModule;
import com.deliveryhero.adtechsdk.di.VideoServices;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApi;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformApiPigeonCodec;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdPlayerPlatformEventHandler;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApi;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKApiPigeonCodec;
import com.deliveryhero.dh_adtech_sdk_flutter.generated.AdtechSDKLoggerApi;
import com.deliveryhero.perseus.PerseusApp;
import com.deliveryhero.perseus.core.config.DefaultPerseusConfigProvider;
import com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProviderImpl;
import com.deliveryhero.perseus.core.session.AppSessionManagerImpl;
import com.deliveryhero.perseus.core.session.ClientIdProviderImpl;
import com.deliveryhero.perseus.data.local.PerseusConfigLocalDataStoreImpl;
import com.deliveryhero.perseus.data.local.PerseusUserLocalDataStoreImpl;
import com.deliveryhero.perseus.data.local.SharedPreferenceToDataStoreBridge;
import com.deliveryhero.perseus.di.CoreModule;
import com.deliveryhero.perseus.di.DataModule;
import com.deliveryhero.perseus.di.DatabaseModule;
import com.deliveryhero.perseus.hits.EventBatcher;
import com.deliveryhero.persistence.cache.MemoryCacheImpl;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import dl.AbstractC3026C;
import java.util.Set;
import kotlin.jvm.functions.Function0;

/* renamed from: c6.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1594g implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23582a;

    public /* synthetic */ C1594g(int i10) {
        this.f23582a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Set mappers_delegate$lambda$0;
        o httpDataSourceFactory_delegate$lambda$0;
        E2.c databaseProvider_delegate$lambda$1;
        w cache_delegate$lambda$2;
        G2.e cacheDataSourceFactory$lambda$3;
        n downloadManager$lambda$5;
        MediaSourceFactoryProvider mediaSourceFactoryProvider_delegate$lambda$6;
        DownloadDependenciesResolver downloadDependenciesResolver_delegate$lambda$7;
        VideoAssetDataSource videoAssetDataSource_delegate$lambda$8;
        AdPlayerPlatformApiPigeonCodec codec_delegate$lambda$0;
        AdPlayerPlatformApiPigeonCodec codec_delegate$lambda$1;
        AdtechSDKApiPigeonCodec codec_delegate$lambda$02;
        AdtechSDKApiPigeonCodec codec_delegate$lambda$3;
        EventBatcher eventBatcher_delegate$lambda$0;
        AbstractC3026C persistenceWorker$lambda$0;
        AbstractC3026C persistenceWorker$lambda$02;
        AbstractC3026C clientIdPersistenceWorker$lambda$0;
        AppSessionManagerImpl appSessionManager_delegate$lambda$0;
        ClientIdProviderImpl clientIdProvider_delegate$lambda$0;
        DeviceInfoProviderImpl deviceInfoProvider_delegate$lambda$0;
        com.google.gson.i gson_delegate$lambda$0;
        PerseusConfigLocalDataStoreImpl perseusConfigLocalDataStore_delegate$lambda$0;
        PerseusUserLocalDataStoreImpl perseusUserLocalDataStore_delegate$lambda$0;
        L workManager_delegate$lambda$0;
        SharedPreferenceToDataStoreBridge unencryptedLocalStorage_delegate$lambda$0;
        MemoryCacheImpl memoryCache_delegate$lambda$0;
        switch (this.f23582a) {
            case 0:
                return com.braze.support.o.c();
            case 1:
                return com.braze.support.w.a();
            case 2:
                return new defpackage.g(5);
            case 3:
                return new defpackage.g(5);
            case 4:
                mappers_delegate$lambda$0 = VideoMediaModule.mappers_delegate$lambda$0();
                return mappers_delegate$lambda$0;
            case 5:
                httpDataSourceFactory_delegate$lambda$0 = VideoServices.httpDataSourceFactory_delegate$lambda$0();
                return httpDataSourceFactory_delegate$lambda$0;
            case 6:
                databaseProvider_delegate$lambda$1 = VideoServices.databaseProvider_delegate$lambda$1();
                return databaseProvider_delegate$lambda$1;
            case 7:
                cache_delegate$lambda$2 = VideoServices.cache_delegate$lambda$2();
                return cache_delegate$lambda$2;
            case 8:
                cacheDataSourceFactory$lambda$3 = VideoServices.cacheDataSourceFactory$lambda$3();
                return cacheDataSourceFactory$lambda$3;
            case 9:
                downloadManager$lambda$5 = VideoServices.downloadManager$lambda$5();
                return downloadManager$lambda$5;
            case 10:
                mediaSourceFactoryProvider_delegate$lambda$6 = VideoServices.mediaSourceFactoryProvider_delegate$lambda$6();
                return mediaSourceFactoryProvider_delegate$lambda$6;
            case 11:
                downloadDependenciesResolver_delegate$lambda$7 = VideoServices.downloadDependenciesResolver_delegate$lambda$7();
                return downloadDependenciesResolver_delegate$lambda$7;
            case 12:
                videoAssetDataSource_delegate$lambda$8 = VideoServices.videoAssetDataSource_delegate$lambda$8();
                return videoAssetDataSource_delegate$lambda$8;
            case 13:
                codec_delegate$lambda$0 = AdPlayerPlatformApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$0;
            case 14:
                codec_delegate$lambda$1 = AdPlayerPlatformEventHandler.codec_delegate$lambda$1();
                return codec_delegate$lambda$1;
            case 15:
                codec_delegate$lambda$02 = AdtechSDKApi.Companion.codec_delegate$lambda$0();
                return codec_delegate$lambda$02;
            case 16:
                codec_delegate$lambda$3 = AdtechSDKLoggerApi.codec_delegate$lambda$3();
                return codec_delegate$lambda$3;
            case 17:
                eventBatcher_delegate$lambda$0 = PerseusApp.eventBatcher_delegate$lambda$0();
                return eventBatcher_delegate$lambda$0;
            case 18:
                persistenceWorker$lambda$0 = DefaultPerseusConfigProvider.persistenceWorker$lambda$0();
                return persistenceWorker$lambda$0;
            case 19:
                persistenceWorker$lambda$02 = PerseusConfigLocalDataStoreImpl.persistenceWorker$lambda$0();
                return persistenceWorker$lambda$02;
            case 20:
                clientIdPersistenceWorker$lambda$0 = PerseusUserLocalDataStoreImpl.clientIdPersistenceWorker$lambda$0();
                return clientIdPersistenceWorker$lambda$0;
            case 21:
                appSessionManager_delegate$lambda$0 = CoreModule.appSessionManager_delegate$lambda$0();
                return appSessionManager_delegate$lambda$0;
            case 22:
                clientIdProvider_delegate$lambda$0 = CoreModule.clientIdProvider_delegate$lambda$0();
                return clientIdProvider_delegate$lambda$0;
            case 23:
                deviceInfoProvider_delegate$lambda$0 = CoreModule.deviceInfoProvider_delegate$lambda$0();
                return deviceInfoProvider_delegate$lambda$0;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                gson_delegate$lambda$0 = CoreModule.gson_delegate$lambda$0();
                return gson_delegate$lambda$0;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                perseusConfigLocalDataStore_delegate$lambda$0 = DataModule.perseusConfigLocalDataStore_delegate$lambda$0();
                return perseusConfigLocalDataStore_delegate$lambda$0;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                perseusUserLocalDataStore_delegate$lambda$0 = DataModule.perseusUserLocalDataStore_delegate$lambda$0();
                return perseusUserLocalDataStore_delegate$lambda$0;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                workManager_delegate$lambda$0 = DataModule.workManager_delegate$lambda$0();
                return workManager_delegate$lambda$0;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                unencryptedLocalStorage_delegate$lambda$0 = DatabaseModule.unencryptedLocalStorage_delegate$lambda$0();
                return unencryptedLocalStorage_delegate$lambda$0;
            default:
                memoryCache_delegate$lambda$0 = DatabaseModule.memoryCache_delegate$lambda$0();
                return memoryCache_delegate$lambda$0;
        }
    }
}
