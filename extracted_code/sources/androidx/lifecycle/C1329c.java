package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1329c {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f21706a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f21707b;

    public C1329c(HashMap hashMap) {
        this.f21707b = hashMap;
        for (Map.Entry entry : hashMap.entrySet()) {
            EnumC1342p enumC1342p = (EnumC1342p) entry.getValue();
            List list = (List) this.f21706a.get(enumC1342p);
            if (list == null) {
                list = new ArrayList();
                this.f21706a.put(enumC1342p, list);
            }
            list.add((C1330d) entry.getKey());
        }
    }

    public static void a(List list, InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p, Object obj) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C1330d c1330d = (C1330d) list.get(size);
                Method method = c1330d.f21714b;
                try {
                    int i10 = c1330d.f21713a;
                    if (i10 == 0) {
                        method.invoke(obj, null);
                    } else if (i10 == 1) {
                        method.invoke(obj, interfaceC1349x);
                    } else if (i10 == 2) {
                        method.invoke(obj, interfaceC1349x, enumC1342p);
                    }
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                } catch (InvocationTargetException e11) {
                    throw new RuntimeException("Failed to call observer method", e11.getCause());
                }
            }
        }
    }
}
