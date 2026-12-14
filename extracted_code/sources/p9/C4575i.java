package p9;

import A.B;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: p9.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4575i implements InterfaceC4576j {

    /* renamed from: a, reason: collision with root package name */
    public final String f53946a;

    public C4575i(String str) {
        this.f53946a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4575i) && Intrinsics.areEqual(this.f53946a, ((C4575i) obj).f53946a);
    }

    public final int hashCode() {
        return this.f53946a.hashCode();
    }

    public final String toString() {
        return B.m("SavedCard(instrumentReference=", this.f53946a, ")");
    }
}
