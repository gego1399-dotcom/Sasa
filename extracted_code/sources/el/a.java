package El;

import A.B;
import java.io.Serializable;

/* loaded from: classes4.dex */
public abstract class a implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final String f4309a;

    /* renamed from: b, reason: collision with root package name */
    public String f4310b;

    /* renamed from: c, reason: collision with root package name */
    public final String f4311c;

    /* renamed from: d, reason: collision with root package name */
    public String f4312d;

    public a(String str, String str2, String str3, String str4) {
        this.f4309a = str;
        this.f4310b = str2;
        this.f4311c = str4;
        this.f4312d = str3;
        if (str3.length() < 2) {
            this.f4312d = "0".concat(str3);
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Attribute{name='");
        sb2.append(this.f4309a);
        sb2.append("', value='");
        sb2.append(this.f4310b);
        sb2.append("', tagId='");
        sb2.append(this.f4311c);
        sb2.append("', length='");
        return B.q(sb2, this.f4312d, "'}");
    }
}
