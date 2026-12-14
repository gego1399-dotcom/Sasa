package W2;

import C2.P;
import android.net.Uri;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.huawei.hms.framework.common.ContainerUtils;
import hd.l0;
import java.util.Arrays;

/* loaded from: classes3.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final long f17270a;

    /* renamed from: b, reason: collision with root package name */
    public final int f17271b;

    /* renamed from: c, reason: collision with root package name */
    public final Uri f17272c;

    public E(int i10, long j10, Uri uri) {
        this.f17270a = j10;
        this.f17271b = i10;
        this.f17272c = uri;
    }

    public static l0 a(Uri uri, String str) {
        Vb.c.i(4, "initialCapacity");
        Object[] objArr = new Object[4];
        String str2 = P.f2293a;
        int i10 = -1;
        String[] split = str.split(",", -1);
        int length = split.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            String str3 = split[i11];
            String[] split2 = str3.split(";", i10);
            int length2 = split2.length;
            int i13 = i10;
            int i14 = i11;
            long j10 = -9223372036854775807L;
            int i15 = 0;
            Uri uri2 = null;
            while (i15 < length2) {
                String str4 = split2[i15];
                try {
                    String[] split3 = str4.split(ContainerUtils.KEY_VALUE_DELIMITER, 2);
                    String str5 = split3[0];
                    String str6 = split3[1];
                    int hashCode = str5.hashCode();
                    String[] strArr = split;
                    if (hashCode != 113759) {
                        if (hashCode != 116079) {
                            if (hashCode == 1524180539 && str5.equals("rtptime")) {
                                j10 = Long.parseLong(str6);
                                i15++;
                                split = strArr;
                            }
                            throw z2.F.b(str5, null);
                        }
                        if (!str5.equals("url")) {
                            throw z2.F.b(str5, null);
                        }
                        uri2 = b(uri, str6);
                        i15++;
                        split = strArr;
                    } else {
                        if (!str5.equals("seq")) {
                            throw z2.F.b(str5, null);
                        }
                        i13 = Integer.parseInt(str6);
                        i15++;
                        split = strArr;
                    }
                } catch (Exception e10) {
                    throw z2.F.b(str4, e10);
                }
                throw z2.F.b(str4, e10);
            }
            String[] strArr2 = split;
            if (uri2 != null && uri2.getScheme() != null) {
                i10 = -1;
                if (i13 != -1 || j10 != -9223372036854775807L) {
                    E e11 = new E(i13, j10, uri2);
                    int i16 = i12 + 1;
                    int f6 = hd.B.f(objArr.length, i16);
                    if (f6 > objArr.length) {
                        objArr = Arrays.copyOf(objArr, f6);
                    }
                    objArr[i12] = e11;
                    i12 = i16;
                    split = strArr2;
                    i11 = i14 + 1;
                }
            }
            throw z2.F.b(str3, null);
        }
        return hd.J.y(i12, objArr);
    }

    public static Uri b(Uri uri, String str) {
        String scheme = uri.getScheme();
        scheme.getClass();
        P4.y.k(scheme.equals("rtsp"));
        Uri parse = Uri.parse(str);
        if (parse.isAbsolute()) {
            return parse;
        }
        Uri parse2 = Uri.parse("rtsp://" + str);
        String uri2 = uri.toString();
        String host = parse2.getHost();
        host.getClass();
        return host.equals(uri.getHost()) ? parse2 : uri2.endsWith("/") ? AbstractC2205j0.F(uri2, str) : AbstractC2205j0.F(uri2.concat("/"), str);
    }
}
