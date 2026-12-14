package K8;

import A.B;
import com.checkout.components.interfaces.insight.Constants;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final String f9111a;

    /* renamed from: b, reason: collision with root package name */
    public final String f9112b;

    /* renamed from: c, reason: collision with root package name */
    public final String f9113c;

    /* renamed from: d, reason: collision with root package name */
    public final String f9114d;

    /* renamed from: e, reason: collision with root package name */
    public final String f9115e;

    /* renamed from: f, reason: collision with root package name */
    public final String f9116f;

    /* renamed from: g, reason: collision with root package name */
    public final String f9117g;

    public f(String str, String str2, String str3, String str4, String str5, String str6, int i10) {
        str = (i10 & 1) != 0 ? null : str;
        str2 = (i10 & 2) != 0 ? null : str2;
        str3 = (i10 & 4) != 0 ? null : str3;
        str4 = (i10 & 8) != 0 ? null : str4;
        str5 = (i10 & 16) != 0 ? null : str5;
        str6 = (i10 & 32) != 0 ? null : str6;
        String str7 = (i10 & 64) == 0 ? Constants.PAY_BUTTON_NAME : null;
        this.f9111a = str;
        this.f9112b = str2;
        this.f9113c = str3;
        this.f9114d = str4;
        this.f9115e = str5;
        this.f9116f = str6;
        this.f9117g = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.areEqual(this.f9111a, fVar.f9111a) && Intrinsics.areEqual(this.f9112b, fVar.f9112b) && Intrinsics.areEqual(this.f9113c, fVar.f9113c) && Intrinsics.areEqual(this.f9114d, fVar.f9114d) && Intrinsics.areEqual(this.f9115e, fVar.f9115e) && Intrinsics.areEqual(this.f9116f, fVar.f9116f) && Intrinsics.areEqual(this.f9117g, fVar.f9117g);
    }

    public final int hashCode() {
        String str = this.f9111a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f9112b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f9113c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f9114d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f9115e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f9116f;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.f9117g;
        return hashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("ProductEventProperties(componentName=", this.f9111a, ", paymentMethodName=", this.f9112b, ", actionType=");
        B.z(p10, this.f9113c, ", renderer=", this.f9114d, ", paymentId=");
        B.z(p10, this.f9115e, ", result=", this.f9116f, ", name=");
        return B.q(p10, this.f9117g, ")");
    }
}
