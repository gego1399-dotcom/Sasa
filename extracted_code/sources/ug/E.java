package ug;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class E {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f55527a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f55528b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f55529c;

    public E(byte[] bArr, Long l10, Long l11) {
        this.f55527a = bArr;
        this.f55528b = l10;
        this.f55529c = l11;
    }

    public final Long a() {
        return this.f55528b;
    }

    public final Long b() {
        return this.f55529c;
    }

    public final byte[] c() {
        return this.f55527a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List d() {
        return CollectionsKt.listOf(this.f55527a, this.f55528b, this.f55529c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), E.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        E e10 = (E) obj;
        return r0.r.f(this.f55527a, e10.f55527a) && r0.r.f(this.f55528b, e10.f55528b) && r0.r.f(this.f55529c, e10.f55529c);
    }

    public final int hashCode() {
        return r0.r.g(this.f55529c) + ((r0.r.g(this.f55528b) + ((r0.r.g(this.f55527a) + (E.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PeripheralWriteRequestResult(value=" + Arrays.toString(this.f55527a) + ", offset=" + this.f55528b + ", status=" + this.f55529c + ')';
    }
}
