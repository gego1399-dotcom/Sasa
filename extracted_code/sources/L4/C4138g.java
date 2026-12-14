package l4;

import a.AbstractC1046a;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.l;

/* renamed from: l4.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4138g {

    /* renamed from: a, reason: collision with root package name */
    public final String f51261a;

    /* renamed from: b, reason: collision with root package name */
    public final String f51262b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f51263c;

    /* renamed from: d, reason: collision with root package name */
    public final int f51264d;

    /* renamed from: e, reason: collision with root package name */
    public final String f51265e;

    /* renamed from: f, reason: collision with root package name */
    public final int f51266f;

    /* renamed from: g, reason: collision with root package name */
    public final int f51267g;

    public C4138g(int i10, int i11, String name, String type, String str, boolean z5) {
        Intrinsics.d(name, "name");
        Intrinsics.d(type, "type");
        this.f51261a = name;
        this.f51262b = type;
        this.f51263c = z5;
        this.f51264d = i10;
        this.f51265e = str;
        this.f51266f = i11;
        String upperCase = type.toUpperCase(Locale.ROOT);
        Intrinsics.c(upperCase, "toUpperCase(...)");
        this.f51267g = StringsKt.w1(upperCase, "INT", false) ? 3 : (StringsKt.w1(upperCase, "CHAR", false) || StringsKt.w1(upperCase, "CLOB", false) || StringsKt.w1(upperCase, "TEXT", false)) ? 2 : StringsKt.w1(upperCase, "BLOB", false) ? 5 : (StringsKt.w1(upperCase, "REAL", false) || StringsKt.w1(upperCase, "FLOA", false) || StringsKt.w1(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C4138g) {
                boolean z5 = this.f51264d > 0;
                C4138g c4138g = (C4138g) obj;
                int i10 = c4138g.f51266f;
                if (z5 == (c4138g.f51264d > 0) && Intrinsics.areEqual(this.f51261a, c4138g.f51261a) && this.f51263c == c4138g.f51263c) {
                    String str = c4138g.f51265e;
                    int i11 = this.f51266f;
                    String str2 = this.f51265e;
                    if ((i11 != 1 || i10 != 2 || str2 == null || AbstractC1046a.t(str2, str)) && ((i11 != 2 || i10 != 1 || str == null || AbstractC1046a.t(str, str2)) && ((i11 == 0 || i11 != i10 || (str2 == null ? str == null : AbstractC1046a.t(str2, str))) && this.f51267g == c4138g.f51267g))) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f51261a.hashCode() * 31) + this.f51267g) * 31) + (this.f51263c ? 1231 : 1237)) * 31) + this.f51264d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("\n            |Column {\n            |   name = '");
        sb2.append(this.f51261a);
        sb2.append("',\n            |   type = '");
        sb2.append(this.f51262b);
        sb2.append("',\n            |   affinity = '");
        sb2.append(this.f51267g);
        sb2.append("',\n            |   notNull = '");
        sb2.append(this.f51263c);
        sb2.append("',\n            |   primaryKeyPosition = '");
        sb2.append(this.f51264d);
        sb2.append("',\n            |   defaultValue = '");
        String str = this.f51265e;
        if (str == null) {
            str = "undefined";
        }
        sb2.append(str);
        sb2.append("'\n            |}\n        ");
        return l.X0(l.Z0(sb2.toString()));
    }
}
