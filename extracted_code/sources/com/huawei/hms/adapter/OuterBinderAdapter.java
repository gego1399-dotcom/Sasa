package com.huawei.hms.adapter;

import android.content.Context;
import com.huawei.hms.common.internal.Objects;
import com.huawei.hms.support.log.HMSLog;

/* loaded from: classes4.dex */
public class OuterBinderAdapter extends BinderAdapter {

    /* renamed from: j, reason: collision with root package name */
    private static final Object f33622j = new Object();

    /* renamed from: k, reason: collision with root package name */
    private static BinderAdapter f33623k;

    /* renamed from: l, reason: collision with root package name */
    private static String f33624l;
    private static String m;

    private OuterBinderAdapter(Context context, String str, String str2) {
        super(context, str, str2);
    }

    public static BinderAdapter getInstance(Context context, String str, String str2) {
        BinderAdapter binderAdapter;
        HMSLog.i("OuterBinderAdapter", "OuterBinderAdapter getInstance.");
        synchronized (f33622j) {
            try {
                if (f33623k == null) {
                    f33624l = str;
                    m = str2;
                    f33623k = new OuterBinderAdapter(context, str, str2);
                } else if (!Objects.equal(f33624l, str) || !Objects.equal(m, str2)) {
                    HMSLog.i("OuterBinderAdapter", "OuterBinderAdapter getInstance refresh adapter");
                    f33624l = str;
                    m = str2;
                    f33623k.unBind();
                    f33623k = new OuterBinderAdapter(context, str, str2);
                }
                binderAdapter = f33623k;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return binderAdapter;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getConnTimeOut() {
        return 1001;
    }

    @Override // com.huawei.hms.adapter.BinderAdapter
    public int getMsgDelayDisconnect() {
        return 1002;
    }
}
