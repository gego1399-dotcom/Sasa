package a0;

import A0.C0064h;
import G0.C0396e;
import G0.C0397f;
import android.content.Context;
import androidx.compose.ui.graphics.painter.BitmapPainter;
import com.braze.storage.BannersDataStoreProvider$Companion;
import com.braze.storage.ContentCardsDataStoreProvider$Companion;
import com.braze.storage.DataStoreProvider;
import com.braze.storage.FeatureFlagsDataStoreProvider$Companion;
import com.checkout.components.kmp.rememberme.shared.CheckoutKMPRememberMe;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import d9.C2876h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.compose.resources.AndroidContextProvider;

/* renamed from: a0.G, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1053G implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19438a;

    public /* synthetic */ C1053G(int i10) {
        this.f19438a = i10;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        U8.d createHintUseCase_delegate$lambda$0;
        Function1 clickHandler_delegate$lambda$1;
        c9.c designTokens_delegate$lambda$2;
        C2876h resourceProvider_delegate$lambda$3;
        String migrateBannerStorageToJson$lambda$0;
        String migrateBannerStorageToJson$lambda$6;
        String migrateBannerImpressionMapToJson$lambda$7;
        String migrateBannerImpressionMapToJson$lambda$11$lambda$10;
        String migrateBannerImpressionMapToJson$lambda$12;
        String migrateContentCardsStorageToJson$lambda$0;
        String migrateContentCardsStorageToJson$lambda$6;
        String migrateContentCardsMetadataToJson$lambda$7;
        String migrateContentCardsMetadataToJson$lambda$8;
        String migrateContentCardsMetadataToJson$lambda$9;
        String shutdownAllDataStores$lambda$7$lambda$6;
        String migrateFeatureFlagStorageToJson$lambda$0;
        String migrateFeatureFlagStorageToJson$lambda$8$lambda$7;
        switch (this.f19438a) {
            case 0:
                h0.C c2 = AbstractC1054H.f19439a;
                return null;
            case 1:
                return d0.f19536b;
            case 2:
                createHintUseCase_delegate$lambda$0 = CheckoutKMPRememberMe.createHintUseCase_delegate$lambda$0();
                return createHintUseCase_delegate$lambda$0;
            case 3:
                clickHandler_delegate$lambda$1 = CheckoutKMPRememberMe.clickHandler_delegate$lambda$1();
                return clickHandler_delegate$lambda$1;
            case 4:
                designTokens_delegate$lambda$2 = CheckoutKMPRememberMe.designTokens_delegate$lambda$2();
                return designTokens_delegate$lambda$2;
            case 5:
                resourceProvider_delegate$lambda$3 = CheckoutKMPRememberMe.resourceProvider_delegate$lambda$3();
                return resourceProvider_delegate$lambda$3;
            case 6:
                return new defpackage.g(3);
            case 7:
                return (C0064h) am.h.f20136a.getValue();
            case 8:
                return A0.M.f(1, 1, 0, 28);
            case 9:
                float f6 = 1;
                return new C0396e("emptyImageVector", f6, f6, 1.0f, 1.0f, 0L, 0, false, 224).e();
            case 10:
                return new BitmapPainter((C0064h) am.h.f20136a.getValue());
            case 11:
                return (F0.a) am.h.f20138c.getValue();
            case 12:
                return (C0397f) am.h.f20137b.getValue();
            case 13:
                return am.q.f20149a;
            case 14:
                return am.s.f20155a;
            case 15:
                Context context = AndroidContextProvider.f53661a;
                if (context != null) {
                    return context.getAssets();
                }
                throw new IllegalStateException("Android context is not initialized. If it happens in the Preview mode then call PreviewContextConfigurationEffect() function.");
            case 16:
                return "";
            case 17:
                migrateBannerStorageToJson$lambda$0 = BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$0();
                return migrateBannerStorageToJson$lambda$0;
            case 18:
                migrateBannerStorageToJson$lambda$6 = BannersDataStoreProvider$Companion.migrateBannerStorageToJson$lambda$6();
                return migrateBannerStorageToJson$lambda$6;
            case 19:
                migrateBannerImpressionMapToJson$lambda$7 = BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$7();
                return migrateBannerImpressionMapToJson$lambda$7;
            case 20:
                migrateBannerImpressionMapToJson$lambda$11$lambda$10 = BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$11$lambda$10();
                return migrateBannerImpressionMapToJson$lambda$11$lambda$10;
            case 21:
                migrateBannerImpressionMapToJson$lambda$12 = BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$12();
                return migrateBannerImpressionMapToJson$lambda$12;
            case 22:
                migrateContentCardsStorageToJson$lambda$0 = ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$0();
                return migrateContentCardsStorageToJson$lambda$0;
            case 23:
                migrateContentCardsStorageToJson$lambda$6 = ContentCardsDataStoreProvider$Companion.migrateContentCardsStorageToJson$lambda$6();
                return migrateContentCardsStorageToJson$lambda$6;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                migrateContentCardsMetadataToJson$lambda$7 = ContentCardsDataStoreProvider$Companion.migrateContentCardsMetadataToJson$lambda$7();
                return migrateContentCardsMetadataToJson$lambda$7;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                migrateContentCardsMetadataToJson$lambda$8 = ContentCardsDataStoreProvider$Companion.migrateContentCardsMetadataToJson$lambda$8();
                return migrateContentCardsMetadataToJson$lambda$8;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                migrateContentCardsMetadataToJson$lambda$9 = ContentCardsDataStoreProvider$Companion.migrateContentCardsMetadataToJson$lambda$9();
                return migrateContentCardsMetadataToJson$lambda$9;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                shutdownAllDataStores$lambda$7$lambda$6 = DataStoreProvider.Companion.shutdownAllDataStores$lambda$7$lambda$6();
                return shutdownAllDataStores$lambda$7$lambda$6;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                migrateFeatureFlagStorageToJson$lambda$0 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$0();
                return migrateFeatureFlagStorageToJson$lambda$0;
            default:
                migrateFeatureFlagStorageToJson$lambda$8$lambda$7 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagStorageToJson$lambda$8$lambda$7();
                return migrateFeatureFlagStorageToJson$lambda$8$lambda$7;
        }
    }
}
