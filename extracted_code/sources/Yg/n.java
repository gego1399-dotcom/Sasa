package Yg;

import A.B;
import Rh.C;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f18890a;

    /* renamed from: b, reason: collision with root package name */
    public final String f18891b;

    /* renamed from: c, reason: collision with root package name */
    public final String f18892c;

    /* renamed from: d, reason: collision with root package name */
    public final String f18893d;

    /* renamed from: e, reason: collision with root package name */
    public final a f18894e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f18895f;

    public n(String str, String str2, String str3, String str4, a aVar, ArrayList arrayList) {
        this.f18890a = str;
        this.f18891b = str2;
        this.f18892c = str3;
        this.f18893d = str4;
        this.f18894e = aVar;
        this.f18895f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return Intrinsics.areEqual(this.f18890a, nVar.f18890a) && Intrinsics.areEqual(this.f18891b, nVar.f18891b) && Intrinsics.areEqual(this.f18892c, nVar.f18892c) && Intrinsics.areEqual(this.f18893d, nVar.f18893d) && Intrinsics.areEqual(this.f18894e, nVar.f18894e) && Intrinsics.areEqual(this.f18895f, nVar.f18895f);
    }

    public final int hashCode() {
        String str = this.f18890a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f18891b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f18892c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f18893d;
        return this.f18895f.hashCode() + C.e((hashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31, 31, this.f18894e.f18837a);
    }

    public final String toString() {
        StringBuilder p10 = j0.f.p("ProgressBarConfig(lightColor=", this.f18890a, ", darkColor=", this.f18891b, ", inactiveLightColor=");
        B.z(p10, this.f18892c, ", inactiveDarkColor=", this.f18893d, ", lastIcon=");
        p10.append(this.f18894e);
        p10.append(", segments=");
        p10.append(this.f18895f);
        p10.append(")");
        return p10.toString();
    }
}
