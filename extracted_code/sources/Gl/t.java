package Gl;

import com.adjust.sdk.Constants;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* loaded from: classes.dex */
public final class t {

    /* renamed from: k, reason: collision with root package name */
    public static final char[] f5980k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: a, reason: collision with root package name */
    public final String f5981a;

    /* renamed from: b, reason: collision with root package name */
    public final String f5982b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5983c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5984d;

    /* renamed from: e, reason: collision with root package name */
    public final int f5985e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f5986f;

    /* renamed from: g, reason: collision with root package name */
    public final List f5987g;

    /* renamed from: h, reason: collision with root package name */
    public final String f5988h;

    /* renamed from: i, reason: collision with root package name */
    public final String f5989i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f5990j;

    public t(String scheme, String str, String str2, String host, int i10, ArrayList arrayList, ArrayList arrayList2, String str3, String str4) {
        Intrinsics.d(scheme, "scheme");
        Intrinsics.d(host, "host");
        this.f5981a = scheme;
        this.f5982b = str;
        this.f5983c = str2;
        this.f5984d = host;
        this.f5985e = i10;
        this.f5986f = arrayList;
        this.f5987g = arrayList2;
        this.f5988h = str3;
        this.f5989i = str4;
        this.f5990j = Intrinsics.areEqual(scheme, Constants.SCHEME);
    }

    public final String a() {
        if (this.f5983c.length() == 0) {
            return "";
        }
        int length = this.f5981a.length() + 3;
        String str = this.f5989i;
        String substring = str.substring(StringsKt.D1(str, ':', length, 4) + 1, StringsKt.D1(str, '@', 0, 6));
        Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final String b() {
        int length = this.f5981a.length() + 3;
        String str = this.f5989i;
        int D12 = StringsKt.D1(str, '/', length, 4);
        String substring = str.substring(D12, Hl.b.f(D12, str, str.length(), "?#"));
        Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final ArrayList c() {
        int length = this.f5981a.length() + 3;
        String str = this.f5989i;
        int D12 = StringsKt.D1(str, '/', length, 4);
        int f6 = Hl.b.f(D12, str, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (D12 < f6) {
            int i10 = D12 + 1;
            int g8 = Hl.b.g(str, '/', i10, f6);
            String substring = str.substring(i10, g8);
            Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
            arrayList.add(substring);
            D12 = g8;
        }
        return arrayList;
    }

    public final String d() {
        if (this.f5987g == null) {
            return null;
        }
        String str = this.f5989i;
        int D12 = StringsKt.D1(str, '?', 0, 6) + 1;
        String substring = str.substring(D12, Hl.b.g(str, '#', D12, str.length()));
        Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final String e() {
        if (this.f5982b.length() == 0) {
            return "";
        }
        int length = this.f5981a.length() + 3;
        String str = this.f5989i;
        String substring = str.substring(length, Hl.b.f(length, str, str.length(), ":@"));
        Intrinsics.c(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof t) && Intrinsics.areEqual(((t) obj).f5989i, this.f5989i);
    }

    public final s f() {
        s sVar = new s();
        String scheme = this.f5981a;
        sVar.f5972a = scheme;
        sVar.f5973b = e();
        sVar.f5974c = a();
        sVar.f5975d = this.f5984d;
        Intrinsics.d(scheme, "scheme");
        int i10 = Intrinsics.areEqual(scheme, "http") ? 80 : Intrinsics.areEqual(scheme, Constants.SCHEME) ? 443 : -1;
        int i11 = this.f5985e;
        sVar.f5976e = i11 != i10 ? i11 : -1;
        ArrayList arrayList = sVar.f5977f;
        arrayList.clear();
        arrayList.addAll(c());
        String d7 = d();
        String str = null;
        sVar.f5978g = d7 != null ? C0405b.f(C0405b.b(d7, 0, 0, 211, " \"'<>#")) : null;
        if (this.f5988h != null) {
            String str2 = this.f5989i;
            str = str2.substring(StringsKt.D1(str2, '#', 0, 6) + 1);
            Intrinsics.c(str, "this as java.lang.String).substring(startIndex)");
        }
        sVar.f5979h = str;
        return sVar;
    }

    public final s g(String link) {
        Intrinsics.d(link, "link");
        try {
            s sVar = new s();
            sVar.c(this, link);
            return sVar;
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final String h() {
        s g8 = g("/...");
        Intrinsics.checkNotNull(g8);
        g8.getClass();
        g8.f5973b = C0405b.b("", 0, 0, 251, " \"':;<=>@[]^`{}|/\\?#");
        g8.f5974c = C0405b.b("", 0, 0, 251, " \"':;<=>@[]^`{}|/\\?#");
        return g8.a().f5989i;
    }

    public final int hashCode() {
        return this.f5989i.hashCode();
    }

    public final URI i() {
        s f6 = f();
        ArrayList arrayList = f6.f5977f;
        String str = f6.f5975d;
        f6.f5975d = str != null ? new Regex("[\"<>^`{|}]").d(str, "") : null;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.set(i10, C0405b.b((String) arrayList.get(i10), 0, 0, 227, "[]"));
        }
        ArrayList arrayList2 = f6.f5978g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i11 = 0; i11 < size2; i11++) {
                String str2 = (String) arrayList2.get(i11);
                arrayList2.set(i11, str2 != null ? C0405b.b(str2, 0, 0, 195, "\\^`{|}") : null);
            }
        }
        String str3 = f6.f5979h;
        f6.f5979h = str3 != null ? C0405b.b(str3, 0, 0, 163, " \"#<>\\^`{|}") : null;
        String sVar = f6.toString();
        try {
            return new URI(sVar);
        } catch (URISyntaxException e10) {
            try {
                URI create = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").d(sVar, ""));
                Intrinsics.c(create, "{\n      // Unlikely edge…Unexpected!\n      }\n    }");
                return create;
            } catch (Exception unused) {
                throw new RuntimeException(e10);
            }
        }
    }

    public final String toString() {
        return this.f5989i;
    }
}
