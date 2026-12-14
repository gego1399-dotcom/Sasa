package ug;

import h1.AbstractC3533l;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.z, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4953z {

    /* renamed from: a, reason: collision with root package name */
    public final String f55834a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f55835b;

    /* renamed from: c, reason: collision with root package name */
    public final List f55836c;

    public C4953z(String str, byte[] bArr, List list) {
        this.f55834a = str;
        this.f55835b = bArr;
        this.f55836c = list;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f55834a, this.f55835b, this.f55836c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4953z.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4953z c4953z = (C4953z) obj;
        return r0.r.f(this.f55834a, c4953z.f55834a) && r0.r.f(this.f55835b, c4953z.f55835b) && r0.r.f(this.f55836c, c4953z.f55836c);
    }

    public final int hashCode() {
        return r0.r.g(this.f55836c) + ((r0.r.g(this.f55835b) + ((r0.r.g(this.f55834a) + (C4953z.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PeripheralDescriptor(uuid=");
        sb2.append(this.f55834a);
        sb2.append(", value=");
        sb2.append(Arrays.toString(this.f55835b));
        sb2.append(", permissions=");
        return AbstractC3533l.k(sb2, this.f55836c, ')');
    }
}
