package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.google.firebase.messaging.ServiceStarter;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* loaded from: classes4.dex */
public class u {

    /* renamed from: a, reason: collision with root package name */
    private List<b1> f34359a;

    /* renamed from: b, reason: collision with root package name */
    private String f34360b;

    /* renamed from: c, reason: collision with root package name */
    private String f34361c;

    /* renamed from: d, reason: collision with root package name */
    private String f34362d;

    public u(List<b1> list, String str, String str2, String str3) {
        this.f34359a = list;
        this.f34360b = str;
        this.f34361c = str2;
        this.f34362d = str3;
    }

    public void a() {
        if (!"_default_config_tag".equals(this.f34361c)) {
            a(this.f34359a, this.f34361c, this.f34360b);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (b1 b1Var : this.f34359a) {
            String c2 = b1Var.c();
            if (TextUtils.isEmpty(c2) || "oper".equals(c2)) {
                arrayList4.add(b1Var);
            } else if ("maint".equals(c2)) {
                arrayList.add(b1Var);
            } else if ("preins".equals(c2)) {
                arrayList2.add(b1Var);
            } else if ("diffprivacy".equals(c2)) {
                arrayList3.add(b1Var);
            }
        }
        a(arrayList4, "oper", "_default_config_tag");
        a(arrayList, "maint", "_default_config_tag");
        a(arrayList2, "preins", "_default_config_tag");
        a(arrayList3, "diffprivacy", "_default_config_tag");
    }

    private void a(List<b1> list, String str, String str2) {
        String str3;
        String str4;
        if (list.isEmpty()) {
            return;
        }
        int size = (list.size() / ServiceStarter.ERROR_UNKNOWN) + 1;
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 * ServiceStarter.ERROR_UNKNOWN;
            List<b1> subList = list.subList(i11, Math.min(list.size(), i11 + ServiceStarter.ERROR_UNKNOWN));
            String replace = UUID.randomUUID().toString().replace("-", "");
            long currentTimeMillis = System.currentTimeMillis();
            long b7 = a1.b(str2, str) * 86400000;
            ArrayList arrayList = new ArrayList();
            for (b1 b1Var : subList) {
                if (!c0.a(b1Var.b(), currentTimeMillis, b7)) {
                    arrayList.add(b1Var);
                }
            }
            if (arrayList.size() > 0) {
                str3 = str;
                str4 = str2;
                new l0(str4, str3, this.f34362d, arrayList, replace).a();
            } else {
                str3 = str;
                str4 = str2;
                v.e("hmsSdk", "No data to report handler");
            }
            i10++;
            str2 = str4;
            str = str3;
        }
    }
}
