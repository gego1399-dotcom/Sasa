package dc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class h1 {

    /* renamed from: d, reason: collision with root package name */
    public static final String f42121d = new String("");

    /* renamed from: a, reason: collision with root package name */
    public final int f42122a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f42123b;

    /* renamed from: c, reason: collision with root package name */
    public final List f42124c;

    public h1(Integer num, Object obj, ArrayList arrayList) {
        this.f42122a = num.intValue();
        this.f42123b = obj;
        this.f42124c = Collections.unmodifiableList(arrayList);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof h1) && ((h1) obj).f42123b.equals(this.f42123b);
    }

    public final int hashCode() {
        return this.f42123b.hashCode();
    }

    public final String toString() {
        Object obj = this.f42123b;
        if (obj != null) {
            return obj.toString();
        }
        AbstractC2931r0.t("Fail to convert a null object to string");
        return f42121d;
    }
}
