package Ak;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF2' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes4.dex */
public class T {

    /* renamed from: c, reason: collision with root package name */
    public static final T f882c;

    /* renamed from: d, reason: collision with root package name */
    public static final T f883d;

    /* renamed from: e, reason: collision with root package name */
    public static final P f884e;

    /* renamed from: f, reason: collision with root package name */
    public static final Q f885f;

    /* renamed from: g, reason: collision with root package name */
    public static final T f886g;

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ T[] f887h;

    /* renamed from: a, reason: collision with root package name */
    public final U f888a;

    /* renamed from: b, reason: collision with root package name */
    public final int f889b;

    /* JADX INFO: Fake field, exist only in values array */
    T EF0;

    /* JADX INFO: Fake field, exist only in values array */
    T EF1;

    /* JADX INFO: Fake field, exist only in values array */
    T EF2;

    static {
        T t9 = new T("DOUBLE", 0, U.f893e, 1);
        T t10 = new T("FLOAT", 1, U.f892d, 5);
        U u = U.f891c;
        T t11 = new T("INT64", 2, u, 0);
        T t12 = new T("UINT64", 3, u, 0);
        U u6 = U.f890b;
        T t13 = new T("INT32", 4, u6, 0);
        f882c = t13;
        T t14 = new T("FIXED64", 5, u, 1);
        T t15 = new T("FIXED32", 6, u6, 5);
        T t16 = new T("BOOL", 7, U.f894f, 0);
        f883d = t16;
        O o3 = new O("STRING", 8, U.f895g, 2);
        U u10 = U.f898j;
        P p10 = new P("GROUP", 9, u10, 3);
        f884e = p10;
        Q q5 = new Q("MESSAGE", 10, u10, 2);
        f885f = q5;
        S s6 = new S("BYTES", 11, U.f896h, 2);
        T t17 = new T("UINT32", 12, u6, 0);
        T t18 = new T("ENUM", 13, U.f897i, 0);
        f886g = t18;
        f887h = new T[]{t9, t10, t11, t12, t13, t14, t15, t16, o3, p10, q5, s6, t17, t18, new T("SFIXED32", 14, u6, 5), new T("SFIXED64", 15, u, 1), new T("SINT32", 16, u6, 0), new T("SINT64", 17, u, 0)};
    }

    public T(String str, int i10, U u, int i11) {
        this.f888a = u;
        this.f889b = i11;
    }

    public static T valueOf(String str) {
        return (T) Enum.valueOf(T.class, str);
    }

    public static T[] values() {
        return (T[]) f887h.clone();
    }

    public boolean a() {
        return !(this instanceof O);
    }
}
