package eg;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import android.util.Base64;
import android.util.Log;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: eg.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3211a extends ContextWrapper {
    public C3211a(Context context) {
        super(context);
    }

    public static String b(String str, String str2) {
        String i10 = j0.f.i(str, " ", str2);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(i10.getBytes(StandardCharsets.UTF_8));
            String substring = Base64.encodeToString(Arrays.copyOfRange(messageDigest.digest(), 0, 9), 3).substring(0, 11);
            StringBuilder sb2 = new StringBuilder("pkg: ");
            sb2.append(str);
            sb2.append(" -- hash: ");
            sb2.append(substring);
            return substring;
        } catch (NoSuchAlgorithmException e10) {
            Log.e("a", "hash:NoSuchAlgorithm", e10);
            return null;
        }
    }

    public final String a() {
        Signature[] signatureArr;
        SigningInfo signingInfo;
        ArrayList arrayList = new ArrayList();
        try {
            String packageName = getPackageName();
            PackageManager packageManager = getPackageManager();
            if (Build.VERSION.SDK_INT >= 28) {
                signingInfo = packageManager.getPackageInfo(packageName, 134217728).signingInfo;
                signatureArr = signingInfo.getApkContentsSigners();
            } else {
                signatureArr = packageManager.getPackageInfo(packageName, 64).signatures;
            }
            for (Signature signature : signatureArr) {
                String b7 = b(packageName, signature.toCharsString());
                if (b7 != null) {
                    arrayList.add(b7);
                }
            }
        } catch (PackageManager.NameNotFoundException e10) {
            Log.e("a", "Unable to find package to obtain hash.", e10);
        }
        return !arrayList.isEmpty() ? (String) arrayList.get(0) : "NA";
    }
}
