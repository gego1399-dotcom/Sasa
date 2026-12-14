package dc;

import com.adjust.sdk.Constants;
import j$.net.URLEncoder;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class E0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41908a;

    public /* synthetic */ E0(int i10) {
        this.f41908a = i10;
    }

    public static String c(String str, String str2) {
        Charset forName = Charset.forName(Constants.ENCODING);
        StringBuilder sb2 = new StringBuilder();
        int i10 = 0;
        while (i10 < str.length()) {
            char charAt = str.charAt(i10);
            if (charAt != '%') {
                sb2.append(charAt);
                i10++;
            } else {
                byte f6 = f(i10, str);
                int i11 = i10 + 3;
                if ((f6 & 128) != 0) {
                    int i12 = 0;
                    while (((f6 << i12) & 128) != 0) {
                        i12++;
                    }
                    if (i12 < 2 || i12 > 4) {
                        throw new UnsupportedEncodingException();
                    }
                    byte[] bArr = new byte[i12];
                    bArr[0] = f6;
                    for (int i13 = 1; i13 < i12; i13++) {
                        byte f10 = f(i11, str);
                        i11 += 3;
                        if ((f10 & 192) != 128) {
                            throw new UnsupportedEncodingException();
                        }
                        bArr[i13] = f10;
                    }
                    CharBuffer decode = forName.decode(ByteBuffer.wrap(bArr));
                    if (decode.length() != 1 || str2.indexOf(decode.charAt(0)) == -1) {
                        sb2.append((CharSequence) decode);
                    } else {
                        sb2.append(str.substring(i10, i11));
                    }
                } else if (str2.indexOf(f6) == -1) {
                    sb2.append((char) f6);
                } else {
                    sb2.append(str.substring(i10, i11));
                }
                i10 = i11;
            }
        }
        return sb2.toString();
    }

    public static String d(String str, String str2) {
        int i10;
        StringBuilder sb2 = new StringBuilder();
        Charset forName = Charset.forName(Constants.ENCODING);
        int i11 = 0;
        while (i11 < str.length()) {
            char charAt = str.charAt(i11);
            if (str2.indexOf(charAt) != -1) {
                sb2.append(charAt);
                i11++;
            } else {
                if (Character.isHighSurrogate(charAt)) {
                    int i12 = i11 + 1;
                    if (i12 >= str.length()) {
                        throw new UnsupportedEncodingException();
                    }
                    if (!Character.isLowSurrogate(str.charAt(i12))) {
                        throw new UnsupportedEncodingException();
                    }
                    i10 = 2;
                } else {
                    i10 = 1;
                }
                int i13 = i10 + i11;
                byte[] bytes = str.substring(i11, i13).getBytes(forName);
                for (int i14 = 0; i14 < bytes.length; i14++) {
                    sb2.append("%");
                    sb2.append(Character.toUpperCase(Character.forDigit((bytes[i14] >> 4) & 15, 16)));
                    sb2.append(Character.toUpperCase(Character.forDigit(bytes[i14] & 15, 16)));
                }
                i11 = i13;
            }
        }
        return sb2.toString().replaceAll(" ", "%20");
    }

    public static void e(StringBuilder sb2, String str, int i10, HashSet hashSet) {
        if (i10 == 1) {
            try {
                str = URLEncoder.encode(str, Constants.ENCODING).replaceAll("\\+", "%20");
            } catch (UnsupportedEncodingException unused) {
            }
        } else if (i10 == 2) {
            str = str.replace("\\", "\\\\");
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String ch2 = ((Character) it.next()).toString();
                String valueOf = String.valueOf(ch2);
                str = str.replace(ch2, valueOf.length() != 0 ? "\\".concat(valueOf) : new String("\\"));
            }
        }
        sb2.append(str);
    }

    public static byte f(int i10, String str) {
        int i11 = i10 + 3;
        if (i11 > str.length() || str.charAt(i10) != '%') {
            throw new UnsupportedEncodingException();
        }
        String substring = str.substring(i10 + 1, i11);
        if (substring.charAt(0) == '+' || substring.charAt(0) == '-') {
            throw new UnsupportedEncodingException();
        }
        try {
            return (byte) Integer.parseInt(substring, 16);
        } catch (NumberFormatException unused) {
            throw new UnsupportedEncodingException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:277:0x041a, code lost:
    
        if (r0.equals("w") == false) goto L252;
     */
    @Override // dc.AbstractC2947z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final dc.j1 b(com.google.android.recaptcha.internal.I7 r12, dc.j1... r13) {
        /*
            Method dump skipped, instructions count: 1566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dc.E0.b(com.google.android.recaptcha.internal.I7, dc.j1[]):dc.j1");
    }
}
