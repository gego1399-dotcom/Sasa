package he;

import A.B;
import Rh.C;
import Yd.d;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: he.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3595b {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f46366a = new ConcurrentHashMap();

    public static Object a(Object obj) {
        Object obj2;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            if ((obj instanceof Float) || (obj instanceof Double)) {
                Number number = (Number) obj;
                double doubleValue = number.doubleValue();
                return (doubleValue > 9.223372036854776E18d || doubleValue < -9.223372036854776E18d || Math.floor(doubleValue) != doubleValue) ? Double.valueOf(doubleValue) : Long.valueOf(number.longValue());
            }
            if ((obj instanceof Long) || (obj instanceof Integer)) {
                return obj;
            }
            throw new d(B.m("Numbers of type ", obj.getClass().getSimpleName(), " are not supported, please use an int, long, float or double"));
        }
        if ((obj instanceof String) || (obj instanceof Boolean)) {
            return obj;
        }
        if (obj instanceof Character) {
            throw new d("Characters are not supported, please use Strings");
        }
        if (obj instanceof Map) {
            HashMap hashMap = new HashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                Object key = entry.getKey();
                if (!(key instanceof String)) {
                    throw new d("Maps with non-string keys are not supported");
                }
                hashMap.put((String) key, a(entry.getValue()));
            }
            return hashMap;
        }
        if (obj instanceof Collection) {
            if (!(obj instanceof List)) {
                throw new d("Serializing Collections is not supported, please use Lists instead");
            }
            List list = (List) obj;
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(a(it.next()));
            }
            return arrayList;
        }
        if (obj.getClass().isArray()) {
            throw new d("Serializing Arrays is not supported, please use Lists instead");
        }
        if (obj instanceof Enum) {
            return ((Enum) obj).name();
        }
        Class<?> cls = obj.getClass();
        ConcurrentHashMap concurrentHashMap = f46366a;
        C3594a c3594a = (C3594a) concurrentHashMap.get(cls);
        if (c3594a == null) {
            c3594a = new C3594a(cls);
            concurrentHashMap.put(cls, c3594a);
        }
        HashMap hashMap2 = c3594a.f46363c;
        Class cls2 = c3594a.f46361a;
        if (!cls2.isAssignableFrom(obj.getClass())) {
            throw new IllegalArgumentException("Can't serialize object of class " + obj.getClass() + " with BeanMapper for class " + cls2);
        }
        HashMap hashMap3 = new HashMap();
        for (String str : c3594a.f46362b.values()) {
            if (hashMap2.containsKey(str)) {
                try {
                    obj2 = ((Method) hashMap2.get(str)).invoke(obj, null);
                } catch (IllegalAccessException e10) {
                    throw new RuntimeException(e10);
                } catch (InvocationTargetException e11) {
                    throw new RuntimeException(e11);
                }
            } else {
                Field field = (Field) c3594a.f46365e.get(str);
                if (field == null) {
                    throw new IllegalStateException(C.p("Bean property without field or getter:", str));
                }
                try {
                    obj2 = field.get(obj);
                } catch (IllegalAccessException e12) {
                    throw new RuntimeException(e12);
                }
            }
            hashMap3.put(str, a(obj2));
        }
        return hashMap3;
    }
}
