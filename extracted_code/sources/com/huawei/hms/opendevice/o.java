package com.huawei.hms.opendevice;

import a.AbstractC1046a;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import com.talabat.R;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public abstract class o {

    /* renamed from: a, reason: collision with root package name */
    private static final String f34821a = "o";

    /* renamed from: b, reason: collision with root package name */
    private static Map<String, String> f34822b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    private static final Object f34823c = new Object();

    public static byte[] a(Context context) {
        byte[] a2 = c.a(context.getString(R.string.push_cat_head));
        byte[] a10 = c.a(context.getString(R.string.push_cat_body));
        return a(a(a(a2, a10), c.a(a())));
    }

    private static byte[] b() {
        return a(d(), e(), c(), g());
    }

    public static void c(Context context) {
        synchronized (f34823c) {
            try {
                d(context.getApplicationContext());
                if (i()) {
                    HMSLog.i(f34821a, "The local secret is already in separate file mode.");
                    return;
                }
                File file = new File(d.c(context.getApplicationContext()) + "/shared_prefs/LocalAvengers.xml");
                if (file.exists()) {
                    if (file.exists() && !file.delete()) {
                        Log.e("IOUtil", "deleteSecure exception");
                    }
                    HMSLog.i(f34821a, "destroy C, delete file LocalAvengers.xml.");
                }
                byte[] b7 = Ef.a.b(32);
                byte[] b8 = Ef.a.b(32);
                byte[] b10 = Ef.a.b(32);
                byte[] b11 = Ef.a.b(32);
                String a2 = c.a(b7);
                String a10 = c.a(b8);
                String a11 = c.a(b10);
                String a12 = c.a(b11);
                a(a2, a10, a11, a12, AbstractC1046a.v(c.a(Ef.a.b(32)), a(a2, a10, a11, a12)), context);
                HMSLog.i(f34821a, "generate D.");
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void d(Context context) {
        if (i()) {
            HMSLog.i(f34821a, "secretKeyCache not empty.");
            return;
        }
        f34822b.clear();
        String c2 = d.c(context);
        if (TextUtils.isEmpty(c2)) {
            return;
        }
        String a2 = p.a(c2 + "/files/math/m");
        String a10 = p.a(c2 + "/files/panda/p");
        String a11 = p.a(c2 + "/files/panda/d");
        String a12 = p.a(c2 + "/files/math/t");
        String a13 = p.a(c2 + "/files/s");
        if (q.a(a2, a10, a11, a12, a13)) {
            f34822b.put("m", a2);
            f34822b.put("p", a10);
            f34822b.put("d", a11);
            f34822b.put("t", a12);
            f34822b.put("s", a13);
        }
    }

    private static synchronized String e(Context context) {
        synchronized (o.class) {
            String r5 = AbstractC1046a.r(f(), b());
            if (q.a(r5)) {
                HMSLog.i(f34821a, "keyS has been upgraded, no require operate again.");
                return r5;
            }
            String r6 = AbstractC1046a.r(f(), (byte[]) h().f4280a.clone());
            if (q.a(r6)) {
                HMSLog.i(f34821a, "keyS is encrypt by RootKeyUtil, upgrade encrypt mode.");
                a(AbstractC1046a.v(r6, b()), context);
                return r6;
            }
            String r7 = AbstractC1046a.r(f(), kotlin.jvm.internal.k.t(d(), e(), c(), AbstractC5192a.C(g()), 32, false));
            if (!q.a(r7)) {
                HMSLog.e(f34821a, "all mode unable to decrypt root key.");
                return "";
            }
            HMSLog.i(f34821a, "keyS is encrypt by ExportRootKey with sha1, upgrade encrypt mode to sha256.");
            a(AbstractC1046a.v(r7, b()), context);
            return r7;
        }
    }

    private static String f() {
        return a("s");
    }

    private static String g() {
        return a("t");
    }

    private static Ef.b h() {
        String d7 = d();
        String e10 = e();
        String c2 = c();
        String g8 = g();
        Ef.b bVar = new Ef.b();
        bVar.f4280a = null;
        byte[] C9 = AbstractC5192a.C(g8);
        za.i.e("RootKeyUtil");
        bVar.f4280a = kotlin.jvm.internal.k.t(d7, e10, c2, C9, 16, true);
        return bVar;
    }

    private static boolean i() {
        return !TextUtils.isEmpty(f());
    }

    public static String b(Context context) {
        if (!i()) {
            HMSLog.i(f34821a, "work key is empty, execute init.");
            c(context);
        }
        String r5 = AbstractC1046a.r(f(), b());
        return q.a(r5) ? r5 : e(context);
    }

    private static String a() {
        return "2A57086C86EF54970C1E6EB37BFC72B1";
    }

    private static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null && bArr.length != 0 && bArr2.length != 0) {
            int length = bArr.length;
            if (length != bArr2.length) {
                return new byte[0];
            }
            byte[] bArr3 = new byte[length];
            for (int i10 = 0; i10 < length; i10++) {
                bArr3[i10] = (byte) (bArr[i10] ^ bArr2[i10]);
            }
            return bArr3;
        }
        return new byte[0];
    }

    private static byte[] a(String str, String str2, String str3, String str4) {
        return kotlin.jvm.internal.k.t(str, str2, str3, AbstractC5192a.C(str4), 32, true);
    }

    private static byte[] a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            for (int i10 = 0; i10 < bArr.length; i10++) {
                bArr[i10] = (byte) (bArr[i10] >> 2);
            }
            return bArr;
        }
        return new byte[0];
    }

    private static String d() {
        return a("m");
    }

    private static void a(String str, String str2, String str3, String str4, String str5, Context context) {
        String c2 = d.c(context.getApplicationContext());
        if (TextUtils.isEmpty(c2)) {
            return;
        }
        try {
            a("m", str, c2 + "/files/math/m");
            a("p", str2, c2 + "/files/panda/p");
            a("d", str3, c2 + "/files/panda/d");
            a("t", str4, c2 + "/files/math/t");
            a("s", str5, c2 + "/files/s");
        } catch (IOException unused) {
            HMSLog.e(f34821a, "save key IOException.");
        }
    }

    private static String e() {
        return a("p");
    }

    private static void a(String str, Context context) {
        String c2 = d.c(context.getApplicationContext());
        if (TextUtils.isEmpty(c2)) {
            return;
        }
        try {
            a("s", str, c2 + "/files/s");
        } catch (IOException unused) {
            HMSLog.e(f34821a, "save keyS IOException.");
        }
    }

    private static String c() {
        return a("d");
    }

    private static void a(String str, String str2, String str3) throws IOException {
        OutputStreamWriter outputStreamWriter;
        HMSLog.i(f34821a, "save local secret key.");
        BufferedWriter bufferedWriter = null;
        try {
            File file = new File(str3);
            p.a(file);
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), Constants.ENCODING);
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(outputStreamWriter);
                try {
                    bufferedWriter2.write(str2);
                    bufferedWriter2.flush();
                    f34822b.put(str, str2);
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter2);
                } catch (Throwable th2) {
                    th = th2;
                    bufferedWriter = bufferedWriter2;
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            outputStreamWriter = null;
        }
    }

    private static String a(String str) {
        String str2 = f34822b.get(str);
        return TextUtils.isEmpty(str2) ? "" : str2;
    }
}
