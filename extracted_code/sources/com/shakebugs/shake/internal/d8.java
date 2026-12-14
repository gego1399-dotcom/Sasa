package com.shakebugs.shake.internal;

import com.shakebugs.shake.ShakeInfo;
import com.shakebugs.shake.internal.domain.models.ShakeReport;
import com.shakebugs.shake.internal.domain.models.deviceinfo.DeviceInfo;
import com.shakebugs.shake.report.ReportType;
import com.shakebugs.shake.report.ShakeReportData;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public class d8 {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2803w1 f40405a;

    /* renamed from: b, reason: collision with root package name */
    private final ShakeInfo f40406b;

    /* renamed from: c, reason: collision with root package name */
    private final DeviceInfo f40407c;

    /* renamed from: d, reason: collision with root package name */
    private final C2801w f40408d;

    /* renamed from: e, reason: collision with root package name */
    private final C2732e f40409e;

    /* renamed from: f, reason: collision with root package name */
    private final y6 f40410f;

    /* renamed from: g, reason: collision with root package name */
    private final e8 f40411g;

    /* renamed from: h, reason: collision with root package name */
    private final ia f40412h;

    /* renamed from: i, reason: collision with root package name */
    private ReportType f40413i;

    /* renamed from: j, reason: collision with root package name */
    private String f40414j;

    /* renamed from: k, reason: collision with root package name */
    private List f40415k;

    /* renamed from: l, reason: collision with root package name */
    private ShakeReportData f40416l;

    public d8(InterfaceC2803w1 interfaceC2803w1, ShakeInfo shakeInfo, DeviceInfo deviceInfo, C2801w c2801w, C2732e c2732e, y6 y6Var, e8 e8Var, ia iaVar) {
        this.f40405a = interfaceC2803w1;
        this.f40406b = shakeInfo;
        this.f40407c = deviceInfo;
        this.f40408d = c2801w;
        this.f40409e = c2732e;
        this.f40410f = y6Var;
        this.f40411g = e8Var;
        this.f40412h = iaVar;
    }

    public d8 a(ReportType reportType) {
        this.f40413i = reportType;
        return this;
    }

    public d8 a(List list) {
        this.f40415k = list;
        return this;
    }

    public d8 a(String str) {
        this.f40414j = str;
        return this;
    }

    public d8 a(ShakeReportData shakeReportData) {
        this.f40416l = shakeReportData;
        return this;
    }

    public ShakeReport a() {
        List attachedFiles;
        ShakeReport shakeReport = new ShakeReport();
        shakeReport.setReportType(this.f40413i.getValue());
        shakeReport.setDevice(this.f40407c.getDevice());
        shakeReport.setOsVersion(this.f40407c.getOSVersion());
        shakeReport.setBuildVersion(this.f40407c.getBuildVersion());
        shakeReport.setLocale(this.f40407c.getLocale());
        shakeReport.setTimezone(this.f40407c.getTimeZone());
        shakeReport.setAppVersion(this.f40407c.getAppVersion());
        shakeReport.setBatteryLevel(this.f40407c.getBatteryLevel());
        shakeReport.setBatteryStatus(this.f40407c.getBatteryStatus());
        shakeReport.setNfcStatus(this.f40407c.getNfcStatus());
        shakeReport.setFontScale(this.f40407c.getFontScale());
        shakeReport.setAvailableMemory(this.f40407c.getAvailableMemory());
        shakeReport.setUsedMemory(this.f40407c.getUsedMemory());
        shakeReport.setUsedAppMemory(this.f40407c.getAppUsedMemory());
        shakeReport.setUsedDiskSpace(this.f40407c.getUsedDiskSpace());
        shakeReport.setAvailableDiskSpace(this.f40407c.getAvailableDiskSpace());
        shakeReport.setOrientation(this.f40407c.getOrientation());
        shakeReport.setDensity(this.f40407c.getDensity());
        shakeReport.setScreenWidth(this.f40407c.getScreenWidth());
        shakeReport.setScreenHeight(this.f40407c.getScreenHeight());
        shakeReport.setNetworkName(this.f40407c.getSSID());
        shakeReport.setNetworkType(this.f40407c.getNetworkType());
        shakeReport.setAuthentication(this.f40407c.getAuthentication());
        shakeReport.setPermissions(this.f40407c.getPermissions());
        shakeReport.setLowPowerModeEnabled(this.f40407c.isPowerSaveModeEnabled());
        shakeReport.setIssueReportedTime(C2762l1.a());
        shakeReport.setShakeAppVersion(this.f40406b.getVersionName());
        shakeReport.setMetadata(AbstractC2750i1.b());
        shakeReport.setThreads(this.f40415k);
        shakeReport.setClusterId(this.f40414j);
        shakeReport.setBlackBox(this.f40408d.b());
        List<String> tags = AbstractC2792t0.e().getTags();
        if (tags == null) {
            tags = new ArrayList<>();
        }
        shakeReport.setTags(new ArrayList<>(tags));
        if (this.f40405a.k()) {
            shakeReport.setActivityHistory(this.f40409e.a());
        }
        ShakeReportData shakeReportData = this.f40416l;
        if (shakeReportData != null && (attachedFiles = shakeReportData.attachedFiles()) != null) {
            shakeReport.setLocalFiles(this.f40411g.c(attachedFiles));
        }
        String b7 = this.f40410f.b();
        if (!t8.b(b7)) {
            shakeReport.setCurrentView(b7);
        }
        if (this.f40412h.b() != null) {
            String userId = this.f40412h.b().getUserId();
            if (!t8.b(userId)) {
                shakeReport.setUserId(userId);
                return shakeReport;
            }
            shakeReport.setUserId(null);
        }
        return shakeReport;
    }
}
