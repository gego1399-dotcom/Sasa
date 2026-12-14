package Ud;

import A.B;
import B5.I;
import Na.M;
import Od.i;
import Rd.Q0;
import Wd.d;
import android.util.Log;
import com.adjust.sdk.Constants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NavigableSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final Charset f16211e = Charset.forName(Constants.ENCODING);

    /* renamed from: f, reason: collision with root package name */
    public static final int f16212f = 15;

    /* renamed from: g, reason: collision with root package name */
    public static final Sd.c f16213g = new Sd.c();

    /* renamed from: h, reason: collision with root package name */
    public static final O1.b f16214h = new O1.b(4);

    /* renamed from: i, reason: collision with root package name */
    public static final M f16215i = new M(6);

    /* renamed from: a, reason: collision with root package name */
    public final AtomicInteger f16216a = new AtomicInteger(0);

    /* renamed from: b, reason: collision with root package name */
    public final c f16217b;

    /* renamed from: c, reason: collision with root package name */
    public final d f16218c;

    /* renamed from: d, reason: collision with root package name */
    public final i f16219d;

    public a(c cVar, d dVar, i iVar) {
        this.f16217b = cVar;
        this.f16218c = dVar;
        this.f16219d = iVar;
    }

    public static void a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
    }

    public static String e(File file) {
        byte[] bArr = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read <= 0) {
                    String str = new String(byteArrayOutputStream.toByteArray(), f16211e);
                    fileInputStream.close();
                    return str;
                }
                byteArrayOutputStream.write(bArr, 0, read);
            } catch (Throwable th2) {
                try {
                    fileInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }

    public static void f(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), f16211e);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th2) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        c cVar = this.f16217b;
        arrayList.addAll(c.u(((File) cVar.f16228g).listFiles()));
        arrayList.addAll(c.u(((File) cVar.f16229h).listFiles()));
        O1.b bVar = f16214h;
        Collections.sort(arrayList, bVar);
        List u = c.u(((File) cVar.f16227f).listFiles());
        Collections.sort(u, bVar);
        arrayList.addAll(u);
        return arrayList;
    }

    public final NavigableSet c() {
        return new TreeSet(c.u(((File) this.f16217b.f16226e).list())).descendingSet();
    }

    public final void d(Q0 q02, String str, boolean z5) {
        c cVar = this.f16217b;
        int i10 = this.f16218c.b().f17980a.f6527a;
        f16213g.getClass();
        try {
            f(cVar.n(str, B.m("event", String.format(Locale.US, "%010d", Integer.valueOf(this.f16216a.getAndIncrement())), z5 ? "_" : "")), Sd.c.f15087a.j(q02));
        } catch (IOException e10) {
            Log.w("FirebaseCrashlytics", "Could not persist event for session " + str, e10);
        }
        I i11 = new I(3);
        cVar.getClass();
        File file = new File((File) cVar.f16226e, str);
        file.mkdirs();
        List<File> u = c.u(file.listFiles(i11));
        Collections.sort(u, new I3.d(12));
        int size = u.size();
        for (File file2 : u) {
            if (size <= i10) {
                return;
            }
            c.s(file2);
            size--;
        }
    }
}
