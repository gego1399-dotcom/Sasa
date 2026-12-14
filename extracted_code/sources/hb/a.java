package hb;

import Rd.A0;
import com.adjust.sdk.Constants;
import gb.c;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import jb.k;

/* loaded from: classes.dex */
public final class a implements k {

    /* renamed from: c, reason: collision with root package name */
    public static final String f46198c;

    /* renamed from: d, reason: collision with root package name */
    public static final Set f46199d;

    /* renamed from: e, reason: collision with root package name */
    public static final a f46200e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f46201f;

    /* renamed from: a, reason: collision with root package name */
    public final String f46202a;

    /* renamed from: b, reason: collision with root package name */
    public final String f46203b;

    static {
        String F5 = A0.F("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f46198c = F5;
        String F8 = A0.F("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        String F10 = A0.F("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f46199d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new c("proto"), new c("json"))));
        f46200e = new a(F5, null);
        f46201f = new a(F8, F10);
    }

    public a(String str, String str2) {
        this.f46202a = str;
        this.f46203b = str2;
    }

    public static a a(byte[] bArr) {
        String str = new String(bArr, Charset.forName(Constants.ENCODING));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
        if (split.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }
}
