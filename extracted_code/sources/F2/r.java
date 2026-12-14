package F2;

import C2.AbstractC0209b;
import C2.P;
import android.net.TrafficStats;
import android.net.Uri;
import com.adjust.sdk.Constants;
import hd.q0;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import jd.AbstractC3939g;

/* loaded from: classes.dex */
public final class r extends AbstractC0370c {

    /* renamed from: e, reason: collision with root package name */
    public final boolean f4871e;

    /* renamed from: f, reason: collision with root package name */
    public final int f4872f;

    /* renamed from: g, reason: collision with root package name */
    public final int f4873g;

    /* renamed from: h, reason: collision with root package name */
    public final String f4874h;

    /* renamed from: i, reason: collision with root package name */
    public final Ae.d f4875i;

    /* renamed from: j, reason: collision with root package name */
    public final Ae.d f4876j;

    /* renamed from: k, reason: collision with root package name */
    public l f4877k;

    /* renamed from: l, reason: collision with root package name */
    public HttpURLConnection f4878l;
    public InputStream m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public int f4879o;

    /* renamed from: p, reason: collision with root package name */
    public long f4880p;

    /* renamed from: q, reason: collision with root package name */
    public long f4881q;

    public r(String str, int i10, int i11, boolean z5, Ae.d dVar) {
        super(true);
        this.f4874h = str;
        this.f4872f = i10;
        this.f4873g = i11;
        this.f4871e = z5;
        this.f4875i = dVar;
        this.f4876j = new Ae.d(5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // F2.InterfaceC0375h
    public final void close() {
        try {
            InputStream inputStream = this.m;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    String str = P.f2293a;
                    throw new w(e10, 2000, 3);
                }
            }
        } finally {
            this.m = null;
            i();
            if (this.n) {
                this.n = false;
                e();
            }
            this.f4878l = null;
            this.f4877k = null;
            TrafficStats.clearThreadStatsTag();
        }
    }

    @Override // F2.InterfaceC0375h
    public final long d(l lVar) {
        this.f4877k = lVar;
        long j10 = 0;
        this.f4881q = 0L;
        this.f4880p = 0L;
        g();
        try {
            TrafficStats.setThreadStatsTag((int) Thread.currentThread().getId());
            HttpURLConnection q5 = q(lVar);
            long j11 = lVar.f4847f;
            long j12 = lVar.f4848g;
            this.f4878l = q5;
            this.f4879o = q5.getResponseCode();
            q5.getResponseMessage();
            int i10 = this.f4879o;
            if (i10 < 200 || i10 > 299) {
                Map<String, List<String>> headerFields = q5.getHeaderFields();
                if (this.f4879o == 416 && j11 == z.c(q5.getHeaderField("Content-Range"))) {
                    this.n = true;
                    h(lVar);
                    if (j12 != -1) {
                        return j12;
                    }
                    return 0L;
                }
                InputStream errorStream = q5.getErrorStream();
                try {
                    if (errorStream != null) {
                        AbstractC3939g.b(errorStream);
                    } else {
                        String str = P.f2293a;
                    }
                } catch (IOException unused) {
                    String str2 = P.f2293a;
                }
                i();
                throw new y(this.f4879o, this.f4879o == 416 ? new i(2008) : null, headerFields);
            }
            q5.getContentType();
            if (this.f4879o == 200 && j11 != 0) {
                j10 = j11;
            }
            boolean equalsIgnoreCase = "gzip".equalsIgnoreCase(q5.getHeaderField("Content-Encoding"));
            if (equalsIgnoreCase) {
                this.f4880p = j12;
            } else if (j12 != -1) {
                this.f4880p = j12;
            } else {
                long b7 = z.b(q5.getHeaderField("Content-Length"), q5.getHeaderField("Content-Range"));
                this.f4880p = b7 != -1 ? b7 - j10 : -1L;
            }
            try {
                this.m = q5.getInputStream();
                if (equalsIgnoreCase) {
                    this.m = new GZIPInputStream(this.m);
                }
                this.n = true;
                h(lVar);
                try {
                    y(j10);
                    return this.f4880p;
                } catch (IOException e10) {
                    i();
                    if (e10 instanceof w) {
                        throw ((w) e10);
                    }
                    throw new w(e10, 2000, 1);
                }
            } catch (IOException e11) {
                i();
                throw new w(e11, 2000, 1);
            }
        } catch (IOException e12) {
            i();
            throw w.a(e12, 1);
        }
    }

