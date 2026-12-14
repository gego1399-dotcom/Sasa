package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.LinkedHashMap;

/* loaded from: classes4.dex */
public class z0 {

    /* renamed from: a, reason: collision with root package name */
    private String f34374a;

    /* renamed from: b, reason: collision with root package name */
    public l1 f34375b;

    public z0(String str) {
        this.f34374a = str;
        this.f34375b = new l1(str);
        s.c().a(this.f34374a, this.f34375b);
    }

    private s0 b(int i10) {
        if (i10 == 0) {
            return this.f34375b.c();
        }
        if (i10 == 1) {
            return this.f34375b.b();
        }
        if (i10 == 2) {
            return this.f34375b.d();
        }
        if (i10 != 3) {
            return null;
        }
        return this.f34375b.a();
    }

    private boolean c(int i10) {
        String str;
        if (i10 != 2) {
            s0 b7 = b(i10);
            if (b7 != null && !TextUtils.isEmpty(b7.h())) {
                return true;
            }
            str = "verifyURL(): URL check failed. type: " + i10;
        } else {
            if ("_default_config_tag".equals(this.f34374a)) {
                return true;
            }
            str = "verifyURL(): type: preins. Only default config can report Pre-install data.";
        }
        v.e("hmsSdk", str);
        return false;
    }

    public void a(int i10) {
        v.d("hmsSdk", "onReport. TAG: " + this.f34374a + ", TYPE: " + i10);
        g0.a().a(this.f34374a, i10);
    }

    public void a(int i10, String str, LinkedHashMap<String, String> linkedHashMap) {
        v.d("hmsSdk", "onEvent. TAG: " + this.f34374a + ", TYPE: " + i10 + ", eventId : " + str);
        if (e1.a(str) || !c(i10)) {
            v.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f34374a + ", TYPE: " + i10);
            return;
        }
        if (!e1.a(linkedHashMap)) {
            v.e("hmsSdk", "onEvent() parameter mapValue will be cleared.TAG: " + this.f34374a + ", TYPE: " + i10);
            linkedHashMap = null;
        }
        g0.a().a(this.f34374a, i10, str, linkedHashMap);
    }

    public void b(int i10, String str, LinkedHashMap<String, String> linkedHashMap) {
        v.d("hmsSdk", "onStreamEvent. TAG: " + this.f34374a + ", TYPE: " + i10 + ", eventId : " + str);
        if (e1.a(str) || !c(i10)) {
            v.e("hmsSdk", "onStreamEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f34374a + ", TYPE: " + i10);
            return;
        }
        if (!e1.a(linkedHashMap)) {
            v.e("hmsSdk", "onStreamEvent() parameter mapValue will be cleared.TAG: " + this.f34374a + ", TYPE: " + i10);
            linkedHashMap = null;
        }
        g0.a().b(this.f34374a, i10, str, linkedHashMap);
    }

    public void a(Context context, String str, String str2) {
        v.d("hmsSdk", "onEvent(context). TAG: " + this.f34374a + ", eventId : " + str);
        if (context == null) {
            v.e("hmsSdk", "context is null in onevent ");
            return;
        }
        if (e1.a(str) || !c(0)) {
            v.e("hmsSdk", "onEvent() parameters check fail. Nothing will be recorded.TAG: " + this.f34374a);
        } else {
            if (!e1.a(AppMeasurementSdk.ConditionalUserProperty.VALUE, str2, 65536)) {
                v.e("hmsSdk", "onEvent() parameter VALUE is overlong, content will be cleared.TAG: " + this.f34374a);
                str2 = "";
            }
            g0.a().a(this.f34374a, context, str, str2);
        }
    }

    public void b(s0 s0Var) {
        v.c("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf() is executed.TAG: " + this.f34374a);
        if (s0Var != null) {
            this.f34375b.b(s0Var);
        } else {
            this.f34375b.b(null);
            v.e("hmsSdk", "HiAnalyticsInstanceImpl.setOperConf(): config for oper is null!");
        }
    }

    public void a(s0 s0Var) {
        v.c("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf() is executed.TAG : " + this.f34374a);
        if (s0Var != null) {
            this.f34375b.a(s0Var);
        } else {
            v.e("hmsSdk", "HiAnalyticsInstanceImpl.setMaintConf(): config for maint is null!");
            this.f34375b.a((s0) null);
        }
    }
}
