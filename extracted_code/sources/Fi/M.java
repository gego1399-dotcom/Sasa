package Fi;

import B.C0132e;
import io.ktor.utils.io.T;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

@sl.g(with = P.class)
/* loaded from: classes4.dex */
public final class M implements Serializable {
    public static final L Companion = new L();

    /* renamed from: a, reason: collision with root package name */
    public final String f5194a;

    /* renamed from: b, reason: collision with root package name */
    public final int f5195b;

    /* renamed from: c, reason: collision with root package name */
    public final String f5196c;

    /* renamed from: d, reason: collision with root package name */
    public final String f5197d;

    /* renamed from: e, reason: collision with root package name */
    public final String f5198e;

    /* renamed from: f, reason: collision with root package name */
    public final Lazy f5199f;

    /* renamed from: g, reason: collision with root package name */
    public final H f5200g;

    /* renamed from: h, reason: collision with root package name */
    public final H f5201h;

    /* renamed from: i, reason: collision with root package name */
    public final Lazy f5202i;

    /* renamed from: j, reason: collision with root package name */
    public final Lazy f5203j;

    /* renamed from: k, reason: collision with root package name */
    public final Lazy f5204k;

    /* renamed from: l, reason: collision with root package name */
    public final Lazy f5205l;
    public final Lazy m;
    public final Lazy n;

