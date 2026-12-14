package ug;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.t, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4947t {

    /* renamed from: a, reason: collision with root package name */
    public final long f55761a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f55762b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f55763c;

    public C4947t(long j10, byte[] bArr, byte[] bArr2) {
        this.f55761a = j10;
        this.f55762b = bArr;
        this.f55763c = bArr2;
    }

    public final long a() {
        return this.f55761a;
    }

    public final byte[] b() {
        return this.f55763c;
    }

    public final byte[] c() {
        return this.f55762b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List d() {
        return CollectionsKt.listOf(Long.valueOf(this.f55761a), this.f55762b, this.f55763c);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4947t.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4947t c4947t = (C4947t) obj;
        return r0.r.f(Long.valueOf(this.f55761a), Long.valueOf(c4947t.f55761a)) && r0.r.f(this.f55762b, c4947t.f55762b) && r0.r.f(this.f55763c, c4947t.f55763c);
    }

    public final int hashCode() {
        return r0.r.g(this.f55763c) + ((r0.r.g(this.f55762b) + ((r0.r.g(Long.valueOf(this.f55761a)) + (C4947t.class.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ManufacturerDataFilter(companyIdentifier=" + this.f55761a + ", payloadPrefix=" + Arrays.toString(this.f55762b) + ", payloadMask=" + Arrays.toString(this.f55763c) + ')';
    }
}
