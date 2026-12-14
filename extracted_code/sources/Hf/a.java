package Hf;

import A.B;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.d;
import com.google.android.gms.internal.auth.AbstractC2083t;
import com.google.android.gms.internal.auth.AbstractC2093y;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.huawei.hms.common.PackageConstants;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final Uri f6507a = Uri.parse("content://com.huawei.hwid");

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f6508b = {"B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05", PackageConstants.SERVICES_SIGNATURE_V3};

    public static String a(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.createDeviceProtectedStorageContext().getFilesDir());
        return B.q(sb2, File.separator, "aegis");
    }

    public static String b(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b7 : bArr) {
            String hexString = Integer.toHexString(b7 & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }

    public static void c(ByteArrayInputStream byteArrayInputStream, Context context) {
        FileOutputStream fileOutputStream;
        String a2 = a(context);
        if (!new File(a2).exists() && !TextUtils.isEmpty(a2)) {
            File file = new File(a2);
            if (file.exists()) {
                Log.w(AbstractC2093y.h("BksUtil"), "The directory  has already exists");
            } else if (!file.mkdirs()) {
                AbstractC2093y.k("BksUtil", "create directory  failed");
            }
        }
        File file2 = new File(a2, "hmsrootcas.bks");
        if (file2.exists()) {
            file2.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                AbstractC2093y.h("BksUtil");
                fileOutputStream = new FileOutputStream(file2);
            } catch (IOException unused) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int read = byteArrayInputStream.read(bArr, 0, 2048);
                if (read == -1) {
                    AbstractC2083t.g(fileOutputStream);
                    return;
                }
                fileOutputStream.write(bArr, 0, read);
            }
        } catch (IOException unused2) {
            fileOutputStream2 = fileOutputStream;
            AbstractC2093y.k("BksUtil", " IOException");
            AbstractC2083t.g(fileOutputStream2);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            AbstractC2083t.g(fileOutputStream2);
            throw th;
        }
    }

    public static byte[] d(Context context, String str) {
        PackageInfo packageInfo;
        if (TextUtils.isEmpty(str)) {
            Log.e("BksUtil", "packageName is null or context is null");
            return new byte[0];
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                return packageInfo.signatures[0].toByteArray();
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("BksUtil", "PackageManager.NameNotFoundException : " + e10.getMessage());
        } catch (Exception e11) {
            Log.e("BksUtil", "get pm exception : " + e11.getMessage());
        }
        return new byte[0];
    }

    public static String e(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return b(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            AbstractC2093y.k("BksUtil", "inputstraem exception");
            return "";
        }
    }

    public static boolean f(String str) {
        int parseInt;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        AbstractC2093y.h("BksUtil");
        String[] split = str.split("\\.");
        String[] split2 = "4.0.2.300".split("\\.");
        int length = split.length;
        int length2 = split2.length;
        int max = Math.max(length, length2);
        int i10 = 0;
        while (i10 < max) {
            if (i10 < length) {
                try {
                    parseInt = Integer.parseInt(split[i10]);
                } catch (Exception e10) {
                    AbstractC2093y.k("BksUtil", " exception : " + e10.getMessage());
                    return i10 >= length2;
                }
            } else {
                parseInt = 0;
            }
            int parseInt2 = i10 < length2 ? Integer.parseInt(split2[i10]) : 0;
            if (parseInt < parseInt2) {
                return false;
            }
            if (parseInt > parseInt2) {
                return true;
            }
            i10++;
        }
        return true;
    }

    public static String g(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return b(MessageDigest.getInstance("SHA-256").digest(bArr));
            } catch (NoSuchAlgorithmException e10) {
                Log.e("BksUtil", "NoSuchAlgorithmException" + e10.getMessage());
            }
        }
        return "";
    }

    public static boolean h(Context context) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(a(context));
        return new File(B.q(sb2, File.separator, "hmsrootcas.bks")).exists();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.io.ByteArrayOutputStream, java.io.Closeable, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    public static synchronized FileInputStream i(Context context) {
        ByteArrayInputStream byteArrayInputStream;
        byte[] bArr;
        ByteArrayInputStream byteArrayInputStream2;
        byte[] bArr2;
        ByteArrayInputStream byteArrayInputStream3;
        InputStream inputStream;
        ?? r02;
        ?? byteArrayOutputStream;
        String string;
        String e10;
        synchronized (a.class) {
            AbstractC2093y.h("BksUtil");
            if (context != null && d.f25488b == null) {
                d.f25488b = context.getApplicationContext();
            }
            Context context2 = d.f25488b;
            ByteArrayInputStream byteArrayInputStream4 = null;
            if (context2 == null) {
                AbstractC2093y.k("BksUtil", "context is null");
                return null;
            }
            if (!f(AbstractC2205j0.h("com.huawei.hwid")) && !f(AbstractC2205j0.h(PackageConstants.SERVICES_PACKAGE_ALL_SCENE))) {
                AbstractC2093y.k("BksUtil", "hms version code is too low : " + AbstractC2205j0.h("com.huawei.hwid"));
                return null;
            }
            byte[] d7 = d(context2, "com.huawei.hwid");
            ?? r32 = f6508b;
            int length = r32.length;
            int i10 = 0;
            while (true) {
                if (i10 >= length) {
                    String g8 = g(d(context2, PackageConstants.SERVICES_PACKAGE_ALL_SCENE));
                    ?? r33 = PackageConstants.SERVICES_SIGNATURE_V3;
                    ?? equalsIgnoreCase = PackageConstants.SERVICES_SIGNATURE_V3.equalsIgnoreCase(g8);
                    bArr = equalsIgnoreCase;
                    byteArrayInputStream = r33;
                    if (equalsIgnoreCase == 0) {
                        AbstractC2093y.k("BksUtil", "hms sign error");
                        return null;
                    }
                } else {
                    if (r32[i10].equalsIgnoreCase(g(d7))) {
                        bArr = d7;
                        byteArrayInputStream = r32;
                        break;
                    }
                    i10++;
                }
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th2) {
                th = th2;
                ByteArrayInputStream byteArrayInputStream5 = byteArrayInputStream;
                byteArrayInputStream2 = null;
                byteArrayInputStream4 = byteArrayInputStream5;
                bArr2 = bArr;
            }
            try {
                inputStream = context2.getContentResolver().openInputStream(Uri.withAppendedPath(f6507a, "files/hmsrootcas.bks"));
                try {
                    byte[] bArr3 = new byte[1024];
                    while (true) {
                        int read = inputStream.read(bArr3);
                        if (read <= -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr3, 0, read);
                    }
                    byteArrayOutputStream.flush();
                    byteArrayInputStream3 = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                } catch (Exception e11) {
                    e = e11;
                }
                try {
                    string = c.p(context2).getString("bks_hash", "");
                    e10 = e(byteArrayOutputStream.toByteArray());
                } catch (Exception e12) {
                    e = e12;
                    byteArrayInputStream4 = byteArrayInputStream3;
                    AbstractC2093y.k("BksUtil", "Get bks from HMS_VERSION_CODE exception : No content provider" + e.getMessage());
                    AbstractC2083t.g(inputStream);
                    AbstractC2083t.g(byteArrayOutputStream);
                    AbstractC2083t.g(byteArrayInputStream4);
                    return j(context2);
                } catch (Throwable th3) {
                    th = th3;
                    r02 = byteArrayOutputStream;
                    AbstractC2083t.g(inputStream);
                    AbstractC2083t.g(r02);
                    AbstractC2083t.g(byteArrayInputStream3);
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                inputStream = null;
            } catch (Throwable th4) {
                th = th4;
                byteArrayInputStream2 = null;
                bArr2 = byteArrayOutputStream;
                byteArrayInputStream3 = byteArrayInputStream2;
                inputStream = byteArrayInputStream4;
                r02 = bArr2;
                AbstractC2083t.g(inputStream);
                AbstractC2083t.g(r02);
                AbstractC2083t.g(byteArrayInputStream3);
                throw th;
            }
            if (h(context2) && string.equals(e10)) {
                AbstractC2093y.h("BksUtil");
                AbstractC2083t.g(inputStream);
                AbstractC2083t.g(byteArrayOutputStream);
                AbstractC2083t.g(byteArrayInputStream3);
                return j(context2);
            }
            AbstractC2093y.h("BksUtil");
            c(byteArrayInputStream3, context2);
            c.p(context2).edit().putString("bks_hash", e10).apply();
            AbstractC2083t.g(inputStream);
            AbstractC2083t.g(byteArrayOutputStream);
            AbstractC2083t.g(byteArrayInputStream3);
            return j(context2);
        }
    }

    public static FileInputStream j(Context context) {
        if (!h(context)) {
            return null;
        }
        AbstractC2093y.h("BksUtil");
        try {
            return new FileInputStream(a(context) + File.separator + "hmsrootcas.bks");
        } catch (FileNotFoundException unused) {
            AbstractC2093y.k("BksUtil", "FileNotFoundExceptio: ");
            return null;
        }
    }
}
