package com.huawei.hms.hatool;

import Rh.C;
import java.io.File;
import java.io.IOException;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    private String f34368a = q0.i().getFilesDir().getPath();

    private String a(String str) {
        return this.f34368a + "/hms/component/".replace("component", str);
    }

    private String b(String str) {
        File file = new File(a(str), C.p("hianalytics_", str));
        if (a(file)) {
            return k1.a(file);
        }
        String c2 = Ef.a.c(128);
        k1.a(file, c2);
        return c2;
    }

    public static boolean c() {
        return b(new File(q0.i().getFilesDir().getPath() + "/hms"));
    }

    private String d() {
        return "f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc";
    }

    private void a(String str, String str2) {
        File file = new File(a(str));
        File file2 = new File(a(str), C.p("hianalytics_", str));
        if (!file.exists() && file.mkdirs()) {
            v.c("hmsSdk", "file directory is mkdirs");
        }
        if (a(file2)) {
            k1.a(file2, str2);
        } else {
            v.f("hmsSdk", "refreshComponent():file is not found,and file is create failed");
        }
    }

    private boolean b() {
        long a2 = d.a(q0.i(), "Privacy_MY", "assemblyFlash", -1L);
        if (-1 != a2) {
            return System.currentTimeMillis() - a2 > 31536000000L;
        }
        v.c("hmsSdk", "First init components");
        return true;
    }

    private boolean a(File file) {
        if (file.exists()) {
            return true;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            v.f("hmsSdk", "create new file error!");
            return false;
        }
    }

    private static boolean b(File file) {
        File[] listFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (listFiles = file.listFiles()) == null || listFiles.length == 0) {
            return false;
        }
        for (File file2 : listFiles) {
            if (file2.isFile()) {
                if (!file2.delete()) {
                    v.c("hmsSdk", "delete file failed : " + file2.getName());
                }
            } else if (file2.isDirectory()) {
                b(file2);
            }
        }
        return file.delete();
    }

    private char[] a(String str, String str2, String str3, String str4) {
        byte[] C9 = AbstractC5192a.C(str);
        byte[] C10 = AbstractC5192a.C(str2);
        byte[] C11 = AbstractC5192a.C(str3);
        byte[] C12 = AbstractC5192a.C(str4);
        int length = C9.length;
        if (length > C10.length) {
            length = C10.length;
        }
        if (length > C11.length) {
            length = C11.length;
        }
        if (length > C12.length) {
            length = C12.length;
        }
        char[] cArr = new char[length];
        for (int i10 = 0; i10 < length; i10++) {
            cArr[i10] = (char) (((C9[i10] ^ C10[i10]) ^ C11[i10]) ^ C12[i10]);
        }
        return cArr;
    }

    public String a() {
        String b7;
        String b8;
        String b10;
        String b11;
        String d7 = d();
        if (b()) {
            v.c("hmsSdk", "refresh components");
            b7 = Ef.a.c(128);
            a("aprpap", b7);
            b8 = Ef.a.c(128);
            a("febdoc", b8);
            b10 = Ef.a.c(128);
            a("marfil", b10);
            b11 = Ef.a.c(128);
            a("maywnj", b11);
            d.b(q0.i(), "Privacy_MY", "assemblyFlash", System.currentTimeMillis());
        } else {
            b7 = b("aprpap");
            b8 = b("febdoc");
            b10 = b("marfil");
            b11 = b("maywnj");
        }
        return AbstractC5192a.k(Cf.a.a(a(b7, b8, b10, d7), AbstractC5192a.C(b11), 16, false));
    }
}
