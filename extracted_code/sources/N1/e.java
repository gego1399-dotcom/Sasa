package N1;

import android.os.LocaleList;
import java.util.Locale;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: b, reason: collision with root package name */
    public static final e f10489b = new e(new f(new LocaleList(new Locale[0])));

    /* renamed from: a, reason: collision with root package name */
    public final f f10490a;

    public e(f fVar) {
        this.f10490a = fVar;
    }

    public static e a(String str) {
        if (str == null || str.isEmpty()) {
            return f10489b;
        }
        String[] split = str.split(",", -1);
        int length = split.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = Locale.forLanguageTag(split[i10]);
        }
        return new e(new f(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.f10490a.equals(((e) obj).f10490a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10490a.f10491a.hashCode();
    }

    public final String toString() {
        return this.f10490a.f10491a.toString();
    }
}
