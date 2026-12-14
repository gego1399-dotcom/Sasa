package h1;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: h1.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3526e {

    /* renamed from: a, reason: collision with root package name */
    public final C3515A f46041a;

    public C3526e(C3515A c3515a) {
        this.f46041a = c3515a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3526e) && Intrinsics.areEqual(this.f46041a, ((C3526e) obj).f46041a) && Intrinsics.areEqual(null, null);
    }

    public final int hashCode() {
        return this.f46041a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.f46041a + ", loaderKey=null)";
    }
}
