package com.bumptech.glide.load.data;

import Rh.C;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* loaded from: classes3.dex */
public final class k implements e {

    /* renamed from: a, reason: collision with root package name */
    public final I6.g f25536a;

    /* renamed from: b, reason: collision with root package name */
    public final int f25537b;

    /* renamed from: c, reason: collision with root package name */
    public HttpURLConnection f25538c;

    /* renamed from: d, reason: collision with root package name */
    public InputStream f25539d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f25540e;

    public k(I6.g gVar, int i10) {
        this.f25536a = gVar;
        this.f25537b = i10;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        InputStream inputStream = this.f25539d;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
        HttpURLConnection httpURLConnection = this.f25538c;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        this.f25538c = null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        return InputStream.class;
    }

    public final InputStream c(URL url, int i10, URL url2, Map map) {
        int i11;
        int i12 = -1;
        if (i10 >= 5) {
            throw new C6.c(-1, null, "Too many (> 5) redirects!");
        }
        if (url2 != null) {
            try {
                if (url.toURI().equals(url2.toURI())) {
                    throw new C6.c(-1, null, "In re-direct loop");
                }
            } catch (URISyntaxException unused) {
            }
        }
        int i13 = this.f25537b;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            for (Map.Entry entry : map.entrySet()) {
                httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
            httpURLConnection.setConnectTimeout(i13);
            httpURLConnection.setReadTimeout(i13);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setInstanceFollowRedirects(false);
            this.f25538c = httpURLConnection;
            try {
                httpURLConnection.connect();
                this.f25539d = this.f25538c.getInputStream();
                if (this.f25540e) {
                    return null;
                }
                try {
                    i11 = this.f25538c.getResponseCode();
                } catch (IOException unused2) {
                    Log.isLoggable("HttpUrlFetcher", 3);
                    i11 = -1;
                }
                int i14 = i11 / 100;
                if (i14 == 2) {
                    HttpURLConnection httpURLConnection2 = this.f25538c;
                    try {
                        if (TextUtils.isEmpty(httpURLConnection2.getContentEncoding())) {
                            this.f25539d = new Y6.e(httpURLConnection2.getInputStream(), httpURLConnection2.getContentLength());
                        } else {
                            if (Log.isLoggable("HttpUrlFetcher", 3)) {
                                httpURLConnection2.getContentEncoding();
                            }
                            this.f25539d = httpURLConnection2.getInputStream();
                        }
                        return this.f25539d;
                    } catch (IOException e10) {
                        try {
                            i12 = httpURLConnection2.getResponseCode();
                        } catch (IOException unused3) {
                            Log.isLoggable("HttpUrlFetcher", 3);
                        }
                        throw new C6.c(i12, e10, "Failed to obtain InputStream");
                    }
                }
                if (i14 != 3) {
                    if (i11 == -1) {
                        throw new C6.c(i11, null, "Http request failed");
                    }
                    try {
                        throw new C6.c(i11, null, this.f25538c.getResponseMessage());
                    } catch (IOException e11) {
                        throw new C6.c(i11, e11, "Failed to get a response message");
                    }
                }
                String headerField = this.f25538c.getHeaderField("Location");
                if (TextUtils.isEmpty(headerField)) {
                    throw new C6.c(i11, null, "Received empty or null redirect url");
                }
                try {
                    URL url3 = new URL(url, headerField);
                    a();
                    return c(url3, i10 + 1, url, map);
                } catch (MalformedURLException e12) {
                    throw new C6.c(i11, e12, C.p("Bad redirect url: ", headerField));
                }
            } catch (IOException e13) {
                try {
                    i12 = this.f25538c.getResponseCode();
                } catch (IOException unused4) {
                    Log.isLoggable("HttpUrlFetcher", 3);
                }
                throw new C6.c(i12, e13, "Failed to connect or obtain data");
            }
        } catch (IOException e14) {
            throw new C6.c(0, e14, "URL.openConnection threw");
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f25540e = true;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int d() {
        return 2;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.f fVar, d dVar) {
        I6.g gVar = this.f25536a;
        int i10 = Y6.i.f18676a;
        SystemClock.elapsedRealtimeNanos();
        try {
            try {
                dVar.f(c(gVar.d(), 0, null, gVar.f7531b.a()));
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    SystemClock.elapsedRealtimeNanos();
                }
            } catch (IOException e10) {
                Log.isLoggable("HttpUrlFetcher", 3);
                dVar.c(e10);
                if (Log.isLoggable("HttpUrlFetcher", 2)) {
                    SystemClock.elapsedRealtimeNanos();
                }
            }
        } catch (Throwable th2) {
            if (Log.isLoggable("HttpUrlFetcher", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
            throw th2;
        }
    }
}