    @Override // F2.InterfaceC0375h
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.f4878l;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        l lVar = this.f4877k;
        if (lVar != null) {
            return lVar.f4842a;
        }
        return null;
    }

    public final void i() {
        HttpURLConnection httpURLConnection = this.f4878l;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                AbstractC0209b.d("DefaultHttpDataSource", "Unexpected error while disconnecting", e10);
            }
        }
    }

    public final URL m(URL url, String str) {
        if (str == null) {
            throw new w("Null location redirect", 2001);
        }
        try {
            URL url2 = new URL(url, str);
            String protocol = url2.getProtocol();
            if (!Constants.SCHEME.equals(protocol) && !"http".equals(protocol)) {
                throw new w(Rh.C.p("Unsupported protocol redirect: ", protocol), 2001);
            }
            if (this.f4871e || protocol.equals(url.getProtocol())) {
                return url2;
            }
            throw new w("Disallowed cross-protocol redirect (" + url.getProtocol() + " to " + protocol + ")", 2001);
        } catch (MalformedURLException e10) {
            throw new w(e10, 2001, 1);
        }
    }

    @Override // F2.InterfaceC0375h
    public final Map n() {
        HttpURLConnection httpURLConnection = this.f4878l;
        return httpURLConnection == null ? q0.f46321g : new q(httpURLConnection.getHeaderFields());
    }

    public final HttpURLConnection q(l lVar) {
        HttpURLConnection s6;
        URL url = new URL(lVar.f4842a.toString());
        int i10 = lVar.f4844c;
        byte[] bArr = lVar.f4845d;
        long j10 = lVar.f4847f;
        long j11 = lVar.f4848g;
        int i11 = 1;
        int i12 = 0;
        boolean z5 = (lVar.f4850i & 1) == 1;
        if (!this.f4871e) {
            return s(url, i10, bArr, j10, j11, z5, true, lVar.f4846e);
        }
        while (true) {
            int i13 = i12 + 1;
            if (i12 > 20) {
                throw new w(new NoRouteToHostException(j0.f.f(i13, "Too many redirects: ")), 2001, 1);
            }
            s6 = s(url, i10, bArr, j10, j11, z5, false, lVar.f4846e);
            int responseCode = s6.getResponseCode();
            String headerField = s6.getHeaderField("Location");
            if ((i10 == i11 || i10 == 3) && (responseCode == 300 || responseCode == 301 || responseCode == 302 || responseCode == 303 || responseCode == 307 || responseCode == 308)) {
                s6.disconnect();
                url = m(url, headerField);
            } else {
                if (i10 != 2 || (responseCode != 300 && responseCode != 301 && responseCode != 302 && responseCode != 303)) {
                    break;
                }
                s6.disconnect();
                url = m(url, headerField);
                bArr = null;
                i10 = 1;
            }
            i12 = i13;
            i11 = 1;
        }
        return s6;
    }

    @Override // z2.InterfaceC5383i
    public final int read(byte[] bArr, int i10, int i11) {
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.f4880p;
            if (j10 != -1) {
                long j11 = j10 - this.f4881q;
                if (j11 == 0) {
                    return -1;
                }
                i11 = (int) Math.min(i11, j11);
            }
            InputStream inputStream = this.m;
            String str = P.f2293a;
            int read = inputStream.read(bArr, i10, i11);
            if (read != -1) {
                this.f4881q += read;
                a(read);
                return read;
            }
            return -1;
        } catch (IOException e10) {
            String str2 = P.f2293a;
            throw w.a(e10, 2);
        }
    }

    public final HttpURLConnection s(URL url, int i10, byte[] bArr, long j10, long j11, boolean z5, boolean z6, Map map) {
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f4872f);
        httpURLConnection.setReadTimeout(this.f4873g);
        HashMap hashMap = new HashMap();
        Ae.d dVar = this.f4875i;
        if (dVar != null) {
            hashMap.putAll(dVar.u());
        }
        hashMap.putAll(this.f4876j.u());
        hashMap.putAll(map);
        for (Map.Entry entry : hashMap.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        String a2 = z.a(j10, j11);
        if (a2 != null) {
            httpURLConnection.setRequestProperty("Range", a2);
        }
        String str2 = this.f4874h;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z5 ? "gzip" : "identity");
        httpURLConnection.setInstanceFollowRedirects(z6);
        httpURLConnection.setDoOutput(bArr != null);
        int i11 = l.f4841j;
        if (i10 == 1) {
            str = "GET";
        } else if (i10 == 2) {
            str = "POST";
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    public final void y(long j10) {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int min = (int) Math.min(j10, 4096);
            InputStream inputStream = this.m;
            String str = P.f2293a;
            int read = inputStream.read(bArr, 0, min);
            if (Thread.currentThread().isInterrupted()) {
                throw new w(new InterruptedIOException(), 2000, 1);
            }
            if (read == -1) {
                throw new w();
            }
            j10 -= read;
            a(read);
        }
    }
}
