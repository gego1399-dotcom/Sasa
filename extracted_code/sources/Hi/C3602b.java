package hi;

import F2.InterfaceC0374g;
import G2.w;
import android.content.Context;
import android.net.Uri;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: hi.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3602b {

    /* renamed from: c, reason: collision with root package name */
    public static C3602b f46388c;

    /* renamed from: d, reason: collision with root package name */
    public static final ExecutorService f46389d = Executors.newSingleThreadExecutor();

    /* renamed from: a, reason: collision with root package name */
    public final G2.e f46390a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f46391b = Collections.synchronizedSet(new HashSet());

    public C3602b(Context context) {
        Context applicationContext = context.getApplicationContext();
        w wVar = new w(new File(applicationContext.getCacheDir(), "exo_hls_cache"), new G2.t(104857600L), new E2.c(applicationContext));
        F2.m mVar = new F2.m(applicationContext);
        G2.e eVar = new G2.e();
        eVar.f5473a = wVar;
        eVar.f5476d = mVar;
        this.f46390a = eVar;
    }

    public static String a(String str, G2.e eVar) {
        InterfaceC0374g interfaceC0374g = eVar.f5476d;
        G2.f b7 = eVar.b(interfaceC0374g != null ? interfaceC0374g.a() : null, 0);
        try {
            b7.d(new F2.l(Uri.parse(str)));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
            while (true) {
                int read = b7.read(bArr, 0, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
                if (read == -1) {
                    String byteArrayOutputStream2 = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                    b7.close();
                    return byteArrayOutputStream2;
                }
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            }
        } catch (Throwable th2) {
            b7.close();
            throw th2;
        }
    }

    public static ArrayList b(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        for (String str3 : str.split("\n")) {
            String trim = str3.trim();
            if (!trim.startsWith("#") && trim.contains(".m3u8")) {
                arrayList.add(e(str2, trim));
            }
        }
        return arrayList;
    }

    public static synchronized C3602b c(Context context) {
        C3602b c3602b;
        synchronized (C3602b.class) {
            try {
                if (f46388c == null) {
                    f46388c = new C3602b(context);
                }
                c3602b = f46388c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3602b;
    }

    public static void d(String str, G2.e eVar, Long l10) {
        G2.j jVar;
        String a2 = a(str, eVar);
        ArrayList arrayList = new ArrayList();
        for (String str2 : a2.split("\n")) {
            String trim = str2.trim();
            if (!trim.isEmpty() && !trim.startsWith("#")) {
                Uri parse = Uri.parse(trim);
                if (!parse.isAbsolute()) {
                    parse = Uri.parse(e(str, trim));
                }
                arrayList.add(parse);
                if (arrayList.size() == l10.longValue()) {
                    break;
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            String uri2 = uri.toString();
            G2.b bVar = eVar.f5473a;
            if (bVar == null || (jVar = (G2.j) ((w) bVar).i(uri2).stream().filter(new Cg.a(5)).findFirst().orElse(null)) == null || !jVar.f5503d) {
                F2.l lVar = new F2.l(uri);
                InterfaceC0374g interfaceC0374g = eVar.f5476d;
                G2.f b7 = eVar.b(interfaceC0374g != null ? interfaceC0374g.a() : null, 0);
                b7.d(lVar);
                while (b7.read(new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE], 0, JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != -1) {
                }
                b7.close();
            }
        }
    }

    public static String e(String str, String str2) {
        Uri parse = Uri.parse(str);
        List<String> subList = parse.getPathSegments().subList(0, r0.size() - 1);
        Uri.Builder path = parse.buildUpon().path(null);
        Iterator<String> it = subList.iterator();
        while (it.hasNext()) {
            path.appendPath(it.next());
        }
        path.appendEncodedPath(str2);
        return path.build().toString();
    }
}
