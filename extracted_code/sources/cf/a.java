package Cf;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.huawei.hms.android.HwBuildEx;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import x8.AbstractC5192a;
import za.i;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f2687a = {"SHA-256", "SHA-384", "SHA-512"};

    public static byte[] a(char[] cArr, byte[] bArr, int i10, boolean z5) {
        try {
            return (z5 ? SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256") : SecretKeyFactory.getInstance("PBKDF2WithHmacSHA1")).generateSecret(new PBEKeySpec(cArr, bArr, HwBuildEx.VersionCodes.CUR_DEVELOPMENT, i10)).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e10) {
            i.f("PBKDF2", "pbkdf exception : " + e10.getMessage());
            return new byte[0];
        }
    }

    public static String b(String str) {
        byte[] bArr;
        byte[] bArr2;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty("SHA-256")) {
            i.f("SHA", "content or algorithm is null.");
            return "";
        }
        for (int i10 = 0; i10 < 3; i10++) {
            String[] strArr = f2687a;
            if (strArr[i10].equals("SHA-256")) {
                try {
                    bArr = str.getBytes(Constants.ENCODING);
                } catch (UnsupportedEncodingException unused) {
                    bArr = new byte[0];
                    i.f("SHA", "Error in generate SHA UnsupportedEncodingException");
                }
                if (bArr == null || TextUtils.isEmpty("SHA-256")) {
                    i.f("SHA", "content or algorithm is null.");
                    bArr2 = new byte[0];
                } else {
                    int i11 = 0;
                    while (true) {
                        if (i11 >= 3) {
                            i.f("SHA", "algorithm is not safe or legal");
                            bArr2 = new byte[0];
                            break;
                        }
                        if (strArr[i11].equals("SHA-256")) {
                            try {
                                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                                messageDigest.update(bArr);
                                bArr2 = messageDigest.digest();
                                break;
                            } catch (NoSuchAlgorithmException unused2) {
                                i.f("SHA", "Error in generate SHA NoSuchAlgorithmException");
                                bArr2 = new byte[0];
                            }
                        } else {
                            i11++;
                        }
                    }
                }
                return AbstractC5192a.k(bArr2);
            }
        }
        i.f("SHA", "algorithm is not safe or legal");
        return "";
    }
}
