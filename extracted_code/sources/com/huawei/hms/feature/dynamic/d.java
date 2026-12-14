package com.huawei.hms.feature.dynamic;

import android.os.Bundle;
import com.huawei.hms.common.util.Logger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    private static final String f34018a = "d";

    /* renamed from: b, reason: collision with root package name */
    private static final d f34019b = new d();

    /* renamed from: c, reason: collision with root package name */
    public Set<String> f34020c;

    private d() {
    }

    public static d a() {
        return f34019b;
    }

    public void a(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("installed_module_name");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            Logger.w(f34018a, "Get installed module name failed.");
            this.f34020c = new HashSet();
            return;
        }
        Logger.i(f34018a, "Installed module name:" + stringArrayList);
        this.f34020c = new HashSet(stringArrayList);
    }
}
