package Yg;

import A.B;
import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final d f18886a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f18887b;

    /* renamed from: c, reason: collision with root package name */
    public final long f18888c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f18889d;

    public m(d dVar, Bitmap bitmap, long j10, boolean z5) {
        this.f18886a = dVar;
        this.f18887b = bitmap;
        this.f18888c = j10;
        this.f18889d = z5;
    }

    public static m a(m mVar, d dVar, Bitmap bitmap, long j10, boolean z5, int i10) {
        if ((i10 & 1) != 0) {
            dVar = mVar.f18886a;
        }
        d dVar2 = dVar;
        if ((i10 & 2) != 0) {
            bitmap = mVar.f18887b;
        }
        Bitmap bitmap2 = bitmap;
        if ((i10 & 4) != 0) {
            j10 = mVar.f18888c;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            z5 = mVar.f18889d;
        }
        mVar.getClass();
        return new m(dVar2, bitmap2, j11, z5);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f18886a, mVar.f18886a) && Intrinsics.areEqual(this.f18887b, mVar.f18887b) && this.f18888c == mVar.f18888c && this.f18889d == mVar.f18889d;
    }

    public final int hashCode() {
        int hashCode = this.f18886a.hashCode() * 31;
        Bitmap bitmap = this.f18887b;
        return Boolean.hashCode(this.f18889d) + B.f((hashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31, 31, this.f18888c);
    }

    public final String toString() {
        return "OrderEntry(data=" + this.f18886a + ", vendorBitmap=" + this.f18887b + ", firstShownAtMs=" + this.f18888c + ", isRtl=" + this.f18889d + ")";
    }
}
