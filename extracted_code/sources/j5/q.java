package j5;

import A.B;
import android.graphics.drawable.Drawable;
import coil.memory.MemoryCache$Key;
import g0.AbstractC3328c;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class q extends k {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f49916a;

    /* renamed from: b, reason: collision with root package name */
    public final j f49917b;

    /* renamed from: c, reason: collision with root package name */
    public final int f49918c;

    /* renamed from: d, reason: collision with root package name */
    public final MemoryCache$Key f49919d;

    /* renamed from: e, reason: collision with root package name */
    public final String f49920e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f49921f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f49922g;

    public q(Drawable drawable, j jVar, int i10, MemoryCache$Key memoryCache$Key, String str, boolean z5, boolean z6) {
        this.f49916a = drawable;
        this.f49917b = jVar;
        this.f49918c = i10;
        this.f49919d = memoryCache$Key;
        this.f49920e = str;
        this.f49921f = z5;
        this.f49922g = z6;
    }

    @Override // j5.k
    public final j a() {
        return this.f49917b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return Intrinsics.areEqual(this.f49916a, qVar.f49916a) && Intrinsics.areEqual(this.f49917b, qVar.f49917b) && this.f49918c == qVar.f49918c && Intrinsics.areEqual(this.f49919d, qVar.f49919d) && Intrinsics.areEqual(this.f49920e, qVar.f49920e) && this.f49921f == qVar.f49921f && this.f49922g == qVar.f49922g;
    }

    public final int hashCode() {
        int d7 = (AbstractC3328c.d(this.f49918c) + ((this.f49917b.hashCode() + (this.f49916a.hashCode() * 31)) * 31)) * 31;
        MemoryCache$Key memoryCache$Key = this.f49919d;
        int hashCode = (d7 + (memoryCache$Key == null ? 0 : memoryCache$Key.hashCode())) * 31;
        String str = this.f49920e;
        return Boolean.hashCode(this.f49922g) + B.h((hashCode + (str != null ? str.hashCode() : 0)) * 31, 31, this.f49921f);
    }
}
