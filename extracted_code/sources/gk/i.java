package gk;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qk.InterfaceC4668a;
import zk.C5435f;

/* loaded from: classes4.dex */
public final class i extends AbstractC3412g implements InterfaceC4668a {

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f45502b;

    public i(C5435f c5435f, Object[] objArr) {
        super(c5435f);
        this.f45502b = objArr;
    }

    public final ArrayList a() {
        Object[] objArr = this.f45502b;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object value : objArr) {
            Intrinsics.checkNotNull(value);
            Intrinsics.d(value, "value");
            Class<?> cls = value.getClass();
            List list = AbstractC3410e.f45495a;
            arrayList.add(Enum.class.isAssignableFrom(cls) ? new w(null, (Enum) value) : value instanceof Annotation ? new C3413h(null, (Annotation) value) : value instanceof Object[] ? new i(null, (Object[]) value) : value instanceof Class ? new s(null, (Class) value) : new y(null, value));
        }
        return arrayList;
    }
}
