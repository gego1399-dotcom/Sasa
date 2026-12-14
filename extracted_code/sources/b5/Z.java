package B5;

import com.braze.BrazeUser;
import com.braze.configuration.BrazeConfigurationProvider;
import com.braze.enums.Gender;
import com.braze.images.DefaultBrazeImageLoader;
import com.braze.k0;
import com.braze.managers.g0;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class Z implements Function0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1542a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f1543b;

    public /* synthetic */ Z(String str, int i10) {
        this.f1542a = i10;
        this.f1543b = str;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String removeFromSubscriptionGroup$lambda$32;
        String lineId$lambda$41$lambda$40;
        String lineId$lambda$42;
        String customAttributeArray$lambda$55;
        String email$lambda$15$lambda$14;
        String email$lambda$16;
        String _get_applicationIconResourceId_$lambda$12;
        String gender$lambda$1;
        String putBitmapIntoCache$lambda$21;
        String putBitmapIntoCache$lambda$23$lambda$22;
        String bitmapFromDiskCache$lambda$19$lambda$17;
        String bitmapFromDiskCache$lambda$19$lambda$18;
        String renderUrlIntoView$lambda$2;
        String bitmapFromUrl$lambda$11;
        String bitmapFromCache$lambda$15$lambda$14;
        String bitmapFromCache$lambda$16;
        String putBitmapIntoCache$lambda$20;
        switch (this.f1542a) {
            case 0:
                removeFromSubscriptionGroup$lambda$32 = BrazeUser.removeFromSubscriptionGroup$lambda$32(this.f1543b);
                return removeFromSubscriptionGroup$lambda$32;
            case 1:
                lineId$lambda$41$lambda$40 = BrazeUser.setLineId$lambda$41$lambda$40(this.f1543b);
                return lineId$lambda$41$lambda$40;
            case 2:
                lineId$lambda$42 = BrazeUser.setLineId$lambda$42(this.f1543b);
                return lineId$lambda$42;
            case 3:
                customAttributeArray$lambda$55 = BrazeUser.setCustomAttributeArray$lambda$55(this.f1543b);
                return customAttributeArray$lambda$55;
            case 4:
                email$lambda$15$lambda$14 = BrazeUser.setEmail$lambda$15$lambda$14(this.f1543b);
                return email$lambda$15$lambda$14;
            case 5:
                email$lambda$16 = BrazeUser.setEmail$lambda$16(this.f1543b);
                return email$lambda$16;
            case 6:
                return com.braze.h.a(this.f1543b);
            case 7:
                return k0.a(this.f1543b);
            case 8:
                return com.braze.communication.dust.h.a(this.f1543b);
            case 9:
                return com.braze.communication.dust.i.a(this.f1543b);
            case 10:
                return com.braze.communication.dust.i.b(this.f1543b);
            case 11:
                return com.braze.communication.dust.i.c(this.f1543b);
            case 12:
                return com.braze.communication.dust.i.d(this.f1543b);
            case 13:
                _get_applicationIconResourceId_$lambda$12 = BrazeConfigurationProvider._get_applicationIconResourceId_$lambda$12(this.f1543b);
                return _get_applicationIconResourceId_$lambda$12;
            case 14:
                return com.braze.configuration.e.c(this.f1543b);
            case 15:
                gender$lambda$1 = Gender.Companion.getGender$lambda$1(this.f1543b);
                return gender$lambda$1;
            case 16:
                putBitmapIntoCache$lambda$21 = DefaultBrazeImageLoader.putBitmapIntoCache$lambda$21(this.f1543b);
                return putBitmapIntoCache$lambda$21;
            case 17:
                putBitmapIntoCache$lambda$23$lambda$22 = DefaultBrazeImageLoader.putBitmapIntoCache$lambda$23$lambda$22(this.f1543b);
                return putBitmapIntoCache$lambda$23$lambda$22;
            case 18:
                bitmapFromDiskCache$lambda$19$lambda$17 = DefaultBrazeImageLoader.getBitmapFromDiskCache$lambda$19$lambda$17(this.f1543b);
                return bitmapFromDiskCache$lambda$19$lambda$17;
            case 19:
                bitmapFromDiskCache$lambda$19$lambda$18 = DefaultBrazeImageLoader.getBitmapFromDiskCache$lambda$19$lambda$18(this.f1543b);
                return bitmapFromDiskCache$lambda$19$lambda$18;
            case 20:
                renderUrlIntoView$lambda$2 = DefaultBrazeImageLoader.renderUrlIntoView$lambda$2(this.f1543b);
                return renderUrlIntoView$lambda$2;
            case 21:
                bitmapFromUrl$lambda$11 = DefaultBrazeImageLoader.getBitmapFromUrl$lambda$11(this.f1543b);
                return bitmapFromUrl$lambda$11;
            case 22:
                bitmapFromCache$lambda$15$lambda$14 = DefaultBrazeImageLoader.getBitmapFromCache$lambda$15$lambda$14(this.f1543b);
                return bitmapFromCache$lambda$15$lambda$14;
            case 23:
                bitmapFromCache$lambda$16 = DefaultBrazeImageLoader.getBitmapFromCache$lambda$16(this.f1543b);
                return bitmapFromCache$lambda$16;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                putBitmapIntoCache$lambda$20 = DefaultBrazeImageLoader.putBitmapIntoCache$lambda$20(this.f1543b);
                return putBitmapIntoCache$lambda$20;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return com.braze.images.g.a(this.f1543b);
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return com.braze.managers.g.a(this.f1543b);
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return g0.a(this.f1543b);
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return com.braze.managers.j.b(this.f1543b);
            default:
                return com.braze.managers.j.c(this.f1543b);
        }
    }
}
