package dc;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import com.adjust.sdk.Constants;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import j$.net.URLEncoder;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Locale;
import java.util.Map;

/* renamed from: dc.A, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2882A extends AbstractC2903d {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f41884e = "\n".getBytes();

    /* renamed from: c, reason: collision with root package name */
    public final String f41885c;

    /* renamed from: d, reason: collision with root package name */
    public final F.S0 f41886d;

    public C2882A(C2907f c2907f) {
        super(c2907f);
        String str = AbstractC2905e.f42071a;
        String str2 = Build.VERSION.RELEASE;
        String j10 = AbstractC2931r0.j(Locale.getDefault());
        String str3 = Build.MODEL;
        String str4 = Build.ID;
        StringBuilder p10 = j0.f.p("GoogleAnalytics/", str, " (Linux; U; Android ", str2, "; ");
        A.B.z(p10, j10, "; ", str3, " Build/");
        this.f41885c = A.B.q(p10, str4, ")");
        this.f41886d = new F.S0((Clock) c2907f.f42078c);
    }

    public static void g3(StringBuilder sb2, String str, String str2) {
        if (sb2.length() != 0) {
            sb2.append('&');
        }
        sb2.append(URLEncoder.encode(str, Constants.ENCODING));
        sb2.append('=');
        sb2.append(URLEncoder.encode(str2, Constants.ENCODING));
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
        N2(this.f41885c, "Network initialized. User agent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.net.HttpURLConnection] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int e3(java.net.URL r9, byte[] r10) {
        /*
            r8 = this;
            java.lang.String r1 = "Error closing http post connection output stream"
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r9)
            com.google.android.gms.common.internal.Preconditions.checkNotNull(r10)
            int r0 = r10.length
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r3 = 3
            r7 = 0
            java.lang.String r4 = "POST bytes, url"
            r2 = r8
            r6 = r9
            r2.M2(r3, r4, r5, r6, r7)
            Vc.c r9 = dc.AbstractC2932s.f42235b
            java.lang.Object r9 = r9.f17009a
            java.lang.String r9 = (java.lang.String) r9
            r0 = 2
            boolean r9 = android.util.Log.isLoggable(r9, r0)
            if (r9 == 0) goto L2d
            java.lang.String r9 = new java.lang.String
            r9.<init>(r10)
            java.lang.String r0 = "Post payload\n"
            r8.N2(r9, r0)
        L2d:
            r9 = 0
            java.lang.Object r0 = r2.f1059a     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L82
            dc.f r0 = (dc.C2907f) r0     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L82
            java.lang.Object r0 = r0.f42076a     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L82
            android.content.Context r0 = (android.content.Context) r0     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L82
            r0.getPackageName()     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L82
            java.net.HttpURLConnection r3 = r8.i3(r6)     // Catch: java.lang.Throwable -> L7e java.io.IOException -> L82
            r0 = 1
            r3.setDoOutput(r0)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            int r0 = r10.length     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            r3.setFixedLengthStreamingMode(r0)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            r3.connect()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            java.io.OutputStream r9 = r3.getOutputStream()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            r9.write(r10)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            r8.h3(r3)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            int r10 = r3.getResponseCode()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            r0 = 200(0xc8, float:2.8E-43)
            if (r10 != r0) goto L68
            dc.b r0 = r8.U2()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            r0.e3()     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            goto L68
        L62:
            r0 = move-exception
            r10 = r0
            goto L9c
        L65:
            r0 = move-exception
            r10 = r0
            goto L85
        L68:
            java.lang.String r0 = "POST status"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r10)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            r8.P2(r4, r0)     // Catch: java.lang.Throwable -> L62 java.io.IOException -> L65
            r9.close()     // Catch: java.io.IOException -> L75
            goto L7a
        L75:
            r0 = move-exception
            r9 = r0
            r8.X2(r9, r1)
        L7a:
            r3.disconnect()
            return r10
        L7e:
            r0 = move-exception
            r10 = r0
            r3 = r9
            goto L9c
        L82:
            r0 = move-exception
            r10 = r0
            r3 = r9
        L85:
            java.lang.String r0 = "Network POST connection error"
            r8.W2(r0, r10)     // Catch: java.lang.Throwable -> L62
            if (r9 == 0) goto L95
            r9.close()     // Catch: java.io.IOException -> L90
            goto L95
        L90:
            r0 = move-exception
            r9 = r0
            r8.X2(r9, r1)
        L95:
            if (r3 == 0) goto L9a
            r3.disconnect()
        L9a:
            r9 = 0
            return r9
        L9c:
            if (r9 == 0) goto La7
            r9.close()     // Catch: java.io.IOException -> La2
            goto La7
        La2:
            r0 = move-exception
            r9 = r0
            r8.X2(r9, r1)
        La7:
            if (r3 == 0) goto Lac
            r3.disconnect()
        Lac:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2882A.e3(java.net.URL, byte[]):int");
    }

    public final String f3(C2938v c2938v, boolean z5) {
        long j10;
        Preconditions.checkNotNull(c2938v);
        StringBuilder sb2 = new StringBuilder();
        try {
            Map map = c2938v.f42274a;
            long j11 = c2938v.f42277d;
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                if (!"ht".equals(str) && !"qt".equals(str) && !"AppUID".equals(str) && !"z".equals(str) && !"_gmsv".equals(str)) {
                    g3(sb2, str, (String) entry.getValue());
                }
            }
            g3(sb2, "ht", String.valueOf(j11));
            g3(sb2, "qt", String.valueOf(((Clock) ((C2907f) this.f1059a).f42078c).currentTimeMillis() - j11));
            if (z5) {
                Preconditions.checkNotEmpty("_s");
                Preconditions.checkArgument(true, "Short param name required");
                String str2 = (String) c2938v.f42274a.get("_s");
                try {
                    j10 = Long.parseLong(str2 != null ? str2 : "0");
                } catch (NumberFormatException unused) {
                    j10 = 0;
                }
                g3(sb2, "z", j10 != 0 ? String.valueOf(j10) : String.valueOf(c2938v.f42276c));
            }
            return sb2.toString();
        } catch (UnsupportedEncodingException e10) {
            X2(e10, "Failed to encode name or value");
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0014, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0015, code lost:
    
        X2(r4, "Error closing http connection input stream");
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0018, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h3(java.net.HttpURLConnection r4) {
        /*
            r3 = this;
            java.lang.String r0 = "Error closing http connection input stream"
            java.io.InputStream r4 = r4.getInputStream()     // Catch: java.lang.Throwable -> L1b
            r1 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L19
        La:
            int r2 = r4.read(r1)     // Catch: java.lang.Throwable -> L19
            if (r2 > 0) goto La
            r4.close()     // Catch: java.io.IOException -> L14
            return
        L14:
            r4 = move-exception
            r3.X2(r4, r0)
            return
        L19:
            r1 = move-exception
            goto L1d
        L1b:
            r1 = move-exception
            r4 = 0
        L1d:
            if (r4 == 0) goto L27
            r4.close()     // Catch: java.io.IOException -> L23
            goto L27
        L23:
            r4 = move-exception
            r3.X2(r4, r0)
        L27:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2882A.h3(java.net.HttpURLConnection):void");
    }

    public final HttpURLConnection i3(URL url) {
        URLConnection openConnection = url.openConnection();
        if (!(openConnection instanceof HttpURLConnection)) {
            throw new IOException("Failed to obtain http connection");
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        httpURLConnection.setDefaultUseCaches(false);
        httpURLConnection.setConnectTimeout(((Integer) AbstractC2932s.f42252v.f17009a).intValue());
        httpURLConnection.setReadTimeout(((Integer) AbstractC2932s.f42253w.f17009a).intValue());
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("User-Agent", this.f41885c);
        httpURLConnection.setDoInput(true);
        return httpURLConnection;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0273 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0495 A[EDGE_INSN: B:155:0x0495->B:153:0x0495 BREAK  A[LOOP:1: B:144:0x02cb->B:154:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0466  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0296  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List j3(java.util.ArrayList r21) {
        /*
            Method dump skipped, instructions count: 1174
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.C2882A.j3(java.util.ArrayList):java.util.List");
    }

    public final boolean k3() {
        NetworkInfo networkInfo;
        wb.i.b();
        d3();
        try {
            networkInfo = ((ConnectivityManager) ((Context) ((C2907f) this.f1059a).f42076a).getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (SecurityException unused) {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        Y2("No network connectivity");
        return false;
    }
}
