package zk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: zk.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5434e {

    /* renamed from: e, reason: collision with root package name */
    public static final C5435f f59208e = C5435f.g("<root>");

    /* renamed from: f, reason: collision with root package name */
    public static final Pattern f59209f = Pattern.compile("\\.");

    /* renamed from: g, reason: collision with root package name */
    public static final C5433d f59210g = new C5433d();

    /* renamed from: a, reason: collision with root package name */
    public final String f59211a;

    /* renamed from: b, reason: collision with root package name */
    public transient C5432c f59212b;

    /* renamed from: c, reason: collision with root package name */
    public transient C5434e f59213c;

    /* renamed from: d, reason: collision with root package name */
    public transient C5435f f59214d;

    public C5434e(String str, C5432c c5432c) {
        if (str == null) {
            a(0);
            throw null;
        }
        this.f59211a = str;
        this.f59212b = c5432c;
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 9:
            case 15:
            case 16:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                i11 = 2;
                break;
            case 9:
            case 15:
            case 16:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        if (i10 != 1) {
            switch (i10) {
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 17:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                    break;
                case 9:
                    objArr[0] = "name";
                    break;
                case 15:
                    objArr[0] = "segment";
                    break;
                case 16:
                    objArr[0] = "shortName";
                    break;
                default:
                    objArr[0] = "fqName";
                    break;
            }
        } else {
            objArr[0] = "safe";
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
            case 6:
                objArr[1] = "toSafe";
                break;
            case 7:
            case 8:
                objArr[1] = "parent";
                break;
            case 9:
            case 15:
            case 16:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqNameUnsafe";
                break;
            case 10:
            case 11:
                objArr[1] = "shortName";
                break;
            case 12:
            case 13:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 14:
                objArr[1] = "pathSegments";
                break;
            case 17:
                objArr[1] = "toString";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                break;
            case 9:
                objArr[2] = "child";
                break;
            case 15:
                objArr[2] = "startsWith";
                break;
            case 16:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 17:
                throw new IllegalStateException(format);
            case 9:
            case 15:
            case 16:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public final C5434e b(C5435f c5435f) {
        String str;
        if (c5435f == null) {
            a(9);
            throw null;
        }
        String str2 = this.f59211a;
        if (str2.isEmpty()) {
            str = c5435f.b();
        } else {
            str = str2 + "." + c5435f.b();
        }
        return new C5434e(str, this, c5435f);
    }

    public final void c() {
        String str = this.f59211a;
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf >= 0) {
            this.f59214d = C5435f.d(str.substring(lastIndexOf + 1));
            this.f59213c = new C5434e(str.substring(0, lastIndexOf));
        } else {
            this.f59214d = C5435f.d(str);
            this.f59213c = C5432c.f59205c.i();
        }
    }

    public final boolean d() {
        if (this.f59212b != null) {
            return true;
        }
        String str = this.f59211a;
        if (str != null) {
            return str.indexOf(60) < 0;
        }
        a(4);
        throw null;
    }

    public final List e() {
        List list;
        String str = this.f59211a;
        if (str.isEmpty()) {
            list = Collections.EMPTY_LIST;
        } else {
            String[] split = f59209f.split(str);
            Intrinsics.d(split, "<this>");
            C5433d transform = f59210g;
            Intrinsics.d(transform, "transform");
            ArrayList arrayList = new ArrayList(split.length);
            for (String str2 : split) {
                arrayList.add(C5435f.d(str2));
            }
            list = arrayList;
        }
        if (list != null) {
            return list;
        }
        a(14);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5434e) && this.f59211a.equals(((C5434e) obj).f59211a);
    }

    public final C5435f f() {
        C5435f c5435f = this.f59214d;
        if (c5435f != null) {
            if (c5435f != null) {
                return c5435f;
            }
            a(10);
            throw null;
        }
        if (this.f59211a.isEmpty()) {
            throw new IllegalStateException("root");
        }
        c();
        C5435f c5435f2 = this.f59214d;
        if (c5435f2 != null) {
            return c5435f2;
        }
        a(11);
        throw null;
    }

    public final C5432c g() {
        C5432c c5432c = this.f59212b;
        if (c5432c != null) {
            return c5432c;
        }
        C5432c c5432c2 = new C5432c(this);
        this.f59212b = c5432c2;
        return c5432c2;
    }

    public final int hashCode() {
        return this.f59211a.hashCode();
    }

    public final String toString() {
        String str = this.f59211a;
        if (str.isEmpty()) {
            str = f59208e.b();
        }
        if (str != null) {
            return str;
        }
        a(17);
        throw null;
    }

    public C5434e(String str) {
        if (str != null) {
            this.f59211a = str;
        } else {
            a(2);
            throw null;
        }
    }

    public C5434e(String str, C5434e c5434e, C5435f c5435f) {
        if (str != null) {
            this.f59211a = str;
            this.f59213c = c5434e;
            this.f59214d = c5435f;
            return;
        }
        a(3);
        throw null;
    }
}
