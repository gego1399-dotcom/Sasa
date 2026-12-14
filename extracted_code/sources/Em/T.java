package Em;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.LinkedHashSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class T {

    /* renamed from: y, reason: collision with root package name */
    public static final Pattern f4376y = Pattern.compile("\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}");

    /* renamed from: z, reason: collision with root package name */
    public static final Pattern f4377z = Pattern.compile("[a-zA-Z][a-zA-Z0-9_-]*");

    /* renamed from: a, reason: collision with root package name */
    public final Y f4378a;

    /* renamed from: b, reason: collision with root package name */
    public final Class f4379b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f4380c;

    /* renamed from: d, reason: collision with root package name */
    public final Annotation[] f4381d;

    /* renamed from: e, reason: collision with root package name */
    public final Annotation[][] f4382e;

    /* renamed from: f, reason: collision with root package name */
    public final Type[] f4383f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f4384g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f4385h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f4386i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f4387j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f4388k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4389l;
    public boolean m;
    public boolean n;

    /* renamed from: o, reason: collision with root package name */
    public String f4390o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f4391p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4392q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f4393r;

    /* renamed from: s, reason: collision with root package name */
    public String f4394s;

    /* renamed from: t, reason: collision with root package name */
    public Gl.r f4395t;
    public Gl.w u;

    /* renamed from: v, reason: collision with root package name */
    public LinkedHashSet f4396v;

    /* renamed from: w, reason: collision with root package name */
    public e0[] f4397w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f4398x;

    public T(Y y6, Class cls, Method method) {
        this.f4378a = y6;
        this.f4379b = cls;
        this.f4380c = method;
        this.f4381d = method.getAnnotations();
        this.f4383f = method.getGenericParameterTypes();
        this.f4382e = method.getParameterAnnotations();
    }

    public static Class a(Class cls) {
        return Boolean.TYPE == cls ? Boolean.class : Byte.TYPE == cls ? Byte.class : Character.TYPE == cls ? Character.class : Double.TYPE == cls ? Double.class : Float.TYPE == cls ? Float.class : Integer.TYPE == cls ? Integer.class : Long.TYPE == cls ? Long.class : Short.TYPE == cls ? Short.class : cls;
    }

    public final void b(String str, String str2, boolean z5) {
        String str3 = this.f4390o;
        Method method = this.f4380c;
        if (str3 != null) {
            throw e0.l(method, null, "Only one HTTP method is allowed. Found: %s and %s.", str3, str);
        }
        this.f4390o = str;
        this.f4391p = z5;
        if (str2.isEmpty()) {
            return;
        }
        int indexOf = str2.indexOf(63);
        Pattern pattern = f4376y;
        if (indexOf != -1 && indexOf < str2.length() - 1) {
            String substring = str2.substring(indexOf + 1);
            if (pattern.matcher(substring).find()) {
                throw e0.l(method, null, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query.", substring);
            }
        }
        this.f4394s = str2;
        Matcher matcher = pattern.matcher(str2);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        while (matcher.find()) {
            linkedHashSet.add(matcher.group(1));
        }
        this.f4396v = linkedHashSet;
    }

    public final void c(int i10, Type type) {
        if (e0.j(type)) {
            throw e0.m(this.f4380c, i10, "Parameter type must not include a type variable or wildcard: %s", type);
        }
    }
}
