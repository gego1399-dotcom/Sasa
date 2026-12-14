package ue;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import se.g;

/* loaded from: classes.dex */
public final class c implements se.f {

    /* renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f55479a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        f55479a = simpleDateFormat;
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
    }

    @Override // se.InterfaceC4801a
    public final void a(Object obj, Object obj2) {
        ((g) obj2).a(f55479a.format((Date) obj));
    }
}
