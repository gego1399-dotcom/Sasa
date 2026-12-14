package Df;

import android.security.keystore.KeyGenParameterSpec;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.google.android.gms.stats.CodePackage;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.HashMap;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import x8.AbstractC5192a;
import za.i;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f3550a = new HashMap();

    public static SecretKey a(String str) {
        SecretKey secretKey = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap hashMap = f3550a;
        if (hashMap.get(str) == null) {
            i.e("GCMKS");
            try {
                KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                keyStore.load(null);
                Key key = keyStore.getKey(str, null);
                if (key instanceof SecretKey) {
                    secretKey = (SecretKey) key;
                } else {
                    i.e("GCMKS");
                    KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                    keyGenerator.init(new KeyGenParameterSpec.Builder(str, 3).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setKeySize(256).build());
                    secretKey = keyGenerator.generateKey();
                }
            } catch (IOException e10) {
                i.f("GCMKS", "IOException : " + e10.getMessage());
            } catch (InvalidAlgorithmParameterException e11) {
                i.f("GCMKS", "InvalidAlgorithmParameterException : " + e11.getMessage());
            } catch (KeyStoreException e12) {
                i.f("GCMKS", "KeyStoreException : " + e12.getMessage());
            } catch (NoSuchAlgorithmException e13) {
                i.f("GCMKS", "NoSuchAlgorithmException : " + e13.getMessage());
            } catch (NoSuchProviderException e14) {
                i.f("GCMKS", "NoSuchProviderException : " + e14.getMessage());
            } catch (UnrecoverableKeyException e15) {
                i.f("GCMKS", "UnrecoverableKeyException : " + e15.getMessage());
            } catch (CertificateException e16) {
                i.f("GCMKS", "CertificateException : " + e16.getMessage());
            } catch (Exception e17) {
                i.f("GCMKS", "Exception: " + e17.getMessage());
            }
            hashMap.put(str, secretKey);
        }
        return (SecretKey) hashMap.get(str);
    }

    public static String b(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            i.f("GCMKS", "alias or encrypt content is null");
            return "";
        }
        try {
            return new String(c(str, AbstractC5192a.C(str2)), Constants.ENCODING);
        } catch (UnsupportedEncodingException e10) {
            i.f("GCMKS", "decrypt: UnsupportedEncodingException : " + e10.getMessage());
            return "";
        }
    }

    public static byte[] c(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str)) {
            i.f("GCMKS", "alias or encrypt content is null");
            return bArr2;
        }
        if (bArr.length <= 12) {
            i.f("GCMKS", "Decrypt source data is invalid.");
            return bArr2;
        }
        SecretKey a2 = a(str);
        byte[] bArr3 = new byte[0];
        if (a2 == null) {
            i.f("GCMKS", "Decrypt secret key is null");
            return bArr3;
        }
        if (bArr.length <= 12) {
            i.f("GCMKS", "Decrypt source data is invalid.");
            return bArr3;
        }
        byte[] copyOf = Arrays.copyOf(bArr, 12);
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, a2, new GCMParameterSpec(128, copyOf));
            return cipher.doFinal(bArr, 12, bArr.length - 12);
        } catch (InvalidAlgorithmParameterException e10) {
            i.f("GCMKS", "InvalidAlgorithmParameterException : " + e10.getMessage());
            return bArr3;
        } catch (InvalidKeyException e11) {
            i.f("GCMKS", "InvalidKeyException : " + e11.getMessage());
            return bArr3;
        } catch (NoSuchAlgorithmException e12) {
            i.f("GCMKS", "NoSuchAlgorithmException : " + e12.getMessage());
            return bArr3;
        } catch (BadPaddingException e13) {
            i.f("GCMKS", "BadPaddingException : " + e13.getMessage());
            return bArr3;
        } catch (IllegalBlockSizeException e14) {
            i.f("GCMKS", "IllegalBlockSizeException : " + e14.getMessage());
            return bArr3;
        } catch (NoSuchPaddingException e15) {
            i.f("GCMKS", "NoSuchPaddingException : " + e15.getMessage());
            return bArr3;
        } catch (Exception e16) {
            i.f("GCMKS", "Exception: " + e16.getMessage());
            return bArr3;
        }
    }

    public static String d(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            i.f("GCMKS", "alias or encrypt content is null");
            return "";
        }
        try {
            return AbstractC5192a.k(e(str, str2.getBytes(Constants.ENCODING)));
        } catch (UnsupportedEncodingException e10) {
            i.f("GCMKS", "encrypt: UnsupportedEncodingException : " + e10.getMessage());
            return "";
        }
    }

    public static byte[] e(String str, byte[] bArr) {
        byte[] bArr2 = new byte[0];
        if (TextUtils.isEmpty(str) || bArr == null) {
            i.f("GCMKS", "alias or encrypt content is null");
            return bArr2;
        }
        SecretKey a2 = a(str);
        byte[] bArr3 = new byte[0];
        if (a2 == null) {
            i.f("GCMKS", "secret key is null");
            return bArr3;
        }
        try {
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(1, a2);
            byte[] doFinal = cipher.doFinal(bArr);
            byte[] iv = cipher.getIV();
            if (iv != null && iv.length == 12) {
                byte[] copyOf = Arrays.copyOf(iv, iv.length + doFinal.length);
                System.arraycopy(doFinal, 0, copyOf, iv.length, doFinal.length);
                return copyOf;
            }
            i.f("GCMKS", "IV is invalid.");
            return bArr3;
        } catch (InvalidKeyException e10) {
            i.f("GCMKS", "InvalidKeyException : " + e10.getMessage());
            return bArr3;
        } catch (NoSuchAlgorithmException e11) {
            i.f("GCMKS", "NoSuchAlgorithmException : " + e11.getMessage());
            return bArr3;
        } catch (BadPaddingException e12) {
            i.f("GCMKS", "BadPaddingException : " + e12.getMessage());
            return bArr3;
        } catch (IllegalBlockSizeException e13) {
            i.f("GCMKS", "IllegalBlockSizeException : " + e13.getMessage());
            return bArr3;
        } catch (NoSuchPaddingException e14) {
            i.f("GCMKS", "NoSuchPaddingException : " + e14.getMessage());
            return bArr3;
        } catch (Exception e15) {
            i.f("GCMKS", "Exception: " + e15.getMessage());
            return bArr3;
        }
    }
}
