package F9;

import A.B;
import G8.u;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final u f5004a;

    /* renamed from: b, reason: collision with root package name */
    public final Boolean f5005b;

    /* renamed from: c, reason: collision with root package name */
    public final List f5006c;

    /* renamed from: d, reason: collision with root package name */
    public final List f5007d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f5008e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f5009f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f5010g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f5011h;

    public c(u uVar, Boolean bool, List list, List list2, boolean z5, boolean z6, boolean z10, boolean z11) {
        this.f5004a = uVar;
        this.f5005b = bool;
        this.f5006c = list;
        this.f5007d = list2;
        this.f5008e = z5;
        this.f5009f = z6;
        this.f5010g = z10;
        this.f5011h = z11;
    }

    public static c a(c cVar) {
        Boolean bool = cVar.f5005b;
        List list = cVar.f5006c;
        List list2 = cVar.f5007d;
        boolean z5 = cVar.f5008e;
        boolean z6 = cVar.f5009f;
        boolean z10 = cVar.f5010g;
        boolean z11 = cVar.f5011h;
        cVar.getClass();
        return new c(null, bool, list, list2, z5, z6, z10, z11);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f5004a, cVar.f5004a) && Intrinsics.areEqual(this.f5005b, cVar.f5005b) && Intrinsics.areEqual(this.f5006c, cVar.f5006c) && Intrinsics.areEqual(this.f5007d, cVar.f5007d) && this.f5008e == cVar.f5008e && this.f5009f == cVar.f5009f && this.f5010g == cVar.f5010g && this.f5011h == cVar.f5011h;
    }

    public final int hashCode() {
        u uVar = this.f5004a;
        int hashCode = (uVar == null ? 0 : uVar.hashCode()) * 31;
        Boolean bool = this.f5005b;
        int hashCode2 = (hashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List list = this.f5006c;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List list2 = this.f5007d;
        return Boolean.hashCode(this.f5011h) + B.h(B.h(B.h((hashCode3 + (list2 != null ? list2.hashCode() : 0)) * 31, 31, this.f5008e), 31, this.f5009f), 31, this.f5010g);
    }

    public final String toString() {
        return "RememberMeComponentConfig(data=" + this.f5004a + ", showPayButton=" + this.f5005b + ", acceptedCardSchemes=" + this.f5006c + ", acceptedCardTypes=" + this.f5007d + ", useNativeAuthentication=" + this.f5008e + ", captureCvv=" + this.f5009f + ", hidePrefilledData=" + this.f5010g + ", discreetUi=" + this.f5011h + ")";
    }
}
