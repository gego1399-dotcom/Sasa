package Ff;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.io.InputStream;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;

/* loaded from: classes4.dex */
public final class a extends SSLSocketFactory {

    /* renamed from: d, reason: collision with root package name */
    public static final StrictHostnameVerifier f5154d;

    /* renamed from: e, reason: collision with root package name */
    public static final String f5155e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile a f5156f;

    /* renamed from: a, reason: collision with root package name */
    public final SSLContext f5157a;

    /* renamed from: b, reason: collision with root package name */
    public Context f5158b;

    /* renamed from: c, reason: collision with root package name */
    public String[] f5159c;

    static {
        new BrowserCompatHostnameVerifier();
        f5154d = new StrictHostnameVerifier();
        f5155e = a.class.getSimpleName();
        f5156f = null;
    }

    public a(Context context) {
        InputStream inputStream;
        this.f5157a = null;
        if (context == null) {
            AbstractC2093y.k(f5155e, "SecureSSLSocketFactory: context is null");
            return;
        }
        this.f5158b = context.getApplicationContext();
        this.f5157a = Build.VERSION.SDK_INT >= 29 ? SSLContext.getInstance("TLSv1.3") : SSLContext.getInstance("TLSv1.2");
        System.currentTimeMillis();
        if (com.bumptech.glide.d.f25488b == null) {
            com.bumptech.glide.d.f25488b = context.getApplicationContext();
        }
        if (c.f5162a == null) {
            synchronized (c.class) {
                if (c.f5162a == null) {
                    try {
                        inputStream = Hf.a.j(context);
                    } catch (RuntimeException unused) {
                        AbstractC2093y.k("SecureX509SingleInstance", "get files bks error");
                        inputStream = null;
                    }
                    if (inputStream == null) {
                        AbstractC2093y.h("SecureX509SingleInstance");
                        inputStream = context.getAssets().open("hmsrootcas.bks");
                    } else {
                        AbstractC2093y.h("SecureX509SingleInstance");
                    }
                    c.f5162a = new d(inputStream);
                }
            }
        }
        System.currentTimeMillis();
        this.f5157a.init(null, new X509TrustManager[]{c.f5162a}, null);
    }

    public static a a(Context context) {
        System.currentTimeMillis();
        if (context != null && com.bumptech.glide.d.f25488b == null) {
            com.bumptech.glide.d.f25488b = context.getApplicationContext();
        }
        if (f5156f == null) {
            synchronized (a.class) {
                try {
                    if (f5156f == null) {
                        f5156f = new a(context);
                    }
                } finally {
                }
            }
        }
        if (f5156f.f5158b == null && context != null) {
            a aVar = f5156f;
            aVar.getClass();
            aVar.f5158b = context.getApplicationContext();
        }
        System.currentTimeMillis();
        return f5156f;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10) {
        String str2 = f5155e;
        AbstractC2093y.h(str2);
        Socket createSocket = this.f5157a.getSocketFactory().createSocket(str, i10);
        if (createSocket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) createSocket;
            AbstractC2093y.h(str2);
            c.a(sSLSocket);
            AbstractC2093y.h(str2);
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            ArrayList arrayList = new ArrayList();
            List asList = Arrays.asList(c.f5163b);
            for (String str3 : enabledCipherSuites) {
                if (asList.contains(str3.toUpperCase(Locale.ENGLISH))) {
                    arrayList.add(str3);
                }
            }
            if (arrayList.isEmpty()) {
                String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
                ArrayList arrayList2 = new ArrayList();
                for (String str4 : enabledCipherSuites2) {
                    String upperCase = str4.toUpperCase(Locale.ENGLISH);
                    int i11 = 0;
                    while (true) {
                        if (i11 >= 16) {
                            arrayList2.add(str4);
                            break;
                        }
                        if (upperCase.contains(c.f5164c[i11].toUpperCase(Locale.ENGLISH))) {
                            break;
                        }
                        i11++;
                    }
                }
                if (!arrayList2.isEmpty()) {
                    sSLSocket.setEnabledCipherSuites((String[]) arrayList2.toArray(new String[arrayList2.size()]));
                }
            } else {
                sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
            }
            this.f5159c = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return createSocket;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        String[] strArr = this.f5159c;
        return strArr != null ? strArr : new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String str, int i10, boolean z5) {
        String str2 = f5155e;
        AbstractC2093y.h(str2);
        Socket createSocket = this.f5157a.getSocketFactory().createSocket(socket, str, i10, z5);
        if (createSocket instanceof SSLSocket) {
            SSLSocket sSLSocket = (SSLSocket) createSocket;
            AbstractC2093y.h(str2);
            c.a(sSLSocket);
            AbstractC2093y.h(str2);
            String[] enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
            ArrayList arrayList = new ArrayList();
            List asList = Arrays.asList(c.f5163b);
            for (String str3 : enabledCipherSuites) {
                if (asList.contains(str3.toUpperCase(Locale.ENGLISH))) {
                    arrayList.add(str3);
                }
            }
            if (!arrayList.isEmpty()) {
                sSLSocket.setEnabledCipherSuites((String[]) arrayList.toArray(new String[arrayList.size()]));
            } else {
                String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
                ArrayList arrayList2 = new ArrayList();
                for (String str4 : enabledCipherSuites2) {
                    String upperCase = str4.toUpperCase(Locale.ENGLISH);
                    int i11 = 0;
                    while (true) {
                        if (i11 < 16) {
                            if (upperCase.contains(c.f5164c[i11].toUpperCase(Locale.ENGLISH))) {
                                break;
                            }
                            i11++;
                        } else {
                            arrayList2.add(str4);
                            break;
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    sSLSocket.setEnabledCipherSuites((String[]) arrayList2.toArray(new String[arrayList2.size()]));
                }
            }
            this.f5159c = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return createSocket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10) {
        return createSocket(inetAddress.getHostAddress(), i10);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String str, int i10, InetAddress inetAddress, int i11) {
        return createSocket(str, i10);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress inetAddress, int i10, InetAddress inetAddress2, int i11) {
        return createSocket(inetAddress.getHostAddress(), i10);
    }
}
