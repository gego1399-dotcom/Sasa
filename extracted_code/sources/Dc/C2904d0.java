package dc;

import android.net.Uri;
import com.adjust.sdk.Constants;
import io.sentry.protocol.User;
import j$.net.URLDecoder;
import java.io.UnsupportedEncodingException;

/* renamed from: dc.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2904d0 {

    /* renamed from: d, reason: collision with root package name */
    public static C2904d0 f42065d;

    /* renamed from: a, reason: collision with root package name */
    public volatile int f42066a;

    /* renamed from: b, reason: collision with root package name */
    public volatile String f42067b;

    /* renamed from: c, reason: collision with root package name */
    public volatile String f42068c;

    public static C2904d0 b() {
        C2904d0 c2904d0;
        synchronized (C2904d0.class) {
            try {
                if (f42065d == null) {
                    C2904d0 c2904d02 = new C2904d0();
                    c2904d02.f42066a = 1;
                    c2904d02.f42068c = null;
                    c2904d02.f42067b = null;
                    f42065d = c2904d02;
                }
                c2904d0 = f42065d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c2904d0;
    }

    public final synchronized boolean a(Uri uri, String str) {
        try {
            try {
                String decode = URLDecoder.decode(uri.toString(), Constants.ENCODING);
                if (!decode.matches("^tagmanager.c.\\S+:\\/\\/preview\\/p\\S+")) {
                    AbstractC2931r0.s(decode.length() != 0 ? "Bad preview url: ".concat(decode) : new String("Bad preview url: "));
                    return false;
                }
                String queryParameter = uri.getQueryParameter(User.JsonKeys.ID);
                String queryParameter2 = uri.getQueryParameter("gtm_auth");
                String queryParameter3 = uri.getQueryParameter("gtm_preview");
                if (!str.equals(queryParameter)) {
                    AbstractC2931r0.s("Preview fails (container doesn't match the container specified by the asset)");
                    return false;
                }
                if (queryParameter == null || queryParameter.length() <= 0) {
                    AbstractC2931r0.s(decode.length() != 0 ? "Bad preview url: ".concat(decode) : new String("Bad preview url: "));
                    return false;
                }
                if (queryParameter3 != null && queryParameter3.length() == 0) {
                    if (queryParameter.equals(this.f42067b) && this.f42066a != 1) {
                        String valueOf = String.valueOf(this.f42067b);
                        if (valueOf.length() != 0) {
                            "Exit preview mode for container: ".concat(valueOf);
                        }
                        AbstractC2931r0.c(2);
                        this.f42066a = 1;
                        this.f42067b = null;
                        this.f42068c = null;
                    }
                    AbstractC2931r0.s("Error in exiting preview mode. The container is not in preview.");
                    return false;
                }
                if (queryParameter3 == null || queryParameter3.length() <= 0 || queryParameter2 == null || queryParameter2.length() <= 0) {
                    AbstractC2931r0.s(decode.length() != 0 ? "Bad preview url: ".concat(decode) : new String("Bad preview url: "));
                    return false;
                }
                this.f42066a = 2;
                this.f42068c = uri.getQuery();
                this.f42067b = queryParameter;
                return true;
            } catch (UnsupportedEncodingException e10) {
                String valueOf2 = String.valueOf(e10);
                StringBuilder sb2 = new StringBuilder(valueOf2.length() + 32);
                sb2.append("Error decoding the preview url: ");
                sb2.append(valueOf2);
                AbstractC2931r0.s(sb2.toString());
                return false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
