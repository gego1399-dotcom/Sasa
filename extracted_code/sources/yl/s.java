package yl;

import j6.C3927b;
import java.lang.annotation.Annotation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import nc.C4417u;
import q1.AbstractC4629a;
import q8.AbstractC4648a;
import r3.AbstractC4694c;
import xl.AbstractC5236d;

/* loaded from: classes.dex */
public abstract class s {

    /* renamed from: a, reason: collision with root package name */
    public static final t f58631a = new t();

    public static final SerialDescriptor a(SerialDescriptor serialDescriptor, C4417u module) {
        Intrinsics.d(serialDescriptor, "<this>");
        Intrinsics.d(module, "module");
        if (!Intrinsics.areEqual(serialDescriptor.l(), ul.i.f56471k)) {
            return serialDescriptor.isInline() ? a(serialDescriptor.g(0), module) : serialDescriptor;
        }
        AbstractC4629a.g(serialDescriptor, module);
        return serialDescriptor;
    }

    public static final byte b(char c2) {
        if (c2 < '~') {
            return C5361g.f58610b[c2];
        }
        return (byte) 0;
    }

    public static final int c(SerialDescriptor serialDescriptor, AbstractC5236d json, String name) {
        Intrinsics.d(serialDescriptor, "<this>");
        Intrinsics.d(json, "json");
        Intrinsics.d(name, "name");
        f(serialDescriptor, json);
        int c2 = serialDescriptor.c(name);
        if (c2 != -3 || !json.f57786a.f57811j) {
            return c2;
        }
        Oa.b e10 = AbstractC4648a.e(json);
        C3927b c3927b = new C3927b(22, serialDescriptor, json);
        e10.getClass();
        t tVar = f58631a;
        Object a2 = e10.a(serialDescriptor, tVar);
        if (a2 == null) {
            a2 = c3927b.invoke();
            ConcurrentHashMap concurrentHashMap = e10.f11264a;
            Object obj = concurrentHashMap.get(serialDescriptor);
            if (obj == null) {
                obj = new ConcurrentHashMap(2);
                concurrentHashMap.put(serialDescriptor, obj);
            }
            ((Map) obj).put(tVar, a2);
        }
        Integer num = (Integer) ((Map) a2).get(name);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public static final int d(SerialDescriptor serialDescriptor, AbstractC5236d json, String name, String suffix) {
        Intrinsics.d(serialDescriptor, "<this>");
        Intrinsics.d(json, "json");
        Intrinsics.d(name, "name");
        Intrinsics.d(suffix, "suffix");
        int c2 = c(serialDescriptor, json, name);
        if (c2 != -3) {
            return c2;
        }
        throw new sl.h(serialDescriptor.h() + " does not contain element with name '" + name + '\'' + suffix);
    }

    public static final boolean e(SerialDescriptor serialDescriptor, AbstractC5236d json) {
        Intrinsics.d(serialDescriptor, "<this>");
        Intrinsics.d(json, "json");
        if (json.f57786a.f57803b) {
            return true;
        }
        List annotations = serialDescriptor.getAnnotations();
        if ((annotations instanceof Collection) && annotations.isEmpty()) {
            return false;
        }
        Iterator it = annotations.iterator();
        while (it.hasNext()) {
            if (((Annotation) it.next()) instanceof xl.r) {
                return true;
            }
        }
        return false;
    }

    public static final void f(SerialDescriptor serialDescriptor, AbstractC5236d json) {
        Intrinsics.d(serialDescriptor, "<this>");
        Intrinsics.d(json, "json");
        Intrinsics.areEqual(serialDescriptor.l(), ul.k.f56473k);
    }

    public static final G g(SerialDescriptor desc, AbstractC5236d abstractC5236d) {
        Intrinsics.d(desc, "desc");
        P4.y l10 = desc.l();
        if (l10 instanceof ul.d) {
            return G.f58590f;
        }
        if (Intrinsics.areEqual(l10, ul.k.f56474l)) {
            return G.f58588d;
        }
        if (!Intrinsics.areEqual(l10, ul.k.m)) {
            return G.f58587c;
        }
        SerialDescriptor a2 = a(desc.g(0), abstractC5236d.f57787b);
        P4.y l11 = a2.l();
        if ((l11 instanceof ul.g) || Intrinsics.areEqual(l11, ul.j.f56472k)) {
            return G.f58589e;
        }
        if (abstractC5236d.f57786a.f57805d) {
            return G.f58588d;
        }
        throw AbstractC4694c.c(a2);
    }

    public static final String h(byte b7) {
        return b7 == 1 ? "quotation mark '\"'" : b7 == 2 ? "string escape sequence '\\'" : b7 == 4 ? "comma ','" : b7 == 5 ? "colon ':'" : b7 == 6 ? "start of the object '{'" : b7 == 7 ? "end of the object '}'" : b7 == 8 ? "start of the array '['" : b7 == 9 ? "end of the array ']'" : b7 == 10 ? "end of the input" : b7 == Byte.MAX_VALUE ? "invalid token" : "valid token";
    }
}
