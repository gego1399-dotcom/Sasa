package ib;

/* renamed from: ib.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3733l extends AbstractC3722a {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f47074a;

    /* renamed from: b, reason: collision with root package name */
    public final String f47075b;

    /* renamed from: c, reason: collision with root package name */
    public final String f47076c;

    /* renamed from: d, reason: collision with root package name */
    public final String f47077d;

    /* renamed from: e, reason: collision with root package name */
    public final String f47078e;

    /* renamed from: f, reason: collision with root package name */
    public final String f47079f;

    /* renamed from: g, reason: collision with root package name */
    public final String f47080g;

    /* renamed from: h, reason: collision with root package name */
    public final String f47081h;

    /* renamed from: i, reason: collision with root package name */
    public final String f47082i;

    /* renamed from: j, reason: collision with root package name */
    public final String f47083j;

    /* renamed from: k, reason: collision with root package name */
    public final String f47084k;

    /* renamed from: l, reason: collision with root package name */
    public final String f47085l;

    public C3733l(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f47074a = num;
        this.f47075b = str;
        this.f47076c = str2;
        this.f47077d = str3;
        this.f47078e = str4;
        this.f47079f = str5;
        this.f47080g = str6;
        this.f47081h = str7;
        this.f47082i = str8;
        this.f47083j = str9;
        this.f47084k = str10;
        this.f47085l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC3722a) {
            AbstractC3722a abstractC3722a = (AbstractC3722a) obj;
            Integer num = this.f47074a;
            if (num != null ? num.equals(((C3733l) abstractC3722a).f47074a) : ((C3733l) abstractC3722a).f47074a == null) {
                String str = this.f47075b;
                if (str != null ? str.equals(((C3733l) abstractC3722a).f47075b) : ((C3733l) abstractC3722a).f47075b == null) {
                    String str2 = this.f47076c;
                    if (str2 != null ? str2.equals(((C3733l) abstractC3722a).f47076c) : ((C3733l) abstractC3722a).f47076c == null) {
                        String str3 = this.f47077d;
                        if (str3 != null ? str3.equals(((C3733l) abstractC3722a).f47077d) : ((C3733l) abstractC3722a).f47077d == null) {
                            String str4 = this.f47078e;
                            if (str4 != null ? str4.equals(((C3733l) abstractC3722a).f47078e) : ((C3733l) abstractC3722a).f47078e == null) {
                                String str5 = this.f47079f;
                                if (str5 != null ? str5.equals(((C3733l) abstractC3722a).f47079f) : ((C3733l) abstractC3722a).f47079f == null) {
                                    String str6 = this.f47080g;
                                    if (str6 != null ? str6.equals(((C3733l) abstractC3722a).f47080g) : ((C3733l) abstractC3722a).f47080g == null) {
                                        String str7 = this.f47081h;
                                        if (str7 != null ? str7.equals(((C3733l) abstractC3722a).f47081h) : ((C3733l) abstractC3722a).f47081h == null) {
                                            String str8 = this.f47082i;
                                            if (str8 != null ? str8.equals(((C3733l) abstractC3722a).f47082i) : ((C3733l) abstractC3722a).f47082i == null) {
                                                String str9 = this.f47083j;
                                                if (str9 != null ? str9.equals(((C3733l) abstractC3722a).f47083j) : ((C3733l) abstractC3722a).f47083j == null) {
                                                    String str10 = this.f47084k;
                                                    if (str10 != null ? str10.equals(((C3733l) abstractC3722a).f47084k) : ((C3733l) abstractC3722a).f47084k == null) {
                                                        String str11 = this.f47085l;
                                                        if (str11 != null ? str11.equals(((C3733l) abstractC3722a).f47085l) : ((C3733l) abstractC3722a).f47085l == null) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f47074a;
        int hashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f47075b;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f47076c;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f47077d;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f47078e;
        int hashCode5 = (hashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f47079f;
        int hashCode6 = (hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f47080g;
        int hashCode7 = (hashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f47081h;
        int hashCode8 = (hashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f47082i;
        int hashCode9 = (hashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f47083j;
        int hashCode10 = (hashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f47084k;
        int hashCode11 = (hashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f47085l;
        return (str11 != null ? str11.hashCode() : 0) ^ hashCode11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb2.append(this.f47074a);
        sb2.append(", model=");
        sb2.append(this.f47075b);
        sb2.append(", hardware=");
        sb2.append(this.f47076c);
        sb2.append(", device=");
        sb2.append(this.f47077d);
        sb2.append(", product=");
        sb2.append(this.f47078e);
        sb2.append(", osBuild=");
        sb2.append(this.f47079f);
        sb2.append(", manufacturer=");
        sb2.append(this.f47080g);
        sb2.append(", fingerprint=");
        sb2.append(this.f47081h);
        sb2.append(", locale=");
        sb2.append(this.f47082i);
        sb2.append(", country=");
        sb2.append(this.f47083j);
        sb2.append(", mccMnc=");
        sb2.append(this.f47084k);
        sb2.append(", applicationBuild=");
        return A.B.q(sb2, this.f47085l, "}");
    }
}