    public M(H h6, String host, int i10, ArrayList arrayList, B parameters, String fragment, String str, String str2, String str3) {
        Intrinsics.d(host, "host");
        Intrinsics.d(parameters, "parameters");
        Intrinsics.d(fragment, "fragment");
        this.f5194a = host;
        this.f5195b = i10;
        this.f5196c = str;
        this.f5197d = str2;
        this.f5198e = str3;
        if (i10 < 0 || i10 >= 65536) {
            throw new IllegalArgumentException(j0.f.f(i10, "Port must be between 0 and 65535, or 0 if not set. Provided: ").toString());
        }
        this.f5199f = LazyKt.lazy(new J(0, arrayList));
        this.f5200g = h6;
        this.f5201h = h6 == null ? H.f5185c : h6;
        this.f5202i = LazyKt.lazy(new C0132e(5, arrayList, this));
        final int i11 = 0;
        this.f5203j = LazyKt.lazy(new Function0(this) { // from class: Fi.K

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M f5193b;

            {
                this.f5193b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int s12;
                int i12 = i11;
                M m = this.f5193b;
                switch (i12) {
                    case 0:
                        String str4 = m.f5198e;
                        int D12 = StringsKt.D1(str4, '?', 0, 6) + 1;
                        if (D12 == 0) {
                            return "";
                        }
                        int D13 = StringsKt.D1(str4, '#', D12, 4);
                        if (D13 == -1) {
                            String substring = str4.substring(D12);
                            Intrinsics.c(substring, "substring(...)");
                            return substring;
                        }
                        String substring2 = str4.substring(D12, D13);
                        Intrinsics.c(substring2, "substring(...)");
                        return substring2;
                    case 1:
                        String str5 = m.f5198e;
                        int D14 = StringsKt.D1(str5, '/', m.f5201h.f5188a.length() + 3, 4);
                        if (D14 == -1) {
                            return "";
                        }
                        int D15 = StringsKt.D1(str5, '#', D14, 4);
                        if (D15 == -1) {
                            String substring3 = str5.substring(D14);
                            Intrinsics.c(substring3, "substring(...)");
                            return substring3;
                        }
                        String substring4 = str5.substring(D14, D15);
                        Intrinsics.c(substring4, "substring(...)");
                        return substring4;
                    case 2:
                        String str6 = m.f5198e;
                        String str7 = m.f5196c;
                        if (str7 == null) {
                            return null;
                        }
                        if (str7.length() == 0) {
                            return "";
                        }
                        int length = m.f5201h.f5188a.length() + 3;
                        s12 = StringsKt__StringsKt.s1(str6, new char[]{':', '@'}, length, false);
                        String substring5 = str6.substring(length, s12);
                        Intrinsics.c(substring5, "substring(...)");
                        return substring5;
                    case 3:
                        String str8 = m.f5198e;
                        String str9 = m.f5197d;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        String substring6 = str8.substring(StringsKt.D1(str8, ':', m.f5201h.f5188a.length() + 3, 4) + 1, StringsKt.D1(str8, '@', 0, 6));
                        Intrinsics.c(substring6, "substring(...)");
                        return substring6;
                    default:
                        String str10 = m.f5198e;
                        int D16 = StringsKt.D1(str10, '#', 0, 6) + 1;
                        if (D16 == 0) {
                            return "";
                        }
                        String substring7 = str10.substring(D16);
                        Intrinsics.c(substring7, "substring(...)");
                        return substring7;
                }
            }
        });
        final int i12 = 1;
        this.f5204k = LazyKt.lazy(new Function0(this) { // from class: Fi.K

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M f5193b;

            {
                this.f5193b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int s12;
                int i122 = i12;
                M m = this.f5193b;
                switch (i122) {
                    case 0:
                        String str4 = m.f5198e;
                        int D12 = StringsKt.D1(str4, '?', 0, 6) + 1;
                        if (D12 == 0) {
                            return "";
                        }
                        int D13 = StringsKt.D1(str4, '#', D12, 4);
                        if (D13 == -1) {
                            String substring = str4.substring(D12);
                            Intrinsics.c(substring, "substring(...)");
                            return substring;
                        }
                        String substring2 = str4.substring(D12, D13);
                        Intrinsics.c(substring2, "substring(...)");
                        return substring2;
                    case 1:
                        String str5 = m.f5198e;
                        int D14 = StringsKt.D1(str5, '/', m.f5201h.f5188a.length() + 3, 4);
                        if (D14 == -1) {
                            return "";
                        }
                        int D15 = StringsKt.D1(str5, '#', D14, 4);
                        if (D15 == -1) {
                            String substring3 = str5.substring(D14);
                            Intrinsics.c(substring3, "substring(...)");
                            return substring3;
                        }
                        String substring4 = str5.substring(D14, D15);
                        Intrinsics.c(substring4, "substring(...)");
                        return substring4;
                    case 2:
                        String str6 = m.f5198e;
                        String str7 = m.f5196c;
                        if (str7 == null) {
                            return null;
                        }
                        if (str7.length() == 0) {
                            return "";
                        }
                        int length = m.f5201h.f5188a.length() + 3;
                        s12 = StringsKt__StringsKt.s1(str6, new char[]{':', '@'}, length, false);
                        String substring5 = str6.substring(length, s12);
                        Intrinsics.c(substring5, "substring(...)");
                        return substring5;
                    case 3:
                        String str8 = m.f5198e;
                        String str9 = m.f5197d;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        String substring6 = str8.substring(StringsKt.D1(str8, ':', m.f5201h.f5188a.length() + 3, 4) + 1, StringsKt.D1(str8, '@', 0, 6));
                        Intrinsics.c(substring6, "substring(...)");
                        return substring6;
                    default:
                        String str10 = m.f5198e;
                        int D16 = StringsKt.D1(str10, '#', 0, 6) + 1;
                        if (D16 == 0) {
                            return "";
                        }
                        String substring7 = str10.substring(D16);
                        Intrinsics.c(substring7, "substring(...)");
                        return substring7;
                }
            }
        });
        final int i13 = 2;
        this.f5205l = LazyKt.lazy(new Function0(this) { // from class: Fi.K

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M f5193b;

            {
                this.f5193b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int s12;
                int i122 = i13;
                M m = this.f5193b;
                switch (i122) {
                    case 0:
                        String str4 = m.f5198e;
                        int D12 = StringsKt.D1(str4, '?', 0, 6) + 1;
                        if (D12 == 0) {
                            return "";
                        }
                        int D13 = StringsKt.D1(str4, '#', D12, 4);
                        if (D13 == -1) {
                            String substring = str4.substring(D12);
                            Intrinsics.c(substring, "substring(...)");
                            return substring;
                        }
                        String substring2 = str4.substring(D12, D13);
                        Intrinsics.c(substring2, "substring(...)");
                        return substring2;
                    case 1:
                        String str5 = m.f5198e;
                        int D14 = StringsKt.D1(str5, '/', m.f5201h.f5188a.length() + 3, 4);
                        if (D14 == -1) {
                            return "";
                        }
                        int D15 = StringsKt.D1(str5, '#', D14, 4);
                        if (D15 == -1) {
                            String substring3 = str5.substring(D14);
                            Intrinsics.c(substring3, "substring(...)");
                            return substring3;
                        }
                        String substring4 = str5.substring(D14, D15);
                        Intrinsics.c(substring4, "substring(...)");
                        return substring4;
                    case 2:
                        String str6 = m.f5198e;
                        String str7 = m.f5196c;
                        if (str7 == null) {
                            return null;
                        }
                        if (str7.length() == 0) {
                            return "";
                        }
                        int length = m.f5201h.f5188a.length() + 3;
                        s12 = StringsKt__StringsKt.s1(str6, new char[]{':', '@'}, length, false);
                        String substring5 = str6.substring(length, s12);
                        Intrinsics.c(substring5, "substring(...)");
                        return substring5;
                    case 3:
                        String str8 = m.f5198e;
                        String str9 = m.f5197d;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        String substring6 = str8.substring(StringsKt.D1(str8, ':', m.f5201h.f5188a.length() + 3, 4) + 1, StringsKt.D1(str8, '@', 0, 6));
                        Intrinsics.c(substring6, "substring(...)");
                        return substring6;
                    default:
                        String str10 = m.f5198e;
                        int D16 = StringsKt.D1(str10, '#', 0, 6) + 1;
                        if (D16 == 0) {
                            return "";
                        }
                        String substring7 = str10.substring(D16);
                        Intrinsics.c(substring7, "substring(...)");
                        return substring7;
                }
            }
        });
        final int i14 = 3;
        this.m = LazyKt.lazy(new Function0(this) { // from class: Fi.K

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M f5193b;

            {
                this.f5193b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int s12;
                int i122 = i14;
                M m = this.f5193b;
                switch (i122) {
                    case 0:
                        String str4 = m.f5198e;
                        int D12 = StringsKt.D1(str4, '?', 0, 6) + 1;
                        if (D12 == 0) {
                            return "";
                        }
                        int D13 = StringsKt.D1(str4, '#', D12, 4);
                        if (D13 == -1) {
                            String substring = str4.substring(D12);
                            Intrinsics.c(substring, "substring(...)");
                            return substring;
                        }
                        String substring2 = str4.substring(D12, D13);
                        Intrinsics.c(substring2, "substring(...)");
                        return substring2;
                    case 1:
                        String str5 = m.f5198e;
                        int D14 = StringsKt.D1(str5, '/', m.f5201h.f5188a.length() + 3, 4);
                        if (D14 == -1) {
                            return "";
                        }
                        int D15 = StringsKt.D1(str5, '#', D14, 4);
                        if (D15 == -1) {
                            String substring3 = str5.substring(D14);
                            Intrinsics.c(substring3, "substring(...)");
                            return substring3;
                        }
                        String substring4 = str5.substring(D14, D15);
                        Intrinsics.c(substring4, "substring(...)");
                        return substring4;
                    case 2:
                        String str6 = m.f5198e;
                        String str7 = m.f5196c;
                        if (str7 == null) {
                            return null;
                        }
                        if (str7.length() == 0) {
                            return "";
                        }
                        int length = m.f5201h.f5188a.length() + 3;
                        s12 = StringsKt__StringsKt.s1(str6, new char[]{':', '@'}, length, false);
                        String substring5 = str6.substring(length, s12);
                        Intrinsics.c(substring5, "substring(...)");
                        return substring5;
                    case 3:
                        String str8 = m.f5198e;
                        String str9 = m.f5197d;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        String substring6 = str8.substring(StringsKt.D1(str8, ':', m.f5201h.f5188a.length() + 3, 4) + 1, StringsKt.D1(str8, '@', 0, 6));
                        Intrinsics.c(substring6, "substring(...)");
                        return substring6;
                    default:
                        String str10 = m.f5198e;
                        int D16 = StringsKt.D1(str10, '#', 0, 6) + 1;
                        if (D16 == 0) {
                            return "";
                        }
                        String substring7 = str10.substring(D16);
                        Intrinsics.c(substring7, "substring(...)");
                        return substring7;
                }
            }
        });
        final int i15 = 4;
        this.n = LazyKt.lazy(new Function0(this) { // from class: Fi.K

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ M f5193b;

            {
                this.f5193b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int s12;
                int i122 = i15;
                M m = this.f5193b;
                switch (i122) {
                    case 0:
                        String str4 = m.f5198e;
                        int D12 = StringsKt.D1(str4, '?', 0, 6) + 1;
                        if (D12 == 0) {
                            return "";
                        }
                        int D13 = StringsKt.D1(str4, '#', D12, 4);
                        if (D13 == -1) {
                            String substring = str4.substring(D12);
                            Intrinsics.c(substring, "substring(...)");
                            return substring;
                        }
                        String substring2 = str4.substring(D12, D13);
                        Intrinsics.c(substring2, "substring(...)");
                        return substring2;
                    case 1:
                        String str5 = m.f5198e;
                        int D14 = StringsKt.D1(str5, '/', m.f5201h.f5188a.length() + 3, 4);
                        if (D14 == -1) {
                            return "";
                        }
                        int D15 = StringsKt.D1(str5, '#', D14, 4);
                        if (D15 == -1) {
                            String substring3 = str5.substring(D14);
                            Intrinsics.c(substring3, "substring(...)");
                            return substring3;
                        }
                        String substring4 = str5.substring(D14, D15);
                        Intrinsics.c(substring4, "substring(...)");
                        return substring4;
                    case 2:
                        String str6 = m.f5198e;
                        String str7 = m.f5196c;
                        if (str7 == null) {
                            return null;
                        }
                        if (str7.length() == 0) {
                            return "";
                        }
                        int length = m.f5201h.f5188a.length() + 3;
                        s12 = StringsKt__StringsKt.s1(str6, new char[]{':', '@'}, length, false);
                        String substring5 = str6.substring(length, s12);
                        Intrinsics.c(substring5, "substring(...)");
                        return substring5;
                    case 3:
                        String str8 = m.f5198e;
                        String str9 = m.f5197d;
                        if (str9 == null) {
                            return null;
                        }
                        if (str9.length() == 0) {
                            return "";
                        }
                        String substring6 = str8.substring(StringsKt.D1(str8, ':', m.f5201h.f5188a.length() + 3, 4) + 1, StringsKt.D1(str8, '@', 0, 6));
                        Intrinsics.c(substring6, "substring(...)");
                        return substring6;
                    default:
                        String str10 = m.f5198e;
                        int D16 = StringsKt.D1(str10, '#', 0, 6) + 1;
                        if (D16 == 0) {
                            return "";
                        }
                        String substring7 = str10.substring(D16);
                        Intrinsics.c(substring7, "substring(...)");
                        return substring7;
                }
            }
        });
    }

    private final Object writeReplace() {
        T t9 = new T();
        t9.f47660a = O.f5208a;
        t9.f47661b = this;
        return t9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || M.class != obj.getClass()) {
            return false;
        }
        return Intrinsics.areEqual(this.f5198e, ((M) obj).f5198e);
    }

    public final int hashCode() {
        return this.f5198e.hashCode();
    }

    public final String toString() {
        return this.f5198e;
    }
}
