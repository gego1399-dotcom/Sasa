package f4;

import A.B;
import android.content.Context;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* renamed from: f4.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3277g {

    /* renamed from: a, reason: collision with root package name */
    public static final byte[] f44560a = {112, 114, 111, 0};

    /* renamed from: b, reason: collision with root package name */
    public static final byte[] f44561b = {112, 114, 109, 0};

    /* renamed from: c, reason: collision with root package name */
    public static final byte[] f44562c = {48, 49, 53, 0};

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f44563d = {48, 49, 48, 0};

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f44564e = {48, 48, 57, 0};

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f44565f = {48, 48, 53, 0};

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f44566g = {48, 48, 49, 0};

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f44567h = {48, 48, 49, 0};

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f44568i = {48, 48, 50, 0};

    public static byte[] a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th2) {
            deflater.end();
            throw th2;
        }
    }

    public static byte[] b(C3272b[] c3272bArr, byte[] bArr) {
        int i10 = 0;
        int i11 = 0;
        for (C3272b c3272b : c3272bArr) {
            i11 += ((((c3272b.f44555g * 2) + 7) & (-8)) / 8) + (c3272b.f44553e * 2) + e(bArr, c3272b.f44549a, c3272b.f44550b).getBytes(StandardCharsets.UTF_8).length + 16 + c3272b.f44554f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i11);
        if (Arrays.equals(bArr, f44564e)) {
            int length = c3272bArr.length;
            while (i10 < length) {
                C3272b c3272b2 = c3272bArr[i10];
                q(byteArrayOutputStream, c3272b2, e(bArr, c3272b2.f44549a, c3272b2.f44550b));
                p(byteArrayOutputStream, c3272b2);
                i10++;
            }
        } else {
            for (C3272b c3272b3 : c3272bArr) {
                q(byteArrayOutputStream, c3272b3, e(bArr, c3272b3.f44549a, c3272b3.f44550b));
            }
            int length2 = c3272bArr.length;
            while (i10 < length2) {
                p(byteArrayOutputStream, c3272bArr[i10]);
                i10++;
            }
        }
        if (byteArrayOutputStream.size() == i11) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i11);
    }

    public static boolean c(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return false;
        }
        boolean z5 = true;
        for (File file2 : listFiles) {
            z5 = c(file2) && z5;
        }
        return z5;
    }

    public static void d(Context context, Zg.a aVar) {
        if (c(Build.VERSION.SDK_INT >= 34 ? context.createDeviceProtectedStorageContext().getCacheDir() : context.createDeviceProtectedStorageContext().getCodeCacheDir())) {
            aVar.d(14, null);
        } else {
            aVar.d(15, null);
        }
    }

    public static String e(byte[] bArr, String str, String str2) {
        byte[] bArr2 = f44566g;
        boolean equals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = f44565f;
        String str3 = (equals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(str3)) {
                return str2.replace(":", "!");
            }
            if (":".equals(str3)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(str3)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(str3)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return B.q(j0.f.m(str), (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static byte[] f(int i10, InputStream inputStream) {
        byte[] bArr = new byte[i10];
        int i11 = 0;
        while (i11 < i10) {
            int read = inputStream.read(bArr, i11, i10 - i11);
            if (read < 0) {
                throw new IllegalStateException(j0.f.f(i10, "Not enough bytes to read: "));
            }
            i11 += read;
        }
        return bArr;
    }

    public static int[] g(ByteArrayInputStream byteArrayInputStream, int i10) {
        int[] iArr = new int[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 += (int) m(2, byteArrayInputStream);
            iArr[i12] = i11;
        }
        return iArr;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if (r0.finished() == false) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006a, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] h(java.io.FileInputStream r8, int r9, int r10) {
        /*
            java.util.zip.Inflater r0 = new java.util.zip.Inflater
            r0.<init>()
            byte[] r1 = new byte[r10]     // Catch: java.lang.Throwable -> L2e
            r2 = 2048(0x800, float:2.87E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            r4 = r3
            r5 = r4
        Le:
            boolean r6 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            boolean r6 = r0.needsDictionary()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            if (r4 >= r9) goto L57
            int r6 = r8.read(r2)     // Catch: java.lang.Throwable -> L2e
            if (r6 < 0) goto L3b
            r0.setInput(r2, r3, r6)     // Catch: java.lang.Throwable -> L2e
            int r7 = r10 - r5
            int r7 = r0.inflate(r1, r5, r7)     // Catch: java.lang.Throwable -> L2e java.util.zip.DataFormatException -> L30
            int r5 = r5 + r7
            int r4 = r4 + r6
            goto Le
        L2e:
            r8 = move-exception
            goto L8a
        L30:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L3b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Invalid zip data. Stream ended after $totalBytesRead bytes. Expected "
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " bytes"
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L57:
            if (r4 != r9) goto L6b
            boolean r8 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r8 == 0) goto L63
            r0.end()
            return r1
        L63:
            java.lang.String r8 = "Inflater did not finish"
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L6b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Didn't read enough bytes during decompression. expected="
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " actual="
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            r8.append(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L8a:
            r0.end()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.AbstractC3277g.h(java.io.FileInputStream, int, int):byte[]");
    }

    public static C3272b[] i(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, C3272b[] c3272bArr) {
        byte[] bArr3 = f44567h;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, f44568i)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int m = (int) m(2, fileInputStream);
            byte[] h6 = h(fileInputStream, (int) m(4, fileInputStream), (int) m(4, fileInputStream));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h6);
            try {
                C3272b[] k10 = k(byteArrayInputStream, bArr2, m, c3272bArr);
                byteArrayInputStream.close();
                return k10;
            } catch (Throwable th2) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        }
        if (Arrays.equals(f44562c, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int m6 = (int) m(1, fileInputStream);
        byte[] h10 = h(fileInputStream, (int) m(4, fileInputStream), (int) m(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(h10);
        try {
            C3272b[] j10 = j(byteArrayInputStream2, m6, c3272bArr);
            byteArrayInputStream2.close();
            return j10;
        } catch (Throwable th4) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    public static C3272b[] j(ByteArrayInputStream byteArrayInputStream, int i10, C3272b[] c3272bArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C3272b[0];
        }
        if (i10 != c3272bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i10];
        int[] iArr = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            int m = (int) m(2, byteArrayInputStream);
            iArr[i11] = (int) m(2, byteArrayInputStream);
            strArr[i11] = new String(f(m, byteArrayInputStream), StandardCharsets.UTF_8);
        }
        for (int i12 = 0; i12 < i10; i12++) {
            C3272b c3272b = c3272bArr[i12];
            if (!c3272b.f44550b.equals(strArr[i12])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i13 = iArr[i12];
            c3272b.f44553e = i13;
            c3272b.f44556h = g(byteArrayInputStream, i13);
        }
        return c3272bArr;
    }

    public static C3272b[] k(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i10, C3272b[] c3272bArr) {
        if (byteArrayInputStream.available() == 0) {
            return new C3272b[0];
        }
        if (i10 != c3272bArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            m(2, byteArrayInputStream);
            String str = new String(f((int) m(2, byteArrayInputStream), byteArrayInputStream), StandardCharsets.UTF_8);
            long m = m(4, byteArrayInputStream);
            int m6 = (int) m(2, byteArrayInputStream);
            C3272b c3272b = null;
            if (c3272bArr.length > 0) {
                int indexOf = str.indexOf("!");
                if (indexOf < 0) {
                    indexOf = str.indexOf(":");
                }
                String substring = indexOf > 0 ? str.substring(indexOf + 1) : str;
                int i12 = 0;
                while (true) {
                    if (i12 >= c3272bArr.length) {
                        break;
                    }
                    if (c3272bArr[i12].f44550b.equals(substring)) {
                        c3272b = c3272bArr[i12];
                        break;
                    }
                    i12++;
                }
            }
            if (c3272b == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            c3272b.f44552d = m;
            int[] g8 = g(byteArrayInputStream, m6);
            if (Arrays.equals(bArr, f44566g)) {
                c3272b.f44553e = m6;
                c3272b.f44556h = g8;
            }
        }
        return c3272bArr;
    }

    public static C3272b[] l(FileInputStream fileInputStream, byte[] bArr, String str) {
        if (!Arrays.equals(bArr, f44563d)) {
            throw new IllegalStateException("Unsupported version");
        }
        int m = (int) m(1, fileInputStream);
        byte[] h6 = h(fileInputStream, (int) m(4, fileInputStream), (int) m(4, fileInputStream));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(h6);
        try {
            C3272b[] n = n(byteArrayInputStream, str, m);
            byteArrayInputStream.close();
            return n;
        } catch (Throwable th2) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static long m(int i10, InputStream inputStream) {
        byte[] f6 = f(i10, inputStream);
        long j10 = 0;
        for (int i11 = 0; i11 < i10; i11++) {
            j10 += (f6[i11] & 255) << (i11 * 8);
        }
        return j10;
    }

    public static C3272b[] n(ByteArrayInputStream byteArrayInputStream, String str, int i10) {
        int i11 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new C3272b[0];
        }
        C3272b[] c3272bArr = new C3272b[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            int m = (int) m(2, byteArrayInputStream);
            int m6 = (int) m(2, byteArrayInputStream);
            c3272bArr[i12] = new C3272b(str, new String(f(m, byteArrayInputStream), StandardCharsets.UTF_8), m(4, byteArrayInputStream), m6, (int) m(4, byteArrayInputStream), (int) m(4, byteArrayInputStream), new int[m6], new TreeMap());
        }
        int i13 = 0;
        while (i13 < i10) {
            C3272b c3272b = c3272bArr[i13];
            int available = byteArrayInputStream.available();
            int i14 = c3272b.f44554f;
            int i15 = c3272b.f44555g;
            TreeMap treeMap = c3272b.f44557i;
            int i16 = available - i14;
            int i17 = i11;
            while (byteArrayInputStream.available() > i16) {
                i17 += (int) m(2, byteArrayInputStream);
                treeMap.put(Integer.valueOf(i17), 1);
                int m8 = (int) m(2, byteArrayInputStream);
                while (m8 > 0) {
                    m(2, byteArrayInputStream);
                    int m10 = (int) m(1, byteArrayInputStream);
                    if (m10 != 6 && m10 != 7) {
                        while (m10 > 0) {
                            m(1, byteArrayInputStream);
                            int i18 = i11;
                            int i19 = i13;
                            for (int m11 = (int) m(1, byteArrayInputStream); m11 > 0; m11--) {
                                m(2, byteArrayInputStream);
                            }
                            m10--;
                            i11 = i18;
                            i13 = i19;
                        }
                    }
                    m8--;
                    i11 = i11;
                    i13 = i13;
                }
            }
            int i20 = i11;
            int i21 = i13;
            if (byteArrayInputStream.available() != i16) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            c3272b.f44556h = g(byteArrayInputStream, c3272b.f44553e);
            BitSet valueOf = BitSet.valueOf(f((((i15 * 2) + 7) & (-8)) / 8, byteArrayInputStream));
            for (int i22 = i20; i22 < i15; i22++) {
                int i23 = valueOf.get(i22) ? 2 : i20;
                if (valueOf.get(i22 + i15)) {
                    i23 |= 4;
                }
                if (i23 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i22));
                    if (num == null) {
                        num = Integer.valueOf(i20);
                    }
                    treeMap.put(Integer.valueOf(i22), Integer.valueOf(i23 | num.intValue()));
                }
            }
            i13 = i21 + 1;
            i11 = i20;
        }
        return c3272bArr;
    }

    /* JADX WARN: Finally extract failed */
    public static boolean o(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, C3272b[] c3272bArr) {
        long j10;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = f44562c;
        int i10 = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = f44563d;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] b7 = b(c3272bArr, bArr3);
                t(byteArrayOutputStream, c3272bArr.length, 1);
                t(byteArrayOutputStream, b7.length, 4);
                byte[] a2 = a(b7);
                t(byteArrayOutputStream, a2.length, 4);
                byteArrayOutputStream.write(a2);
                return true;
            }
            byte[] bArr4 = f44565f;
            if (Arrays.equals(bArr, bArr4)) {
                t(byteArrayOutputStream, c3272bArr.length, 1);
                for (C3272b c3272b : c3272bArr) {
                    int size = c3272b.f44557i.size() * 4;
                    String e10 = e(bArr4, c3272b.f44549a, c3272b.f44550b);
                    Charset charset = StandardCharsets.UTF_8;
                    u(byteArrayOutputStream, e10.getBytes(charset).length);
                    u(byteArrayOutputStream, c3272b.f44556h.length);
                    t(byteArrayOutputStream, size, 4);
                    t(byteArrayOutputStream, c3272b.f44551c, 4);
                    byteArrayOutputStream.write(e10.getBytes(charset));
                    Iterator it = c3272b.f44557i.keySet().iterator();
                    while (it.hasNext()) {
                        u(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        u(byteArrayOutputStream, 0);
                    }
                    for (int i11 : c3272b.f44556h) {
                        u(byteArrayOutputStream, i11);
                    }
                }
                return true;
            }
            byte[] bArr5 = f44564e;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] b8 = b(c3272bArr, bArr5);
                t(byteArrayOutputStream, c3272bArr.length, 1);
                t(byteArrayOutputStream, b8.length, 4);
                byte[] a10 = a(b8);
                t(byteArrayOutputStream, a10.length, 4);
                byteArrayOutputStream.write(a10);
                return true;
            }
            byte[] bArr6 = f44566g;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            u(byteArrayOutputStream, c3272bArr.length);
            for (C3272b c3272b2 : c3272bArr) {
                String str = c3272b2.f44549a;
                TreeMap treeMap = c3272b2.f44557i;
                String e11 = e(bArr6, str, c3272b2.f44550b);
                Charset charset2 = StandardCharsets.UTF_8;
                u(byteArrayOutputStream, e11.getBytes(charset2).length);
                u(byteArrayOutputStream, treeMap.size());
                u(byteArrayOutputStream, c3272b2.f44556h.length);
                t(byteArrayOutputStream, c3272b2.f44551c, 4);
                byteArrayOutputStream.write(e11.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    u(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i12 : c3272b2.f44556h) {
                    u(byteArrayOutputStream, i12);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            u(byteArrayOutputStream2, c3272bArr.length);
            int i13 = 2;
            int i14 = 2;
            for (C3272b c3272b3 : c3272bArr) {
                t(byteArrayOutputStream2, c3272b3.f44551c, 4);
                t(byteArrayOutputStream2, c3272b3.f44552d, 4);
                t(byteArrayOutputStream2, c3272b3.f44555g, 4);
                String e12 = e(bArr2, c3272b3.f44549a, c3272b3.f44550b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = e12.getBytes(charset3).length;
                u(byteArrayOutputStream2, length2);
                i14 = i14 + 14 + length2;
                byteArrayOutputStream2.write(e12.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i14 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i14 + ", does not match actual size " + byteArray.length);
            }
            k kVar = new k(1, byteArray, false);
            byteArrayOutputStream2.close();
            arrayList2.add(kVar);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i15 = 0;
            int i16 = 0;
            while (i15 < c3272bArr.length) {
                try {
                    C3272b c3272b4 = c3272bArr[i15];
                    u(byteArrayOutputStream3, i15);
                    u(byteArrayOutputStream3, c3272b4.f44553e);
                    i16 = i16 + 4 + (c3272b4.f44553e * i13);
                    int[] iArr = c3272b4.f44556h;
                    int length3 = iArr.length;
                    int i17 = i10;
                    int i18 = i13;
                    int i19 = i17;
                    while (i19 < length3) {
                        int i20 = iArr[i19];
                        u(byteArrayOutputStream3, i20 - i17);
                        i19++;
                        i17 = i20;
                    }
                    i15++;
                    i13 = i18;
                    i10 = 0;
                } catch (Throwable th2) {
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i16 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i16 + ", does not match actual size " + byteArray2.length);
            }
            k kVar2 = new k(3, byteArray2, true);
            byteArrayOutputStream3.close();
            arrayList2.add(kVar2);
            byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i21 = 0;
            int i22 = 0;
            while (i21 < c3272bArr.length) {
                try {
                    C3272b c3272b5 = c3272bArr[i21];
                    Iterator it3 = c3272b5.f44557i.entrySet().iterator();
                    int i23 = 0;
                    while (it3.hasNext()) {
                        i23 |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
                    try {
                        r(byteArrayOutputStream4, i23, c3272b5);
                        byte[] byteArray3 = byteArrayOutputStream4.toByteArray();
                        byteArrayOutputStream4.close();
                        byteArrayOutputStream4 = new ByteArrayOutputStream();
                        try {
                            s(byteArrayOutputStream4, c3272b5);
                            byte[] byteArray4 = byteArrayOutputStream4.toByteArray();
                            byteArrayOutputStream4.close();
                            u(byteArrayOutputStream3, i21);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i24 = i22 + 6;
                            ArrayList arrayList4 = arrayList3;
                            t(byteArrayOutputStream3, length4, 4);
                            u(byteArrayOutputStream3, i23);
                            byteArrayOutputStream3.write(byteArray3);
                            byteArrayOutputStream3.write(byteArray4);
                            i22 = i24 + length4;
                            i21++;
                            arrayList3 = arrayList4;
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                    try {
                        byteArrayOutputStream3.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream3.toByteArray();
            if (i22 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i22 + ", does not match actual size " + byteArray5.length);
            }
            k kVar3 = new k(4, byteArray5, true);
            byteArrayOutputStream3.close();
            arrayList2.add(kVar3);
            long j11 = 4;
            long size2 = j11 + j11 + 4 + (arrayList2.size() * 16);
            t(byteArrayOutputStream, arrayList2.size(), 4);
            int i25 = 0;
            while (i25 < arrayList2.size()) {
                k kVar4 = (k) arrayList2.get(i25);
                int i26 = kVar4.f44576a;
                byte[] bArr7 = kVar4.f44577b;
                if (i26 == 1) {
                    j10 = 0;
                } else if (i26 == 2) {
                    j10 = 1;
                } else if (i26 == 3) {
                    j10 = 2;
                } else if (i26 == 4) {
                    j10 = 3;
                } else {
                    if (i26 != 5) {
                        throw null;
                    }
                    j10 = 4;
                }
                t(byteArrayOutputStream, j10, 4);
                t(byteArrayOutputStream, size2, 4);
                if (kVar4.f44578c) {
                    long length5 = bArr7.length;
                    byte[] a11 = a(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(a11);
                    t(byteArrayOutputStream, a11.length, 4);
                    t(byteArrayOutputStream, length5, 4);
                    length = a11.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    t(byteArrayOutputStream, bArr7.length, 4);
                    t(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += length;
                i25++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i27 = 0; i27 < arrayList6.size(); i27++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i27));
            }
            return true;
        } catch (Throwable th4) {
            try {
                byteArrayOutputStream2.close();
                throw th4;
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
                throw th4;
            }
        }
    }

    public static void p(ByteArrayOutputStream byteArrayOutputStream, C3272b c3272b) {
        s(byteArrayOutputStream, c3272b);
        int i10 = c3272b.f44555g;
        int[] iArr = c3272b.f44556h;
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = iArr[i11];
            u(byteArrayOutputStream, i13 - i12);
            i11++;
            i12 = i13;
        }
        byte[] bArr = new byte[(((i10 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : c3272b.f44557i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i14 = intValue / 8;
                bArr[i14] = (byte) (bArr[i14] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i15 = intValue + i10;
                int i16 = i15 / 8;
                bArr[i16] = (byte) ((1 << (i15 % 8)) | bArr[i16]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void q(ByteArrayOutputStream byteArrayOutputStream, C3272b c3272b, String str) {
        Charset charset = StandardCharsets.UTF_8;
        u(byteArrayOutputStream, str.getBytes(charset).length);
        u(byteArrayOutputStream, c3272b.f44553e);
        t(byteArrayOutputStream, c3272b.f44554f, 4);
        t(byteArrayOutputStream, c3272b.f44551c, 4);
        t(byteArrayOutputStream, c3272b.f44555g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void r(ByteArrayOutputStream byteArrayOutputStream, int i10, C3272b c3272b) {
        int i11 = c3272b.f44555g;
        byte[] bArr = new byte[(((Integer.bitCount(i10 & (-2)) * i11) + 7) & (-8)) / 8];
        for (Map.Entry entry : c3272b.f44557i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i12 = 0;
            for (int i13 = 1; i13 <= 4; i13 <<= 1) {
                if (i13 != 1 && (i13 & i10) != 0) {
                    if ((i13 & intValue2) == i13) {
                        int i14 = (i12 * i11) + intValue;
                        int i15 = i14 / 8;
                        bArr[i15] = (byte) ((1 << (i14 % 8)) | bArr[i15]);
                    }
                    i12++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void s(ByteArrayOutputStream byteArrayOutputStream, C3272b c3272b) {
        int i10 = 0;
        for (Map.Entry entry : c3272b.f44557i.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                u(byteArrayOutputStream, intValue - i10);
                u(byteArrayOutputStream, 0);
                i10 = intValue;
            }
        }
    }

    public static void t(ByteArrayOutputStream byteArrayOutputStream, long j10, int i10) {
        byte[] bArr = new byte[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            bArr[i11] = (byte) ((j10 >> (i11 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void u(ByteArrayOutputStream byteArrayOutputStream, int i10) {
        t(byteArrayOutputStream, i10, 2);
    }
}
