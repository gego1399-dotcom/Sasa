package le;

import A.B;

/* loaded from: classes3.dex */
public class c implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final c f51389b = new c("[MIN_NAME]");

    /* renamed from: c, reason: collision with root package name */
    public static final c f51390c = new c("[MAX_KEY]");

    /* renamed from: d, reason: collision with root package name */
    public static final c f51391d = new c(".priority");

    /* renamed from: e, reason: collision with root package name */
    public static final c f51392e = new c(".info");

    /* renamed from: a, reason: collision with root package name */
    public final String f51393a;

    public c(String str) {
        this.f51393a = str;
    }

    public static c b(String str) {
        Integer g8 = ge.k.g(str);
        if (g8 != null) {
            return new b(str, g8.intValue());
        }
        if (str.equals(".priority")) {
            return f51391d;
        }
        ge.k.c(!str.contains("/"));
        return new c(str);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(c cVar) {
        if (this == cVar) {
            return 0;
        }
        String str = this.f51393a;
        if (!str.equals("[MIN_NAME]")) {
            String str2 = cVar.f51393a;
            if (!str2.equals("[MAX_KEY]")) {
                if (str2.equals("[MIN_NAME]") || str.equals("[MAX_KEY]")) {
                    return 1;
                }
                if (!(this instanceof b)) {
                    if (cVar instanceof b) {
                        return 1;
                    }
                    return str.compareTo(str2);
                }
                if (cVar instanceof b) {
                    int c2 = cVar.c();
                    char[] cArr = ge.k.f45331a;
                    int i10 = ((b) this).f51388f;
                    int i11 = i10 < c2 ? -1 : i10 == c2 ? 0 : 1;
                    if (i11 != 0) {
                        return i11;
                    }
                    int length = str.length();
                    int length2 = str2.length();
                    if (length < length2) {
                        return -1;
                    }
                    return length == length2 ? 0 : 1;
                }
            }
        }
        return -1;
    }

    public int c() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        return this.f51393a.equals(((c) obj).f51393a);
    }

    public final int hashCode() {
        return this.f51393a.hashCode();
    }

    public String toString() {
        return B.q(new StringBuilder("ChildKey(\""), this.f51393a, "\")");
    }
}
