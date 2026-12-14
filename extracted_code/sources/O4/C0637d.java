package O4;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: O4.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0637d {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f11113a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11114b;

    public C0637d(boolean z5, Uri uri) {
        Intrinsics.d(uri, "uri");
        this.f11113a = uri;
        this.f11114b = z5;
    }

    public final Uri a() {
        return this.f11113a;
    }

    public final boolean b() {
        return this.f11114b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(C0637d.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.b(obj, "null cannot be cast to non-null type androidx.work.Constraints.ContentUriTrigger");
        C0637d c0637d = (C0637d) obj;
        return Intrinsics.areEqual(this.f11113a, c0637d.f11113a) && this.f11114b == c0637d.f11114b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f11114b) + (this.f11113a.hashCode() * 31);
    }
}
