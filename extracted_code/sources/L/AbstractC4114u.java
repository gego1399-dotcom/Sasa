package l;

import android.content.res.Configuration;
import android.os.LocaleList;

/* renamed from: l.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4114u {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static N1.e b(Configuration configuration) {
        return N1.e.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(N1.e eVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(eVar.f10490a.f10491a.toLanguageTags()));
    }

    public static void d(Configuration configuration, N1.e eVar) {
        configuration.setLocales(LocaleList.forLanguageTags(eVar.f10490a.f10491a.toLanguageTags()));
    }
}
