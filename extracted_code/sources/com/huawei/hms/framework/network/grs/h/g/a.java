package com.huawei.hms.framework.network.grs.h.g;

import Ff.b;
import Ff.d;
import android.content.Context;
import com.huawei.hms.framework.network.grs.GrsApp;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final HostnameVerifier f34175a = new Gf.a();

    public static HostnameVerifier a() {
        return f34175a;
    }

    public static SSLSocketFactory a(Context context) {
        try {
            return new b(new d(context.getAssets().open(GrsApp.getInstance().getBrand("/") + "grs_sp.bks")));
        } catch (IOException | KeyManagementException | NoSuchAlgorithmException e10) {
            throw new AssertionError(e10);
        }
    }
}
