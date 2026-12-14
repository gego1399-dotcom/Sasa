package dc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;
import java.security.NoSuchAlgorithmException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public final class N0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Pattern f41972a = Pattern.compile("(.+)/(.+)/(.+)");

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(j1VarArr.length >= 3);
        String D10 = AbstractC2931r0.D(j1VarArr[0]);
        String D11 = AbstractC2931r0.D(j1VarArr[1]);
        String D12 = AbstractC2931r0.D(j1VarArr[2]);
        String D13 = j1VarArr.length < 4 ? "AES/CBC/NoPadding" : AbstractC2931r0.D(j1VarArr[3]);
        Matcher matcher = f41972a.matcher(D13);
        if (!matcher.matches()) {
            String valueOf = String.valueOf(D13);
            throw new RuntimeException(valueOf.length() != 0 ? "Encrypt: invalid transformation:".concat(valueOf) : new String("Encrypt: invalid transformation:"));
        }
        SecretKeySpec secretKeySpec = new SecretKeySpec(D11.getBytes(), matcher.group(1));
        IvParameterSpec ivParameterSpec = new IvParameterSpec(D12.getBytes());
        try {
            Cipher cipher = Cipher.getInstance(D13);
            if (D10 == null || D10.length() == 0) {
                throw new RuntimeException("Encrypt: empty input string");
            }
            try {
                cipher.init(1, secretKeySpec, ivParameterSpec);
                return new s1(AbstractC2931r0.b(cipher.doFinal(D10.getBytes())));
            } catch (Exception e10) {
                String valueOf2 = String.valueOf(e10.getMessage());
                throw new RuntimeException(valueOf2.length() != 0 ? "Encrypt: ".concat(valueOf2) : new String("Encrypt: "));
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            String valueOf3 = String.valueOf(D13);
            throw new RuntimeException(valueOf3.length() != 0 ? "Encrypt: invalid transformation:".concat(valueOf3) : new String("Encrypt: invalid transformation:"));
        }
    }
}
