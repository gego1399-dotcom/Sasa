package io.sentry.transport;

import Rh.J;
import com.adjust.sdk.Constants;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f49561e = Charset.forName(Constants.ENCODING);

    /* renamed from: a, reason: collision with root package name */
    public final Proxy f49562a;

    /* renamed from: b, reason: collision with root package name */
    public final J f49563b;

    /* renamed from: c, reason: collision with root package name */
    public final SentryOptions f49564c;

    /* renamed from: d, reason: collision with root package name */
    public final RateLimiter f49565d;

    public e(SentryOptions sentryOptions, J j10, RateLimiter rateLimiter) {
        Proxy proxy;
        this.f49563b = j10;
        this.f49564c = sentryOptions;
        this.f49565d = rateLimiter;
        SentryOptions.Proxy proxy2 = sentryOptions.getProxy();
        if (proxy2 != null) {
            String port = proxy2.getPort();
            String host = proxy2.getHost();
            if (port != null && host != null) {
                try {
                    proxy = new Proxy(proxy2.getType() != null ? proxy2.getType() : Proxy.Type.HTTP, new InetSocketAddress(host, Integer.parseInt(port)));
                } catch (NumberFormatException e10) {
                    this.f49564c.getLogger().h(SentryLevel.ERROR, e10, "Failed to parse Sentry Proxy port: " + proxy2.getPort() + ". Proxy is ignored", new Object[0]);
                }
                this.f49562a = proxy;
                if (proxy != null || sentryOptions.getProxy() == null) {
                }
                String user = sentryOptions.getProxy().getUser();
                String pass = sentryOptions.getProxy().getPass();
                String host2 = sentryOptions.getProxy().getHost();
                if (user == null || pass == null || host2 == null) {
                    return;
                }
                Authenticator.setDefault(new j(user, pass, host2));
                return;
            }
        }
        proxy = null;
        this.f49562a = proxy;
        if (proxy != null) {
        }
    }

    public static void a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public static String b(HttpURLConnection httpURLConnection) {
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f49561e));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    boolean z5 = true;
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        if (!z5) {
                            sb2.append("\n");
                        }
                        sb2.append(readLine);
                        z5 = false;
                    }
                    String sb3 = sb2.toString();
                    bufferedReader.close();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                    return sb3;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return "Failed to obtain error message while analyzing send failure.";
        }
    }

    public final A2.k c(HttpURLConnection httpURLConnection) {
        SentryOptions sentryOptions = this.f49564c;
        try {
            try {
                int responseCode = httpURLConnection.getResponseCode();
                e(httpURLConnection, responseCode);
                if (responseCode == 200) {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "Envelope sent successfully.", new Object[0]);
                    return p.f49579g;
                }
                if (responseCode == 413) {
                    sentryOptions.getLogger().n(SentryLevel.ERROR, "Envelope was discarded by the server because it was too large. Consider reducing the size of events, breadcrumbs, or attachments. You can use the `SentryOptions.onOversizedEvent` callback to customize how oversized events are handled.", new Object[0]);
                } else {
                    sentryOptions.getLogger().n(SentryLevel.ERROR, "Request failed, API returned %s", Integer.valueOf(responseCode));
                }
                if (sentryOptions.isDebug()) {
                    sentryOptions.getLogger().n(SentryLevel.ERROR, "%s", b(httpURLConnection));
                }
                return new o(responseCode);
            } catch (IOException e10) {
                sentryOptions.getLogger().h(SentryLevel.ERROR, e10, "Error reading and logging the response stream", new Object[0]);
                a(httpURLConnection);
                return new o(-1);
            }
        } finally {
            a(httpURLConnection);
        }
    }

    public final A2.k d(SentryEnvelope sentryEnvelope) {
        SentryOptions sentryOptions = this.f49564c;
        sentryOptions.getSocketTagger().e();
        J j10 = this.f49563b;
        URL url = (URL) j10.f14492b;
        Proxy proxy = this.f49562a;
        HttpURLConnection httpURLConnection = (HttpURLConnection) (proxy == null ? url.openConnection() : url.openConnection(proxy));
        for (Map.Entry entry : ((HashMap) j10.f14493c).entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty("Connection", "close");
        httpURLConnection.setConnectTimeout(sentryOptions.getConnectionTimeoutMillis());
        httpURLConnection.setReadTimeout(sentryOptions.getReadTimeoutMillis());
        SSLSocketFactory sslSocketFactory = sentryOptions.getSslSocketFactory();
        if ((httpURLConnection instanceof HttpsURLConnection) && sslSocketFactory != null) {
            ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(sslSocketFactory);
        }
        httpURLConnection.connect();
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    sentryOptions.getSerializer().c(sentryEnvelope, gZIPOutputStream);
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } finally {
                }
            } finally {
            }
        } finally {
            try {
            } finally {
            }
        }
        return c(httpURLConnection);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(java.net.HttpURLConnection r24, int r25) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.transport.e.e(java.net.HttpURLConnection, int):void");
    }
}
