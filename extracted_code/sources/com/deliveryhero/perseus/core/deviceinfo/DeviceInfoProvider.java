package com.deliveryhero.perseus.core.deviceinfo;

import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b`\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005R\u0012\u0010\b\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\u0005R\u0012\u0010\n\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u0012\u0010\u000e\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0005R\u0012\u0010\u0010\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0005¨\u0006\u0012À\u0006\u0003"}, d2 = {"Lcom/deliveryhero/perseus/core/deviceinfo/DeviceInfoProvider;", "", "deviceInfo", "", "getDeviceInfo", "()Ljava/lang/String;", "operatingSystemVersion", "getOperatingSystemVersion", "screenResolution", "getScreenResolution", "marketingName", "getMarketingName", "deviceModel", "getDeviceModel", "deviceBrand", "getDeviceBrand", "deviceLanguage", "getDeviceLanguage", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public interface DeviceInfoProvider {
    String getDeviceBrand();

    String getDeviceInfo();

    String getDeviceLanguage();

    String getDeviceModel();

    String getMarketingName();

    String getOperatingSystemVersion();

    String getScreenResolution();
}
