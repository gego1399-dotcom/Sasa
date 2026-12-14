package nc;

import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: nc.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4404n extends AbstractC4407o0 {

    /* renamed from: d, reason: collision with root package name */
    public long f52751d;

    /* renamed from: e, reason: collision with root package name */
    public String f52752e;

    @Override // nc.AbstractC4407o0
    public final boolean C() {
        Calendar calendar = Calendar.getInstance();
        this.f52751d = TimeUnit.MINUTES.convert(calendar.get(16) + calendar.get(15), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        String lowerCase = language.toLowerCase(locale2);
        String lowerCase2 = locale.getCountry().toLowerCase(locale2);
        this.f52752e = Rh.C.u(new StringBuilder(String.valueOf(lowerCase).length() + 1 + String.valueOf(lowerCase2).length()), lowerCase, "-", lowerCase2);
        return false;
    }

    public final long F() {
        D();
        return this.f52751d;
    }

    public final String G() {
        D();
        return this.f52752e;
    }
}
