package Na;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Na.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0618n {

    /* renamed from: a, reason: collision with root package name */
    public static final HashSet f10675a = kotlin.collections.G.l("8a3c4b262d721acd49a4bf97d5213199c86fa2b9", "cc2751449a350f668590264ed76692694a80308a", "a4b7452e2ed8f5f191058ca7bbfd26b0d3214bfc", "df6b721c8b4d3b6eb44c861d4415007e5a35fc95", "9b8f518b086098de3d77736f9458a3d2f6f95a37", "2438bce1ddb7bd026d5ff89f598b3b5e5bb824b3", "c56fb7d591ba6704df047fd98f535372fea00211");

    public static final boolean a(Context context, String str) {
        String str2;
        Intrinsics.d(context, "context");
        String brand = Build.BRAND;
        int i10 = context.getApplicationInfo().flags;
        Intrinsics.c(brand, "brand");
        if (kotlin.text.p.m1(brand, "generic", false) && (i10 & 2) != 0) {
            return true;
        }
        try {
            Signature[] signatureArr = context.getPackageManager().getPackageInfo(str, 64).signatures;
            if (signatureArr != null && signatureArr.length != 0) {
                Intrinsics.c(signatureArr, "packageInfo.signatures");
                for (Signature signature : signatureArr) {
                    HashSet hashSet = f10675a;
                    byte[] byteArray = signature.toByteArray();
                    Intrinsics.c(byteArray, "it.toByteArray()");
                    try {
                        MessageDigest hash = MessageDigest.getInstance("SHA-1");
                        Intrinsics.c(hash, "hash");
                        hash.update(byteArray);
                        byte[] digest = hash.digest();
                        StringBuilder sb2 = new StringBuilder();
                        Intrinsics.c(digest, "digest");
                        int length = digest.length;
                        int i11 = 0;
                        while (i11 < length) {
                            byte b7 = digest[i11];
                            i11++;
                            sb2.append(Integer.toHexString((b7 >> 4) & 15));
                            sb2.append(Integer.toHexString(b7 & 15));
                        }
                        str2 = sb2.toString();
                        Intrinsics.c(str2, "builder.toString()");
                    } catch (NoSuchAlgorithmException unused) {
                        str2 = null;
                    }
                    if (CollectionsKt.D(hashSet, str2)) {
                    }
                }
                return true;
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        return false;
    }
}
