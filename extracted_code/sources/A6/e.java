package A6;

import A.s0;
import android.os.StrictMode;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class e implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final File f665a;

    /* renamed from: b, reason: collision with root package name */
    public final File f666b;

    /* renamed from: c, reason: collision with root package name */
    public final File f667c;

    /* renamed from: d, reason: collision with root package name */
    public final File f668d;

    /* renamed from: f, reason: collision with root package name */
    public final long f670f;

    /* renamed from: i, reason: collision with root package name */
    public BufferedWriter f673i;

    /* renamed from: k, reason: collision with root package name */
    public int f675k;

    /* renamed from: h, reason: collision with root package name */
    public long f672h = 0;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f674j = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: l, reason: collision with root package name */
    public long f676l = 0;
    public final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue(), new b());
    public final a n = new a(0, this);

    /* renamed from: e, reason: collision with root package name */
    public final int f669e = 1;

    /* renamed from: g, reason: collision with root package name */
    public final int f671g = 1;

    public e(File file, long j10) {
        this.f665a = file;
        this.f666b = new File(file, "journal");
        this.f667c = new File(file, "journal.tmp");
        this.f668d = new File(file, "journal.bkp");
        this.f670f = j10;
    }

    public static void a(e eVar, c cVar, boolean z5) {
        synchronized (eVar) {
            d dVar = (d) cVar.f655b;
            if (dVar.f663f != cVar) {
                throw new IllegalStateException();
            }
            if (z5 && !dVar.f662e) {
                for (int i10 = 0; i10 < eVar.f671g; i10++) {
                    if (!((boolean[]) cVar.f656c)[i10]) {
                        cVar.a();
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                    }
                    if (!dVar.f661d[i10].exists()) {
                        cVar.a();
                        return;
                    }
                }
            }
            for (int i11 = 0; i11 < eVar.f671g; i11++) {
                File file = dVar.f661d[i11];
                if (!z5) {
                    c(file);
                } else if (file.exists()) {
                    File file2 = dVar.f660c[i11];
                    file.renameTo(file2);
                    long j10 = dVar.f659b[i11];
                    long length = file2.length();
                    dVar.f659b[i11] = length;
                    eVar.f672h = (eVar.f672h - j10) + length;
                }
            }
            eVar.f675k++;
            dVar.f663f = null;
            if (dVar.f662e || z5) {
                dVar.f662e = true;
                eVar.f673i.append((CharSequence) "CLEAN");
                eVar.f673i.append(' ');
                eVar.f673i.append((CharSequence) dVar.f658a);
                eVar.f673i.append((CharSequence) dVar.a());
                eVar.f673i.append('\n');
                if (z5) {
                    eVar.f676l++;
                }
            } else {
                eVar.f674j.remove(dVar.f658a);
                eVar.f673i.append((CharSequence) "REMOVE");
                eVar.f673i.append(' ');
                eVar.f673i.append((CharSequence) dVar.f658a);
                eVar.f673i.append('\n');
            }
            e(eVar.f673i);
            if (eVar.f672h > eVar.f670f || eVar.g()) {
                eVar.m.submit(eVar.n);
            }
        }
    }

    public static void b(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.close();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static void c(File file) {
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
    }

    public static void e(BufferedWriter bufferedWriter) {
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitUnbufferedIo().build());
        try {
            bufferedWriter.flush();
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }

    public static e h(File file, long j10) {
        if (j10 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        File file2 = new File(file, "journal.bkp");
        if (file2.exists()) {
            File file3 = new File(file, "journal");
            if (file3.exists()) {
                file2.delete();
            } else {
                m(file2, file3, false);
            }
        }
        e eVar = new e(file, j10);
        if (eVar.f666b.exists()) {
            try {
                eVar.j();
                eVar.i();
                return eVar;
            } catch (IOException e10) {
                System.out.println("DiskLruCache " + file + " is corrupt: " + e10.getMessage() + ", removing");
                eVar.close();
                h.a(eVar.f665a);
            }
        }
        file.mkdirs();
        e eVar2 = new e(file, j10);
        eVar2.l();
        return eVar2;
    }

    public static void m(File file, File file2, boolean z5) {
        if (z5) {
            c(file2);
        }
        if (!file.renameTo(file2)) {
            throw new IOException();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        try {
            if (this.f673i == null) {
                return;
            }
            Iterator it = new ArrayList(this.f674j.values()).iterator();
            while (it.hasNext()) {
                c cVar = ((d) it.next()).f663f;
                if (cVar != null) {
                    cVar.a();
                }
            }
            o();
            b(this.f673i);
            this.f673i = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final c d(String str) {
        synchronized (this) {
            try {
                if (this.f673i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                d dVar = (d) this.f674j.get(str);
                if (dVar == null) {
                    dVar = new d(this, str);
                    this.f674j.put(str, dVar);
                } else if (dVar.f663f != null) {
                    return null;
                }
                c cVar = new c(this, dVar);
                dVar.f663f = cVar;
                this.f673i.append((CharSequence) "DIRTY");
                this.f673i.append(' ');
                this.f673i.append((CharSequence) str);
                this.f673i.append('\n');
                e(this.f673i);
                return cVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final synchronized s0 f(String str) {
        if (this.f673i == null) {
            throw new IllegalStateException("cache is closed");
        }
        d dVar = (d) this.f674j.get(str);
        if (dVar == null) {
            return null;
        }
        if (!dVar.f662e) {
            return null;
        }
        for (File file : dVar.f660c) {
            if (!file.exists()) {
                return null;
            }
        }
        this.f675k++;
        this.f673i.append((CharSequence) "READ");
        this.f673i.append(' ');
        this.f673i.append((CharSequence) str);
        this.f673i.append('\n');
        if (g()) {
            this.m.submit(this.n);
        }
        return new s0(2, dVar.f660c);
    }

    public final boolean g() {
        int i10 = this.f675k;
        return i10 >= 2000 && i10 >= this.f674j.size();
    }

    public final void i() {
        c(this.f667c);
        Iterator it = this.f674j.values().iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            c cVar = dVar.f663f;
            int i10 = this.f671g;
            int i11 = 0;
            if (cVar == null) {
                while (i11 < i10) {
                    this.f672h += dVar.f659b[i11];
                    i11++;
                }
            } else {
                dVar.f663f = null;
                while (i11 < i10) {
                    c(dVar.f660c[i11]);
                    c(dVar.f661d[i11]);
                    i11++;
                }
                it.remove();
            }
        }
    }

    public final void j() {
        File file = this.f666b;
        g gVar = new g(new FileInputStream(file), h.f683a);
        try {
            String a2 = gVar.a();
            String a10 = gVar.a();
            String a11 = gVar.a();
            String a12 = gVar.a();
            String a13 = gVar.a();
            if (!"libcore.io.DiskLruCache".equals(a2) || !"1".equals(a10) || !Integer.toString(this.f669e).equals(a11) || !Integer.toString(this.f671g).equals(a12) || !"".equals(a13)) {
                throw new IOException("unexpected journal header: [" + a2 + ", " + a10 + ", " + a12 + ", " + a13 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    k(gVar.a());
                    i10++;
                } catch (EOFException unused) {
                    this.f675k = i10 - this.f674j.size();
                    if (gVar.f682e == -1) {
                        l();
                    } else {
                        this.f673i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file, true), h.f683a));
                    }
                    try {
                        gVar.close();
                        return;
                    } catch (RuntimeException e10) {
                        throw e10;
                    } catch (Exception unused2) {
                        return;
                    }
                }
            }
        } catch (Throwable th2) {
            try {
                gVar.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    public final void k(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf == -1) {
            throw new IOException("unexpected journal line: ".concat(str));
        }
        int i10 = indexOf + 1;
        int indexOf2 = str.indexOf(32, i10);
        LinkedHashMap linkedHashMap = this.f674j;
        if (indexOf2 == -1) {
            substring = str.substring(i10);
            if (indexOf == 6 && str.startsWith("REMOVE")) {
                linkedHashMap.remove(substring);
                return;
            }
        } else {
            substring = str.substring(i10, indexOf2);
        }
        d dVar = (d) linkedHashMap.get(substring);
        if (dVar == null) {
            dVar = new d(this, substring);
            linkedHashMap.put(substring, dVar);
        }
        if (indexOf2 == -1 || indexOf != 5 || !str.startsWith("CLEAN")) {
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                dVar.f663f = new c(this, dVar);
                return;
            } else {
                if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        String[] split = str.substring(indexOf2 + 1).split(" ");
        dVar.f662e = true;
        dVar.f663f = null;
        if (split.length != dVar.f664g.f671g) {
            throw new IOException("unexpected journal line: " + Arrays.toString(split));
        }
        for (int i11 = 0; i11 < split.length; i11++) {
            try {
                dVar.f659b[i11] = Long.parseLong(split[i11]);
            } catch (NumberFormatException unused) {
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            }
        }
    }

    public final synchronized void l() {
        try {
            BufferedWriter bufferedWriter = this.f673i;
            if (bufferedWriter != null) {
                b(bufferedWriter);
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f667c), h.f683a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f669e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f671g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (d dVar : this.f674j.values()) {
                    if (dVar.f663f != null) {
                        bufferedWriter2.write("DIRTY " + dVar.f658a + '\n');
                    } else {
                        bufferedWriter2.write("CLEAN " + dVar.f658a + dVar.a() + '\n');
                    }
                }
                b(bufferedWriter2);
                if (this.f666b.exists()) {
                    m(this.f666b, this.f668d, true);
                }
                m(this.f667c, this.f666b, false);
                this.f668d.delete();
                this.f673i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f666b, true), h.f683a));
            } catch (Throwable th2) {
                b(bufferedWriter2);
                throw th2;
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final void o() {
        while (this.f672h > this.f670f) {
            String str = (String) ((Map.Entry) this.f674j.entrySet().iterator().next()).getKey();
            synchronized (this) {
                try {
                    if (this.f673i == null) {
                        throw new IllegalStateException("cache is closed");
                    }
                    d dVar = (d) this.f674j.get(str);
                    if (dVar != null && dVar.f663f == null) {
                        for (int i10 = 0; i10 < this.f671g; i10++) {
                            File file = dVar.f660c[i10];
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j10 = this.f672h;
                            long[] jArr = dVar.f659b;
                            this.f672h = j10 - jArr[i10];
                            jArr[i10] = 0;
                        }
                        this.f675k++;
                        this.f673i.append((CharSequence) "REMOVE");
                        this.f673i.append(' ');
                        this.f673i.append((CharSequence) str);
                        this.f673i.append('\n');
                        this.f674j.remove(str);
                        if (g()) {
                            this.m.submit(this.n);
                        }
                    }
                } finally {
                }
            }
        }
    }
}
