package com.huawei.hms.ads.identifier;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.huawei.hms.android.HwBuildEx;
import com.talabat.R;
import j0.f;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes4.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    private static final byte[] f33658a = new byte[0];

    /* renamed from: b, reason: collision with root package name */
    private static final byte[] f33659b = new byte[0];

    /* renamed from: c, reason: collision with root package name */
    private static SoftReference<byte[]> f33660c;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final Long f33663a = 120000L;

        /* renamed from: h, reason: collision with root package name */
        private static final byte[] f33664h = new byte[0];

        /* renamed from: i, reason: collision with root package name */
        private static volatile a f33665i;

        /* renamed from: b, reason: collision with root package name */
        private SharedPreferences f33666b;

        /* renamed from: c, reason: collision with root package name */
        private SharedPreferences f33667c;

        /* renamed from: d, reason: collision with root package name */
        private SharedPreferences f33668d;

        /* renamed from: e, reason: collision with root package name */
        private final byte[] f33669e = new byte[0];

        /* renamed from: f, reason: collision with root package name */
        private final byte[] f33670f = new byte[0];

        /* renamed from: g, reason: collision with root package name */
        private final byte[] f33671g = new byte[0];

        /* renamed from: j, reason: collision with root package name */
        private Context f33672j;

        private a(Context context) {
            this.f33666b = null;
            this.f33667c = null;
            this.f33668d = null;
            try {
                this.f33672j = context.getApplicationContext();
                Context a2 = e.a(context);
                this.f33666b = a2.getSharedPreferences("identifier_sp_story_book_file", 4);
                this.f33667c = a2.getSharedPreferences("identifier_hiad_sp_bed_rock_file", 4);
                this.f33668d = a2.getSharedPreferences("identifier_hiad_sp_red_stone_file", 4);
            } catch (Throwable th2) {
                Log.w("Aes128", "get SharedPreference error: ".concat(th2.getClass().getSimpleName()));
            }
        }

        public static a a(Context context) {
            a aVar;
            if (f33665i != null) {
                return f33665i;
            }
            synchronized (f33664h) {
                try {
                    if (f33665i == null) {
                        f33665i = new a(context);
                    }
                    aVar = f33665i;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return aVar;
        }

        public void b() {
            synchronized (this.f33671g) {
                try {
                    SharedPreferences sharedPreferences = this.f33666b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putLong("read_first_chapter_time", System.currentTimeMillis()).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void c(String str) {
            synchronized (this.f33671g) {
                try {
                    SharedPreferences sharedPreferences = this.f33666b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("catch_a_cat", str).commit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public void d() {
            synchronized (this.f33671g) {
                try {
                    SharedPreferences sharedPreferences = this.f33666b;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putBoolean("has_read_first_chapter", true).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public boolean e() {
            synchronized (this.f33671g) {
                try {
                    SharedPreferences sharedPreferences = this.f33666b;
                    if (sharedPreferences == null) {
                        return false;
                    }
                    return sharedPreferences.getBoolean("has_read_first_chapter", false);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public String f() {
            synchronized (this.f33669e) {
                try {
                    SharedPreferences sharedPreferences = this.f33667c;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    return sharedPreferences.getString("get_a_book", null);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public String g() {
            synchronized (this.f33671g) {
                try {
                    SharedPreferences sharedPreferences = this.f33666b;
                    if (sharedPreferences == null) {
                        return null;
                    }
                    String string = sharedPreferences.getString("catch_a_cat", null);
                    if (string == null) {
                        string = d.a(d.a());
                        c(string);
                    }
                    return string;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public String h() {
            String string;
            synchronized (this.f33671g) {
                string = this.f33666b.getString("read_second_chapter", "");
            }
            return string;
        }

        public String a() {
            String string;
            synchronized (this.f33670f) {
                try {
                    SharedPreferences sharedPreferences = this.f33668d;
                    if (sharedPreferences == null) {
                        string = "";
                    } else {
                        string = sharedPreferences.getString("read_first_chapter", "");
                        if (!TextUtils.isEmpty(string)) {
                            string = d.a(string, d.a(this.f33672j));
                        }
                    }
                } finally {
                }
            }
            return string;
        }

        public void b(String str) {
            synchronized (this.f33669e) {
                try {
                    SharedPreferences sharedPreferences = this.f33667c;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("get_a_book", str).commit();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public boolean c() {
            boolean z5;
            synchronized (this.f33671g) {
                try {
                    SharedPreferences sharedPreferences = this.f33666b;
                    z5 = false;
                    if (sharedPreferences != null) {
                        long j10 = sharedPreferences.getLong("read_first_chapter_time", -1L);
                        if (j10 >= 0 && j10 + f33663a.longValue() > System.currentTimeMillis()) {
                            z5 = true;
                        }
                    }
                } finally {
                }
            }
            return z5;
        }

        public void d(String str) {
            synchronized (this.f33671g) {
                this.f33666b.edit().putString("read_second_chapter", str).apply();
            }
        }

        public void a(String str) {
            synchronized (this.f33670f) {
                try {
                    if (this.f33668d != null) {
                        this.f33668d.edit().putString("read_first_chapter", d.b(str, d.a(this.f33672j))).apply();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private static String a(Context context, a aVar) {
        String a2 = a(b());
        aVar.b(b(a2, d(context)));
        return a2;
    }

    private static String b(int i10) {
        try {
            SecureRandom c2 = c();
            StringBuilder sb2 = new StringBuilder();
            for (int i11 = 0; i11 < i10; i11++) {
                sb2.append(Integer.toHexString(c2.nextInt(16)));
            }
            return sb2.toString();
        } catch (Throwable th2) {
            Log.w("Aes128", "generate aes key1 err:".concat(th2.getClass().getSimpleName()));
            return "";
        }
    }

    private static String c(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 24) ? "" : str.substring(0, 24);
    }

    private static String d(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 24) ? "" : str.substring(24);
    }

    private static byte[] e(Context context) {
        return a(context, f(context));
    }

    private static String f(Context context) {
        final a a2 = a.a(context);
        String h6 = a2.h();
        if (!TextUtils.isEmpty(h6)) {
            return h6;
        }
        final String b7 = b(64);
        e.f33673a.execute(new Runnable() { // from class: com.huawei.hms.ads.identifier.d.1
            @Override // java.lang.Runnable
            public void run() {
                a.this.d(b7);
            }
        });
        return b7;
    }

    public static String a(String str, String str2) {
        String a2;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        synchronized (f33658a) {
            try {
                try {
                    a2 = a(str, b(str2));
                } catch (Throwable th2) {
                    Log.w("Aes128", "decrypt oaid ex: ".concat(th2.getClass().getSimpleName()));
                    return null;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        return a2;
    }

    private static String b(Context context) {
        String str;
        if (context == null) {
            return "";
        }
        synchronized (f33659b) {
            try {
                a a2 = a.a(context);
                String f6 = a2.f();
                if (f6 != null) {
                    String a10 = a(f6, d(context));
                    if (!TextUtils.isEmpty(a10)) {
                        str = a10;
                    }
                }
                str = a(context, a2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str;
    }

    private static String c(String str, byte[] bArr) {
        byte[] a2;
        byte[] a10;
        return (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || !d() || (a10 = a(str, bArr, (a2 = a(12)))) == null || a10.length == 0) ? "" : f.h(a(a2), a(a10));
    }

    private static String d(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && d()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                String c2 = c(str);
                String d7 = d(str);
                if (TextUtils.isEmpty(c2) || TextUtils.isEmpty(d7)) {
                    return "";
                }
                cipher.init(2, secretKeySpec, d(a(c2)));
                return new String(cipher.doFinal(a(d7)), Constants.ENCODING);
            } catch (UnsupportedEncodingException | GeneralSecurityException e10) {
                Log.e("Aes128", "GCM decrypt data exception: " + e10.getMessage());
            }
        }
        return "";
    }

    public static String a(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && str.length() >= 32 && bArr != null && bArr.length != 0) {
            try {
                if (d()) {
                    return d(str, bArr);
                }
            } catch (Throwable th2) {
                Log.w("Aes128", "fail to decrypt: ".concat(th2.getClass().getSimpleName()));
            }
        }
        return "";
    }

    public static String b(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length != 0) {
            try {
                if (d()) {
                    return c(str, bArr);
                }
            } catch (Exception e10) {
                Log.w("Aes128", "fail to cipher: ".concat(e10.getClass().getSimpleName()));
            }
        }
        return "";
    }

    private static AlgorithmParameterSpec d(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }

    public static String a(byte[] bArr) {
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

    private static boolean b(byte[] bArr) {
        return bArr != null && bArr.length >= 12;
    }

    private static boolean d() {
        return true;
    }

    public static byte[] a() {
        return a(16);
    }

    public static byte[] b() {
        return a(16);
    }

    private static byte[] d(Context context) {
        String str;
        if (context == null) {
            return new byte[0];
        }
        a a2 = a.a(context);
        try {
            return a(a(e(context)).toCharArray(), a(a2.g()));
        } catch (NoSuchAlgorithmException unused) {
            str = "get userRootKey NoSuchAlgorithmException";
            Log.w("Aes128", str);
            return null;
        } catch (InvalidKeySpecException unused2) {
            str = "get userRootKey InvalidKeySpecException";
            Log.w("Aes128", str);
            return null;
        }
    }

    public static byte[] a(int i10) {
        byte[] bArr = new byte[i10];
        c().nextBytes(bArr);
        return bArr;
    }

    public static byte[] b(String str) throws UnsupportedEncodingException, NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        byte[] bytes = upperCase.getBytes(Constants.ENCODING);
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = i10 * 2;
            bArr[i10] = (byte) (((byte) (Byte.decode("0x".concat(new String(new byte[]{bytes[i11]}, Constants.ENCODING))).byteValue() << 4)) ^ Byte.decode("0x".concat(new String(new byte[]{bytes[i11 + 1]}, Constants.ENCODING))).byteValue());
        }
        return bArr;
    }

    public static byte[] a(Context context) {
        byte[] bArr;
        byte[] c2;
        synchronized (f33659b) {
            SoftReference<byte[]> softReference = f33660c;
            bArr = softReference != null ? softReference.get() : null;
            if (bArr == null) {
                try {
                    try {
                        c2 = b(b(context));
                    } catch (UnsupportedEncodingException unused) {
                        Log.w("Aes128", "getWorkKeyBytes UnsupportedEncodingException");
                        c2 = c(context);
                        bArr = c2;
                        f33660c = new SoftReference<>(bArr);
                        return bArr;
                    }
                } catch (Throwable th2) {
                    Log.w("Aes128", "getWorkKeyBytes ".concat(th2.getClass().getSimpleName()));
                    c2 = c(context);
                    bArr = c2;
                    f33660c = new SoftReference<>(bArr);
                    return bArr;
                }
                bArr = c2;
                f33660c = new SoftReference<>(bArr);
            }
        }
        return bArr;
    }

    private static byte[] a(Context context, String str) {
        return a(str, context.getString(R.string.identifier_hiad_str_2), context.getString(R.string.identifier_hiad_str_3));
    }

    private static SecureRandom c() {
        SecureRandom secureRandom;
        try {
            secureRandom = SecureRandom.getInstanceStrong();
        } catch (Exception e10) {
            Log.w("Aes128", "getInstanceStrong, exception: ".concat(e10.getClass().getSimpleName()));
            secureRandom = null;
        }
        return secureRandom == null ? new SecureRandom() : secureRandom;
    }

    public static byte[] a(String str) {
        byte[] bArr = new byte[0];
        try {
            return b(str);
        } catch (Throwable th2) {
            Log.e("Aes128", "hex string 2 byte: ".concat(th2.getClass().getSimpleName()));
            return bArr;
        }
    }

    private static boolean c(byte[] bArr) {
        return bArr != null && bArr.length >= 16;
    }

    private static byte[] a(String str, String str2, String str3) {
        byte[] a2 = a(str);
        byte[] a10 = a(str2);
        return a(a(a2, a10), a(str3));
    }

    private static byte[] c(Context context) {
        a.a(context).b("");
        return a(b(context));
    }

    private static byte[] a(String str, byte[] bArr, byte[] bArr2) {
        if (TextUtils.isEmpty(str) || !c(bArr) || !b(bArr2) || !d()) {
            return new byte[0];
        }
        try {
            return a(str.getBytes(Constants.ENCODING), bArr, bArr2);
        } catch (UnsupportedEncodingException e10) {
            Log.e("Aes128", "GCM encrypt data error" + e10.getMessage());
            return new byte[0];
        }
    }

    private static byte[] a(byte[] bArr, byte[] bArr2) {
        if (bArr.length <= bArr2.length) {
            bArr2 = bArr;
            bArr = bArr2;
        }
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length];
        int i10 = 0;
        while (i10 < length2) {
            bArr3[i10] = (byte) (bArr2[i10] ^ bArr[i10]);
            i10++;
        }
        while (i10 < bArr.length) {
            bArr3[i10] = bArr[i10];
            i10++;
        }
        return bArr3;
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null || bArr.length == 0) {
            return new byte[0];
        }
        if (bArr2 == null || bArr2.length < 16) {
            return new byte[0];
        }
        if (!d()) {
            return new byte[0];
        }
        if (bArr3 == null || bArr3.length < 12) {
            return new byte[0];
        }
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, secretKeySpec, d(bArr3));
            return cipher.doFinal(bArr);
        } catch (GeneralSecurityException e10) {
            Log.e("Aes128", "GCM encrypt data error" + e10.getMessage());
            return new byte[0];
        }
    }

    public static byte[] a(char[] cArr, byte[] bArr) throws NoSuchAlgorithmException, InvalidKeySpecException {
        return SecretKeyFactory.getInstance(Build.VERSION.SDK_INT > 26 ? "PBKDF2WithHmacSHA256" : "PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(cArr, bArr, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, 256)).getEncoded();
    }
}
