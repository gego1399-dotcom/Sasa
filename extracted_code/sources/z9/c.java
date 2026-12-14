package Z9;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Integer f19184a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f19185b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f19186c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f19187d;

    /* renamed from: e, reason: collision with root package name */
    public final W9.h f19188e;

    /* renamed from: f, reason: collision with root package name */
    public final Float f19189f;

    /* renamed from: g, reason: collision with root package name */
    public final Function0 f19190g;

    /* renamed from: h, reason: collision with root package name */
    public final InterfaceC4837r f19191h;

    public c(Integer num, Long l10, Integer num2, Integer num3, W9.h hVar, Float f6, Function0 function0, InterfaceC4837r interfaceC4837r) {
        this.f19184a = num;
        this.f19185b = l10;
        this.f19186c = num2;
        this.f19187d = num3;
        this.f19188e = hVar;
        this.f19189f = f6;
        this.f19190g = function0;
        this.f19191h = interfaceC4837r;
    }

    public static c a(c cVar, Integer num, Long l10, W9.h hVar, Float f6, Function0 function0, InterfaceC4837r interfaceC4837r, int i10) {
        if ((i10 & 1) != 0) {
            num = cVar.f19184a;
        }
        Integer num2 = num;
        if ((i10 & 2) != 0) {
            l10 = cVar.f19185b;
        }
        Long l11 = l10;
        Integer num3 = (i10 & 4) != 0 ? cVar.f19186c : 16;
        Integer num4 = (i10 & 8) != 0 ? cVar.f19187d : 16;
        W9.h hVar2 = (i10 & 16) != 0 ? cVar.f19188e : hVar;
        Float f10 = (i10 & 32) != 0 ? cVar.f19189f : f6;
        Function0 function02 = (i10 & 64) != 0 ? cVar.f19190g : function0;
        InterfaceC4837r modifier = (i10 & 128) != 0 ? cVar.f19191h : interfaceC4837r;
        cVar.getClass();
        Intrinsics.d(modifier, "modifier");
        return new c(num2, l11, num3, num4, hVar2, f10, function02, modifier);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Intrinsics.areEqual(this.f19184a, cVar.f19184a) && Intrinsics.areEqual(this.f19185b, cVar.f19185b) && Intrinsics.areEqual(this.f19186c, cVar.f19186c) && Intrinsics.areEqual(this.f19187d, cVar.f19187d) && Intrinsics.areEqual(this.f19188e, cVar.f19188e) && Intrinsics.areEqual(this.f19189f, cVar.f19189f) && Intrinsics.areEqual(this.f19190g, cVar.f19190g) && Intrinsics.areEqual(this.f19191h, cVar.f19191h);
    }

    public final int hashCode() {
        Integer num = this.f19184a;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l10 = this.f19185b;
        int hashCode2 = (hashCode + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num2 = this.f19186c;
        int hashCode3 = (hashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f19187d;
        int hashCode4 = (hashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        W9.h hVar = this.f19188e;
        int hashCode5 = (hashCode4 + (hVar == null ? 0 : hVar.hashCode())) * 31;
        Float f6 = this.f19189f;
        int hashCode6 = (hashCode5 + (f6 == null ? 0 : f6.hashCode())) * 31;
        Function0 function0 = this.f19190g;
        return this.f19191h.hashCode() + ((hashCode6 + (function0 != null ? function0.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ImageStyle(image=" + this.f19184a + ", tinColor=" + this.f19185b + ", height=" + this.f19186c + ", width=" + this.f19187d + ", padding=" + this.f19188e + ", opacity=" + this.f19189f + ", onClick=" + this.f19190g + ", modifier=" + this.f19191h + ")";
    }

    public /* synthetic */ c(Integer num, Long l10, Integer num2, Integer num3, W9.h hVar, int i10) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : l10, (i10 & 4) != 0 ? null : num2, (i10 & 8) != 0 ? null : num3, (i10 & 16) != 0 ? null : hVar, null, null, C4834o.f54997a);
    }
}
