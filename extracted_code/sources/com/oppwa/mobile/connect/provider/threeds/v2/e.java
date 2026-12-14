package com.oppwa.mobile.connect.provider.threeds.v2;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.nsoftware.ipworks3ds.sdk.ClientEventListener;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
class e implements ClientEventListener {

    /* renamed from: c, reason: collision with root package name */
    private static final HashMap<String, String> f39903c;

    /* renamed from: a, reason: collision with root package name */
    private final List<String> f39904a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    private final List<String> f39905b = new LinkedList();

    static {
        HashMap<String, String> hashMap = new HashMap<>();
        f39903c = hashMap;
        hashMap.put(HiAnalyticsConstant.KeyAndValue.NUMBER_01, "[Tampered] not installed from trusted store");
        hashMap.put("02", "[Tampered] internal error to get store");
        hashMap.put("03", "[Tampered] invalid appSignature");
        hashMap.put("04", "[Tampered] has suspicious app installed");
        hashMap.put("05", "[Root] has suspicious files");
        hashMap.put("06", "[Root] has suspicious apk");
        hashMap.put("07", "[Root] has root permission");
        hashMap.put("08", "[Root] has root tag");
        hashMap.put("09", "[Root] is being hooked");
        hashMap.put("10", "[Debug] Debugger attached");
    }

    public void a() {
        this.f39904a.clear();
        this.f39905b.clear();
    }

    public List<String> b() {
        return this.f39905b;
    }

    public List<String> c() {
        return this.f39904a;
    }

    public void fireDataPacketIn(byte[] bArr) {
    }

    public void fireDataPacketOut(byte[] bArr) {
    }

    public void fireLog(int i10, String str, String str2) {
        if ("CRes".equals(str2)) {
            this.f39905b.add(str2 + " - " + str);
            return;
        }
        if ("SW".equals(str2)) {
            this.f39904a.add(str2 + " - " + str + " (" + a(str) + ")");
        }
    }

    public void fireSSLServerAuthentication(byte[] bArr, String str, String str2, String str3, boolean[] zArr) {
    }

    public void fireSSLStatus(String str) {
    }

    public String a(String str) {
        String str2 = f39903c.get(str);
        return str2 != null ? str2 : "unknown description";
    }
}
