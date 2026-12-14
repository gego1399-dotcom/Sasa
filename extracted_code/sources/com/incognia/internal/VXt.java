package com.incognia.internal;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class VXt {

    /* renamed from: W, reason: collision with root package name */
    public final int f36573W;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f36574b;

    /* renamed from: f9, reason: collision with root package name */
    public final int f36575f9;
    public final boolean sVU;

    public VXt(ArrayList arrayList, int i10, int i11, boolean z5) {
        this.f36574b = arrayList;
        this.f36573W = i10;
        this.f36575f9 = i11;
        this.sVU = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VXt)) {
            return false;
        }
        VXt vXt = (VXt) obj;
        return Intrinsics.areEqual(this.f36574b, vXt.f36574b) && this.f36573W == vXt.f36573W && this.f36575f9 == vXt.f36575f9 && this.sVU == vXt.sVU;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int b7 = ZnG.b(this.f36575f9, ZnG.b(this.f36573W, this.f36574b.hashCode() * 31, 31), 31);
        boolean z5 = this.sVU;
        int i10 = z5;
        if (z5 != 0) {
            i10 = 1;
        }
        return b7 + i10;
    }
}
