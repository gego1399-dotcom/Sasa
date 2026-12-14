package ug;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class B {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f55505a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f55506b;

    /* renamed from: c, reason: collision with root package name */
    public final Long f55507c;

    public B(byte[] bArr, Long l10, Long l11) {
        this.f55505a = bArr;
        this.f55506b = l10;
        this.f55507c = l11;
    }

    public final Long a() {
        return this.f55506b;
    }

    public final Long b() {
        return this.f55507c;
    }

    public final byte[] c() {
        return this.f55505a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List d() {
        return CollectionsKt.listOf(this.f55505a, this.f55506b, this.f55507c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), B.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        B b7 = (B) obj;
        return r0.r.f(this.f55505a, b7.f55505a) && r0.r.f(this.f55506b, b7.f55506b) && r0.r.f(this.f55507c, b7.f55507c);
    }

    public final int hashCode() {
        return r0.r.g(this.f55507c) + ((r0.r.g(this.f55506b) + ((r0.r.g(this.f55505a) + (B.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PeripheralReadRequestResult(value=" + Arrays.toString(this.f55505a) + ", offset=" + this.f55506b + ", status=" + this.f55507c + ')';
    }
}
