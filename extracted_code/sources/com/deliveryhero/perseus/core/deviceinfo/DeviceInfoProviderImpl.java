package com.deliveryhero.perseus.core.deviceinfo;

import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import com.huawei.hms.flutter.map.constants.Param;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/deliveryhero/perseus/core/deviceinfo/DeviceInfoProviderImpl;", "Lcom/deliveryhero/perseus/core/deviceinfo/DeviceInfoProvider;", "<init>", "()V", "deviceInfo", "", "getDeviceInfo", "()Ljava/lang/String;", "operatingSystemVersion", "getOperatingSystemVersion", "screenResolution", "getScreenResolution", "marketingName", "getMarketingName", "deviceModel", "getDeviceModel", "deviceBrand", "getDeviceBrand", "deviceLanguage", "getDeviceLanguage", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class DeviceInfoProviderImpl implements DeviceInfoProvider {
    @Override // com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProvider
    public String getDeviceBrand() {
        String MANUFACTURER = Build.MANUFACTURER;
        Intrinsics.c(MANUFACTURER, "MANUFACTURER");
        return MANUFACTURER;
    }

    @Override // com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProvider
    public String getDeviceInfo() {
        return CollectionsKt.T(CollectionsKt.listOf(Build.BRAND, Build.DEVICE, Build.MODEL), " ", null, null, null, 62);
    }

    @Override // com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProvider
    public String getDeviceLanguage() {
        String languageTag = Locale.getDefault().toLanguageTag();
        Intrinsics.c(languageTag, "toLanguageTag(...)");
        return languageTag;
    }

    @Override // com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProvider
    public String getDeviceModel() {
        String MODEL = Build.MODEL;
        Intrinsics.c(MODEL, "MODEL");
        return MODEL;
    }

    @Override // com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProvider
    public String getMarketingName() {
        String DEVICE = Build.DEVICE;
        Intrinsics.c(DEVICE, "DEVICE");
        return DEVICE;
    }

    @Override // com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProvider
    public String getOperatingSystemVersion() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.c(RELEASE, "RELEASE");
        return RELEASE;
    }

    @Override // com.deliveryhero.perseus.core.deviceinfo.DeviceInfoProvider
    public String getScreenResolution() {
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        return displayMetrics.heightPixels + Param.f34045X + displayMetrics.widthPixels;
    }
}
