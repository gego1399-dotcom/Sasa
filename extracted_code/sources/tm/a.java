package tm;

import Ml.g;
import com.adjust.sdk.Constants;
import de.C2959j;
import java.util.Hashtable;
import java.util.StringTokenizer;
import o2.C4479d;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: b, reason: collision with root package name */
    public static final Hashtable f55272b;

    /* renamed from: c, reason: collision with root package name */
    public static final Object[] f55273c;

    /* renamed from: d, reason: collision with root package name */
    public static /* synthetic */ Class f55274d;

    /* renamed from: a, reason: collision with root package name */
    public final ClassLoader f55275a;

    static {
        Hashtable hashtable = new Hashtable();
        f55272b = hashtable;
        hashtable.put("void", Void.TYPE);
        hashtable.put("boolean", Boolean.TYPE);
        hashtable.put("byte", Byte.TYPE);
        hashtable.put("char", Character.TYPE);
        hashtable.put("short", Short.TYPE);
        hashtable.put("int", Integer.TYPE);
        hashtable.put(Constants.LONG, Long.TYPE);
        hashtable.put("float", Float.TYPE);
        hashtable.put("double", Double.TYPE);
        f55273c = new Object[0];
    }

    public a(String str, Class cls) {
        this.f55275a = cls.getClassLoader();
    }

    public static Class a(String str, ClassLoader classLoader) {
        if (str.equals("*")) {
            return null;
        }
        Class cls = (Class) f55272b.get(str);
        if (cls != null) {
            return cls;
        }
        try {
            return classLoader == null ? Class.forName(str) : Class.forName(str, false, classLoader);
        } catch (ClassNotFoundException unused) {
            Class<?> cls2 = f55274d;
            if (cls2 == null) {
                try {
                    cls2 = Class.forName("java.lang.ClassNotFoundException");
                    f55274d = cls2;
                } catch (ClassNotFoundException e10) {
                    throw new NoClassDefFoundError(e10.getMessage());
                }
            }
            return cls2;
        }
    }

    public static C2959j b(sm.a aVar, Object obj, Object obj2) {
        return new C2959j(aVar, obj, obj2, f55273c, 16);
    }

    public static C2959j c(sm.a aVar, Object obj, Object obj2, Object obj3) {
        return new C2959j(aVar, obj, obj2, new Object[]{obj3}, 16);
    }

    public final g d(String str, String str2, String str3, String str4, String str5, String str6) {
        ClassLoader classLoader = this.f55275a;
        Class a2 = a(str2, classLoader);
        int parseInt = Integer.parseInt("1", 16);
        StringTokenizer stringTokenizer = new StringTokenizer(str3, ":");
        int countTokens = stringTokenizer.countTokens();
        Class[] clsArr = new Class[countTokens];
        for (int i10 = 0; i10 < countTokens; i10++) {
            clsArr[i10] = a(stringTokenizer.nextToken(), classLoader);
        }
        StringTokenizer stringTokenizer2 = new StringTokenizer(str4, ":");
        int countTokens2 = stringTokenizer2.countTokens();
        String[] strArr = new String[countTokens2];
        for (int i11 = 0; i11 < countTokens2; i11++) {
            strArr[i11] = stringTokenizer2.nextToken();
        }
        StringTokenizer stringTokenizer3 = new StringTokenizer(str5, ":");
        int countTokens3 = stringTokenizer3.countTokens();
        Class[] clsArr2 = new Class[countTokens3];
        for (int i12 = 0; i12 < countTokens3; i12++) {
            clsArr2[i12] = a(stringTokenizer3.nextToken(), classLoader);
        }
        Class a10 = a(str6, classLoader);
        g gVar = new g();
        gVar.f10457b = parseInt;
        gVar.f10458c = str;
        gVar.f10460e = a2;
        gVar.f10462g = clsArr;
        gVar.f10463h = a10;
        return gVar;
    }

    public final C4479d e(g gVar) {
        C4479d c4479d = new C4479d(15, false);
        c4479d.f53358b = gVar;
        return c4479d;
    }
}
