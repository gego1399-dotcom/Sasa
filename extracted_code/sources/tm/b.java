package tm;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: e, reason: collision with root package name */
    public static final b f55276e;

    /* renamed from: a, reason: collision with root package name */
    public boolean f55277a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f55278b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f55279c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f55280d;

    static {
        b bVar = new b();
        bVar.f55277a = true;
        bVar.f55278b = true;
        bVar.f55279c = false;
        bVar.f55280d = false;
        f55276e = bVar;
        bVar.f55277a = true;
        bVar.f55278b = true;
        bVar.f55279c = false;
        bVar.f55280d = false;
    }

    public static String a(Class cls, String str, boolean z5) {
        if (cls == null) {
            return "ANONYMOUS";
        }
        if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(a(componentType, componentType.getName(), z5));
            stringBuffer.append("[]");
            return stringBuffer.toString();
        }
        if (!z5) {
            return str.replace('$', '.');
        }
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1) {
            str = str.substring(lastIndexOf + 1);
        }
        return str.replace('$', '.');
    }
}
