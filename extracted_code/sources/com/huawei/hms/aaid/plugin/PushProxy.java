package com.huawei.hms.aaid.plugin;

import android.content.Context;
import com.huawei.hms.common.ApiException;
import org.json.JSONObject;
import zf.c;

/* loaded from: classes4.dex */
public interface PushProxy {
    void deleteAllToken(Context context) throws ApiException;

    void deleteToken(Context context, String str, String str2) throws ApiException;

    JSONObject getPlatform();

    String getProxyType();

    void getToken(Context context, String str, String str2) throws ApiException;

    c subscribe(Context context, String str, String str2);

    c turnOff(Context context, String str);

    c turnOn(Context context, String str);

    c unsubscribe(Context context, String str, String str2);
}
