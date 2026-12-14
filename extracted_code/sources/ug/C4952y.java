package ug;

import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ug.y, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4952y {

    /* renamed from: a, reason: collision with root package name */
    public final String f55827a;

    /* renamed from: b, reason: collision with root package name */
    public final List f55828b;

    /* renamed from: c, reason: collision with root package name */
    public final List f55829c;

    /* renamed from: d, reason: collision with root package name */
    public final List f55830d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f55831e;

    public C4952y(String str, List list, List list2, List list3, byte[] bArr) {
        this.f55827a = str;
        this.f55828b = list;
        this.f55829c = list2;
        this.f55830d = list3;
        this.f55831e = bArr;
    }

    public final List a() {
        return CollectionsKt.listOf(this.f55827a, this.f55828b, this.f55829c, this.f55830d, this.f55831e);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), C4952y.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        C4952y c4952y = (C4952y) obj;
        return r0.r.f(this.f55827a, c4952y.f55827a) && r0.r.f(this.f55828b, c4952y.f55828b) && r0.r.f(this.f55829c, c4952y.f55829c) && r0.r.f(this.f55830d, c4952y.f55830d) && r0.r.f(this.f55831e, c4952y.f55831e);
    }

    public final int hashCode() {
        return r0.r.g(this.f55831e) + ((r0.r.g(this.f55830d) + ((r0.r.g(this.f55829c) + ((r0.r.g(this.f55828b) + ((r0.r.g(this.f55827a) + (C4952y.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PeripheralCharacteristic(uuid=" + this.f55827a + ", properties=" + this.f55828b + ", permissions=" + this.f55829c + ", descriptors=" + this.f55830d + ", value=" + Arrays.toString(this.f55831e) + ')';
    }
}
