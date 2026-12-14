package l;

import android.app.LocaleManager;
import android.os.LocaleList;

/* renamed from: l.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC4107n {
    public static LocaleList a(Object obj) {
        return ((LocaleManager) obj).getApplicationLocales();
    }

    public static void b(Object obj, LocaleList localeList) {
        ((LocaleManager) obj).setApplicationLocales(localeList);
    }
}
