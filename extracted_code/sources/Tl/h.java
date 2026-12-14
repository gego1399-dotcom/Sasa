package Tl;

import A.AbstractC0032a;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f15873a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f15874b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f15875c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f15876d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f15877e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f15878f;

    public h(boolean z5, Integer num, boolean z6, Integer num2, boolean z10, boolean z11) {
        this.f15873a = z5;
        this.f15874b = num;
        this.f15875c = z6;
        this.f15876d = num2;
        this.f15877e = z10;
        this.f15878f = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f15873a == hVar.f15873a && Intrinsics.areEqual(this.f15874b, hVar.f15874b) && this.f15875c == hVar.f15875c && Intrinsics.areEqual(this.f15876d, hVar.f15876d) && this.f15877e == hVar.f15877e && this.f15878f == hVar.f15878f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        boolean z5 = this.f15873a;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        int i11 = i10 * 31;
        Integer num = this.f15874b;
        int hashCode = (i11 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z6 = this.f15875c;
        int i12 = z6;
        if (z6 != 0) {
            i12 = 1;
        }
        int i13 = (hashCode + i12) * 31;
        Integer num2 = this.f15876d;
        int hashCode2 = (i13 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z10 = this.f15877e;
        int i14 = z10;
        if (z10 != 0) {
            i14 = 1;
        }
        int i15 = (hashCode2 + i14) * 31;
        boolean z11 = this.f15878f;
        return i15 + (z11 ? 1 : z11 ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("WebSocketExtensions(perMessageDeflate=");
        sb2.append(this.f15873a);
        sb2.append(", clientMaxWindowBits=");
        sb2.append(this.f15874b);
        sb2.append(", clientNoContextTakeover=");
        sb2.append(this.f15875c);
        sb2.append(", serverMaxWindowBits=");
        sb2.append(this.f15876d);
        sb2.append(", serverNoContextTakeover=");
        sb2.append(this.f15877e);
        sb2.append(", unknownValues=");
        return AbstractC0032a.h(sb2, this.f15878f, ')');
    }
}
