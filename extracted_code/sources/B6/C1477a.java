package b6;

import com.braze.storage.BannersDataStoreProvider$Companion;
import com.braze.storage.FeatureFlagsDataStoreProvider$Companion;
import kotlin.jvm.functions.Function0;

/* renamed from: b6.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1477a implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22848a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Boolean f22849b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f22850c;

    public /* synthetic */ C1477a(Boolean bool, String str, int i10) {
        this.f22848a = i10;
        this.f22849b = bool;
        this.f22850c = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String migrateBannerImpressionMapToJson$lambda$9$lambda$8;
        String migrateFeatureFlagImpressionMapToJson$lambda$12$lambda$11;
        switch (this.f22848a) {
            case 0:
                migrateBannerImpressionMapToJson$lambda$9$lambda$8 = BannersDataStoreProvider$Companion.migrateBannerImpressionMapToJson$lambda$9$lambda$8(this.f22849b, this.f22850c);
                return migrateBannerImpressionMapToJson$lambda$9$lambda$8;
            default:
                migrateFeatureFlagImpressionMapToJson$lambda$12$lambda$11 = FeatureFlagsDataStoreProvider$Companion.migrateFeatureFlagImpressionMapToJson$lambda$12$lambda$11(this.f22849b, this.f22850c);
                return migrateFeatureFlagImpressionMapToJson$lambda$12$lambda$11;
        }
    }
}
