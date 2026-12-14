package Oi;

import L6.E;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final TimeZone f11452a = TimeZone.getTimeZone("GMT");

    public static final d a(Long l10) {
        Calendar calendar = Calendar.getInstance(f11452a, Locale.ROOT);
        Intrinsics.checkNotNull(calendar);
        Intrinsics.d(calendar, "<this>");
        if (l10 != null) {
            calendar.setTimeInMillis(l10.longValue());
        }
        int i10 = calendar.get(16) + calendar.get(15);
        int i11 = calendar.get(13);
        int i12 = calendar.get(12);
        int i13 = calendar.get(11);
        int i14 = (calendar.get(7) + 5) % 7;
        f.f11467a.getClass();
        f fVar = (f) f.f11469c.get(i14);
        int i15 = calendar.get(5);
        int i16 = calendar.get(6);
        E e10 = e.f11464a;
        int i17 = calendar.get(2);
        e10.getClass();
        return new d(i11, i12, i13, fVar, i15, i16, (e) e.f11466c.get(i17), calendar.get(1), calendar.getTimeInMillis() + i10);
    }
}
