package Em;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: Em.v, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0316v {

    /* renamed from: a, reason: collision with root package name */
    public final Class f4466a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f4467b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f4468c;

    /* renamed from: d, reason: collision with root package name */
    public final List f4469d;

    public C0316v(Class cls, Object obj, Method method, ArrayList arrayList) {
        this.f4466a = cls;
        this.f4467b = obj;
        this.f4468c = method;
        this.f4469d = Collections.unmodifiableList(arrayList);
    }

    public final String toString() {
        return String.format("%s.%s() %s", this.f4466a.getName(), this.f4468c.getName(), this.f4469d);
    }
}
