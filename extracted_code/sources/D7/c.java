package D7;

import B.I;
import Qj.g;
import java.util.Calendar;
import java.util.Date;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.p;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final g f3407d = new g(1, 12, 1);

    /* renamed from: a, reason: collision with root package name */
    public final O8.a f3408a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f3409b = LazyKt.lazy(new I(5, this));

    /* renamed from: c, reason: collision with root package name */
    public final Calendar f3410c;

    public c(O8.a aVar) {
        this.f3408a = aVar;
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        this.f3410c = calendar;
    }

    public final int a(String str) {
        Integer o12 = p.o1(str);
        Lazy lazy = this.f3409b;
        if (o12 != null) {
            if (o12.intValue() < 0) {
                o12 = null;
            }
            if (o12 != null) {
                int intValue = o12.intValue();
                String e22 = StringsKt.e2(2, String.valueOf(this.f3410c.get(1)));
                if ((str.length() == 1 && Intrinsics.e(StringsKt.B1(str), StringsKt.B1(e22)) < 0) || str.length() == 2) {
                    return intValue + 2000;
                }
                if (str.length() == 4) {
                    return intValue;
                }
                throw ((X9.a) lazy.getValue());
            }
        }
        throw ((X9.a) lazy.getValue());
    }
}
