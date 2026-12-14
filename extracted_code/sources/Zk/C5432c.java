package zk;

/* renamed from: zk.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5432c {

    /* renamed from: c, reason: collision with root package name */
    public static final C5432c f59205c = new C5432c("");

    /* renamed from: a, reason: collision with root package name */
    public final C5434e f59206a;

    /* renamed from: b, reason: collision with root package name */
    public transient C5432c f59207b;

    public C5432c(String str) {
        if (str != null) {
            this.f59206a = new C5434e(str, this);
        } else {
            a(1);
            throw null;
        }
    }

    public static /* synthetic */ void a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            case 8:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = "name";
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
                objArr[2] = "startsWith";
                break;
            case 13:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String format = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(format);
            case 8:
            default:
                throw new IllegalArgumentException(format);
        }
    }

    public static C5432c j(C5435f c5435f) {
        if (c5435f != null) {
            return new C5432c(new C5434e(c5435f.b(), f59205c.i(), c5435f));
        }
        a(13);
        throw null;
    }

    public final String b() {
        String str = this.f59206a.f59211a;
        if (str != null) {
            return str;
        }
        C5434e.a(4);
        throw null;
    }

    public final C5432c c(C5435f c5435f) {
        if (c5435f != null) {
            return new C5432c(this.f59206a.b(c5435f), this);
        }
        a(8);
        throw null;
    }

    public final boolean d() {
        return this.f59206a.f59211a.isEmpty();
    }

    public final C5432c e() {
        C5432c c5432c = this.f59207b;
        if (c5432c != null) {
            return c5432c;
        }
        if (d()) {
            throw new IllegalStateException("root");
        }
        C5434e c5434e = this.f59206a;
        C5434e c5434e2 = c5434e.f59213c;
        if (c5434e2 == null) {
            if (c5434e.f59211a.isEmpty()) {
                throw new IllegalStateException("root");
            }
            c5434e.c();
            c5434e2 = c5434e.f59213c;
            if (c5434e2 == null) {
                C5434e.a(8);
                throw null;
            }
        }
        C5432c c5432c2 = new C5432c(c5434e2);
        this.f59207b = c5432c2;
        return c5432c2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5432c) && this.f59206a.equals(((C5432c) obj).f59206a);
    }

    public final C5435f f() {
        C5435f f6 = this.f59206a.f();
        if (f6 != null) {
            return f6;
        }
        a(9);
        throw null;
    }

    public final C5435f g() {
        C5434e c5434e = this.f59206a;
        if (c5434e.f59211a.isEmpty()) {
            C5435f c5435f = C5434e.f59208e;
            if (c5435f != null) {
                return c5435f;
            }
            C5434e.a(12);
            throw null;
        }
        C5435f f6 = c5434e.f();
        if (f6 != null) {
            return f6;
        }
        C5434e.a(13);
        throw null;
    }

    public final boolean h(C5435f c5435f) {
        if (c5435f == null) {
            a(12);
            throw null;
        }
        String str = this.f59206a.f59211a;
        if (str.isEmpty()) {
            return false;
        }
        int indexOf = str.indexOf(46);
        String b7 = c5435f.b();
        if (indexOf == -1) {
            indexOf = Math.max(str.length(), b7.length());
        }
        return str.regionMatches(0, b7, 0, indexOf);
    }

    public final int hashCode() {
        return this.f59206a.f59211a.hashCode();
    }

    public final C5434e i() {
        C5434e c5434e = this.f59206a;
        if (c5434e != null) {
            return c5434e;
        }
        a(5);
        throw null;
    }

    public final String toString() {
        return this.f59206a.toString();
    }

    public C5432c(C5434e c5434e) {
        this.f59206a = c5434e;
    }

    public C5432c(C5434e c5434e, C5432c c5432c) {
        this.f59206a = c5434e;
        this.f59207b = c5432c;
    }
}
