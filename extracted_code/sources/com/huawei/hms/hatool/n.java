package com.huawei.hms.hatool;

import a.AbstractC1046a;
import android.util.Pair;
import com.adjust.sdk.Constants;
import com.google.android.gms.stats.CodePackage;
import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public class n {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f34312a = Charset.forName(Constants.ENCODING);

    public static Pair<byte[], String> a(String str, int i10) {
        if (str == null || str.length() < i10) {
            return new Pair<>(new byte[0], str);
        }
        String substring = str.substring(0, i10);
        return new Pair<>(AbstractC5192a.C(substring), str.substring(i10));
    }

    public static String b(String str, String str2) {
        byte[] bytes = str.getBytes(f34312a);
        byte[] C9 = AbstractC5192a.C(str2);
        byte[] b7 = Ef.a.b(16);
        byte[] w6 = AbstractC1046a.w(bytes, C9, b7);
        byte[] bArr = new byte[b7.length + w6.length];
        System.arraycopy(b7, 0, bArr, 0, b7.length);
        System.arraycopy(w6, 0, bArr, b7.length, w6.length);
        return AbstractC5192a.k(bArr);
    }

    public static String a(String str, String str2) {
        Pair<byte[], String> a2 = a(str, 32);
        return new String(AbstractC1046a.s(AbstractC5192a.C((String) a2.second), AbstractC5192a.C(str2), (byte[]) a2.first), f34312a);
    }

    public static String a(byte[] bArr, String str) {
        byte[] bArr2;
        if (bArr == null || bArr.length == 0 || str == null) {
            v.b("AesCipher", "cbc encrypt(byte) param is not right");
            return "";
        }
        byte[] C9 = AbstractC5192a.C(str);
        if (C9.length < 16) {
            v.b("AesCipher", "key length is not right");
            return "";
        }
        byte[] b7 = Ef.a.b(12);
        if (bArr.length == 0) {
            za.i.f(CodePackage.GCM, "encrypt 6 content length is 0");
            bArr2 = new byte[0];
        } else if (C9.length < 16) {
            za.i.f(CodePackage.GCM, "encrypt 6 key error: 6 key length less than 16 bytes.");
            bArr2 = new byte[0];
        } else if (b7.length < 12) {
            za.i.f(CodePackage.GCM, "encrypt 6 iv error: 6 iv length less than 16 bytes.");
            bArr2 = new byte[0];
        } else {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(C9, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, secretKeySpec, new GCMParameterSpec(128, b7));
                bArr2 = cipher.doFinal(bArr);
            } catch (NullPointerException e10) {
                za.i.f(CodePackage.GCM, "GCM encrypt data error" + e10.getMessage());
                bArr2 = new byte[0];
                byte[] bArr3 = new byte[b7.length + bArr2.length];
                System.arraycopy(b7, 0, bArr3, 0, b7.length);
                System.arraycopy(bArr2, 0, bArr3, b7.length, bArr2.length);
                return AbstractC5192a.k(bArr3);
            } catch (GeneralSecurityException e11) {
                za.i.f(CodePackage.GCM, "GCM encrypt data error" + e11.getMessage());
                bArr2 = new byte[0];
                byte[] bArr32 = new byte[b7.length + bArr2.length];
                System.arraycopy(b7, 0, bArr32, 0, b7.length);
                System.arraycopy(bArr2, 0, bArr32, b7.length, bArr2.length);
                return AbstractC5192a.k(bArr32);
            }
        }
        byte[] bArr322 = new byte[b7.length + bArr2.length];
        System.arraycopy(b7, 0, bArr322, 0, b7.length);
        System.arraycopy(bArr2, 0, bArr322, b7.length, bArr2.length);
        return AbstractC5192a.k(bArr322);
    }
}
