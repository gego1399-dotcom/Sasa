package com.oppwa.mobile.connect.utils;

import Rh.C;
import android.util.Log;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.provider.HttpUtils;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class LogSender {

    /* renamed from: a, reason: collision with root package name */
    private CompleteListener f39938a;

    @FunctionalInterface
    /* loaded from: classes4.dex */
    public interface CompleteListener {
        void onComplete();
    }

    public void b(final List<c> list, final Connect.ProviderMode providerMode, final File file) {
        new Thread(new Runnable() { // from class: com.oppwa.mobile.connect.utils.d
            @Override // java.lang.Runnable
            public final void run() {
                LogSender.this.a(list, providerMode, file);
            }
        }).start();
    }

    public void a(CompleteListener completeListener) {
        this.f39938a = completeListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, Connect.ProviderMode providerMode, File file) {
        try {
            HttpUtils.makeRequest(providerMode, "/v1/checkouts/" + ((c) list.get(0)).a() + "/logs", a((List<c>) list), null);
            if (!file.delete()) {
                Log.e(Logger.f39939a, "Cannot delete the log file: " + file);
            }
        } catch (Exception e10) {
            if (e10.getMessage() != null && !e10.getMessage().contains("200.300.404")) {
                Log.e(Logger.f39939a, "Error: ", e10);
            }
        }
        CompleteListener completeListener = this.f39938a;
        if (completeListener != null) {
            completeListener.onComplete();
        }
    }

    private Map<String, String> a(List<c> list) {
        HashMap hashMap = new HashMap();
        int i10 = 0;
        for (c cVar : list) {
            hashMap.put("messages[" + i10 + "].logger", "mSDK");
            hashMap.put(C.j(i10, "messages[", "].timestamp"), cVar.d());
            hashMap.put("messages[" + i10 + "].message", cVar.c());
            hashMap.put("messages[" + i10 + "].level", cVar.b());
            i10++;
        }
        return hashMap;
    }
}
