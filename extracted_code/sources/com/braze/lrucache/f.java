package com.braze.lrucache;

import com.braze.support.BrazeLogger;
import java.io.BufferedWriter;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class f {

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f24592o = Pattern.compile("[a-z0-9_-]{1,120}");

    /* renamed from: p, reason: collision with root package name */
    public static final String f24593p = BrazeLogger.getBrazeLogTag((Class<?>) f.class);

    /* renamed from: q, reason: collision with root package name */
    public static final b f24594q = new b();

    /* renamed from: a, reason: collision with root package name */
    public final File f24595a;

    /* renamed from: b, reason: collision with root package name */
    public final File f24596b;

    /* renamed from: c, reason: collision with root package name */
    public final File f24597c;

    /* renamed from: d, reason: collision with root package name */
    public final File f24598d;

    /* renamed from: i, reason: collision with root package name */
    public BufferedWriter f24603i;

    /* renamed from: k, reason: collision with root package name */
    public int f24605k;

    /* renamed from: h, reason: collision with root package name */
    public long f24602h = 0;

    /* renamed from: j, reason: collision with root package name */
    public final LinkedHashMap f24604j = new LinkedHashMap(0, 0.75f, true);

    /* renamed from: l, reason: collision with root package name */
    public long f24606l = 0;
    public final ThreadPoolExecutor m = new ThreadPoolExecutor(0, 1, 60, TimeUnit.SECONDS, new LinkedBlockingQueue());
    public final a n = new a(this);

    /* renamed from: e, reason: collision with root package name */
    public final int f24599e = 1;

    /* renamed from: g, reason: collision with root package name */
    public final int f24601g = 1;

    /* renamed from: f, reason: collision with root package name */
    public final long f24600f = 52428800;

    public f(File file) {
        this.f24595a = file;
        this.f24596b = new File(file, "journal");
        this.f24597c = new File(file, "journal.tmp");
        this.f24598d = new File(file, "journal.bkp");
    }

    public final d a(String str) {
        synchronized (this) {
            try {
                if (this.f24603i == null) {
                    throw new IllegalStateException("cache is closed");
                }
                if (!f24592o.matcher(str).matches()) {
                    throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
                }
                g gVar = (g) this.f24604j.get(str);
                if (gVar == null) {
                    gVar = new g(str, this.f24601g, this.f24595a);
                    this.f24604j.put(str, gVar);
                } else if (gVar.f24610d != null) {
                    return null;
                }
                d dVar = new d(this, gVar);
                gVar.f24610d = dVar;
                this.f24603i.write("DIRTY " + str + '\n');
                this.f24603i.flush();
                return dVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void b() {
        File file = this.f24597c;
        if (file.exists() && !file.delete()) {
            throw new IOException();
        }
        Iterator it = this.f24604j.values().iterator();
        while (it.hasNext()) {
            g gVar = (g) it.next();
            int i10 = 0;
            if (gVar.f24610d == null) {
                while (i10 < this.f24601g) {
                    this.f24602h += gVar.f24608b[i10];
                    i10++;
                }
            } else {
                gVar.f24610d = null;
                while (i10 < this.f24601g) {
                    File file2 = new File(gVar.f24612f, gVar.f24607a + "." + i10);
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    File a2 = gVar.a(i10);
                    if (a2.exists() && !a2.delete()) {
                        throw new IOException();
                    }
                    i10++;
                }
                it.remove();
            }
        }
    }

    public final void c() {
        i iVar = new i(new FileInputStream(this.f24596b), j.f24619a);
        try {
            String a2 = iVar.a();
            String a10 = iVar.a();
            String a11 = iVar.a();
            String a12 = iVar.a();
            String a13 = iVar.a();
            if (!"libcore.io.DiskLruCache".equals(a2) || !"1".equals(a10) || !Integer.toString(this.f24599e).equals(a11) || !Integer.toString(this.f24601g).equals(a12) || !"".equals(a13)) {
                throw new IOException("unexpected journal header: [" + a2 + ", " + a10 + ", " + a12 + ", " + a13 + "]");
            }
            int i10 = 0;
            while (true) {
                try {
                    c(iVar.a());
                    i10++;
                } catch (EOFException unused) {
                    this.f24605k = i10 - this.f24604j.size();
                    if (iVar.f24618e == -1) {
                        d();
                    } else {
                        this.f24603i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f24596b, true), j.f24619a));
                    }
                    try {
                        iVar.close();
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
                iVar.close();
            } catch (RuntimeException e11) {
                throw e11;
            } catch (Exception unused3) {
            }
            throw th2;
        }
    }

    public final synchronized void d() {
        try {
            BufferedWriter bufferedWriter = this.f24603i;
            if (bufferedWriter != null) {
                bufferedWriter.close();
            }
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f24597c), j.f24619a));
            try {
                bufferedWriter2.write("libcore.io.DiskLruCache");
                bufferedWriter2.write("\n");
                bufferedWriter2.write("1");
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f24599e));
                bufferedWriter2.write("\n");
                bufferedWriter2.write(Integer.toString(this.f24601g));
                bufferedWriter2.write("\n");
                bufferedWriter2.write("\n");
                for (g gVar : this.f24604j.values()) {
                    if (gVar.f24610d != null) {
                        bufferedWriter2.write("DIRTY " + gVar.f24607a + '\n');
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("CLEAN ");
                        sb2.append(gVar.f24607a);
                        StringBuilder sb3 = new StringBuilder();
                        for (long j10 : gVar.f24608b) {
                            sb3.append(' ');
                            sb3.append(j10);
                        }
                        sb2.append(sb3.toString());
                        sb2.append('\n');
                        bufferedWriter2.write(sb2.toString());
                    }
                }
                bufferedWriter2.close();
                if (this.f24596b.exists()) {
                    File file = this.f24596b;
                    File file2 = this.f24598d;
                    if (file2.exists() && !file2.delete()) {
                        throw new IOException();
                    }
                    if (!file.renameTo(file2)) {
                        throw new IOException();
                    }
                }
                if (!this.f24597c.renameTo(this.f24596b)) {
                    throw new IOException();
                }
                this.f24598d.delete();
                this.f24603i = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(this.f24596b, true), j.f24619a));
            } finally {
                try {
                    bufferedWriter2.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized void a(d dVar, boolean z5) {
        g gVar = dVar.f24587a;
        if (gVar.f24610d == dVar) {
            if (z5 && !gVar.f24609c) {
                for (int i10 = 0; i10 < this.f24601g; i10++) {
                    if (dVar.f24588b[i10]) {
                        if (!gVar.a(i10).exists()) {
                            dVar.f24590d.a(dVar, false);
                            return;
                        }
                    } else {
                        dVar.f24590d.a(dVar, false);
                        throw new IllegalStateException("Newly created entry didn't create value for index " + i10);
                    }
                }
            }
            for (int i11 = 0; i11 < this.f24601g; i11++) {
                File a2 = gVar.a(i11);
                if (z5) {
                    if (a2.exists()) {
                        File file = new File(gVar.f24612f, gVar.f24607a + "." + i11);
                        a2.renameTo(file);
                        long j10 = gVar.f24608b[i11];
                        long length = file.length();
                        gVar.f24608b[i11] = length;
                        this.f24602h = (this.f24602h - j10) + length;
                    }
                } else if (a2.exists() && !a2.delete()) {
                    throw new IOException();
                }
            }
            this.f24605k++;
            gVar.f24610d = null;
            if (gVar.f24609c | z5) {
                gVar.f24609c = true;
                BufferedWriter bufferedWriter = this.f24603i;
                StringBuilder sb2 = new StringBuilder("CLEAN ");
                sb2.append(gVar.f24607a);
                StringBuilder sb3 = new StringBuilder();
                for (long j11 : gVar.f24608b) {
                    sb3.append(' ');
                    sb3.append(j11);
                }
                sb2.append(sb3.toString());
                sb2.append('\n');
                bufferedWriter.write(sb2.toString());
                if (z5) {
                    this.f24606l++;
                }
            } else {
                this.f24604j.remove(gVar.f24607a);
                this.f24603i.write("REMOVE " + gVar.f24607a + '\n');
            }
            this.f24603i.flush();
            if (this.f24602h > this.f24600f || a()) {
                this.m.submit(this.n);
            }
            return;
        }
        throw new IllegalStateException();
    }

    public final synchronized e b(String str) {
        InputStream inputStream;
        if (this.f24603i != null) {
            if (f24592o.matcher(str).matches()) {
                g gVar = (g) this.f24604j.get(str);
                if (gVar == null) {
                    return null;
                }
                if (!gVar.f24609c) {
                    return null;
                }
                InputStream[] inputStreamArr = new InputStream[this.f24601g];
                for (int i10 = 0; i10 < this.f24601g; i10++) {
                    try {
                        inputStreamArr[i10] = new FileInputStream(new File(gVar.f24612f, gVar.f24607a + "." + i10));
                    } catch (FileNotFoundException unused) {
                        for (int i11 = 0; i11 < this.f24601g && (inputStream = inputStreamArr[i11]) != null; i11++) {
                            Charset charset = j.f24619a;
                            try {
                                inputStream.close();
                            } catch (RuntimeException e10) {
                                throw e10;
                            } catch (Exception unused2) {
                            }
                        }
                        return null;
                    }
                }
                this.f24605k++;
                this.f24603i.append((CharSequence) ("READ " + str + '\n'));
                if (a()) {
                    this.m.submit(this.n);
                }
                return new e(inputStreamArr);
            }
            throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
        }
        throw new IllegalStateException("cache is closed");
    }

    public final void c(String str) {
        String substring;
        int indexOf = str.indexOf(32);
        if (indexOf != -1) {
            int i10 = indexOf + 1;
            int indexOf2 = str.indexOf(32, i10);
            if (indexOf2 == -1) {
                substring = str.substring(i10);
                if (indexOf == 6 && str.startsWith("REMOVE")) {
                    this.f24604j.remove(substring);
                    return;
                }
            } else {
                substring = str.substring(i10, indexOf2);
            }
            g gVar = (g) this.f24604j.get(substring);
            if (gVar == null) {
                gVar = new g(substring, this.f24601g, this.f24595a);
                this.f24604j.put(substring, gVar);
            }
            if (indexOf2 != -1 && indexOf == 5 && str.startsWith("CLEAN")) {
                String[] split = str.substring(indexOf2 + 1).split(" ");
                gVar.f24609c = true;
                gVar.f24610d = null;
                if (split.length == gVar.f24611e) {
                    for (int i11 = 0; i11 < split.length; i11++) {
                        try {
                            gVar.f24608b[i11] = Long.parseLong(split[i11]);
                        } catch (NumberFormatException unused) {
                            throw new IOException("unexpected journal line: " + Arrays.toString(split));
                        }
                    }
                    return;
                }
                throw new IOException("unexpected journal line: " + Arrays.toString(split));
            }
            if (indexOf2 == -1 && indexOf == 5 && str.startsWith("DIRTY")) {
                gVar.f24610d = new d(this, gVar);
                return;
            } else {
                if (indexOf2 != -1 || indexOf != 4 || !str.startsWith("READ")) {
                    throw new IOException("unexpected journal line: ".concat(str));
                }
                return;
            }
        }
        throw new IOException("unexpected journal line: ".concat(str));
    }

    public final synchronized void d(String str) {
        try {
            if (this.f24603i != null) {
                if (f24592o.matcher(str).matches()) {
                    g gVar = (g) this.f24604j.get(str);
                    if (gVar != null && gVar.f24610d == null) {
                        for (int i10 = 0; i10 < this.f24601g; i10++) {
                            File file = new File(gVar.f24612f, gVar.f24607a + "." + i10);
                            if (file.exists() && !file.delete()) {
                                throw new IOException("failed to delete " + file);
                            }
                            long j10 = this.f24602h;
                            long[] jArr = gVar.f24608b;
                            this.f24602h = j10 - jArr[i10];
                            jArr[i10] = 0;
                        }
                        this.f24605k++;
                        this.f24603i.append((CharSequence) ("REMOVE " + str + '\n'));
                        this.f24604j.remove(str);
                        if (a()) {
                            this.m.submit(this.n);
                        }
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("keys must match regex [a-z0-9_-]{1,120}: \"" + str + "\"");
            }
            throw new IllegalStateException("cache is closed");
        } finally {
        }
    }

    public final boolean a() {
        int i10 = this.f24605k;
        return i10 >= 2000 && i10 >= this.f24604j.size();
    }
}
