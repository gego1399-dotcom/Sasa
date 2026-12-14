package j5;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j5.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3925e extends k {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f49847a;

    /* renamed from: b, reason: collision with root package name */
    public final j f49848b;

    /* renamed from: c, reason: collision with root package name */
    public final Throwable f49849c;

    public C3925e(Drawable drawable, j jVar, Throwable th2) {
        this.f49847a = drawable;
        this.f49848b = jVar;
        this.f49849c = th2;
    }

    @Override // j5.k
    public final j a() {
        return this.f49848b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3925e)) {
            return false;
        }
        C3925e c3925e = (C3925e) obj;
        return Intrinsics.areEqual(this.f49847a, c3925e.f49847a) && Intrinsics.areEqual(this.f49848b, c3925e.f49848b) && Intrinsics.areEqual(this.f49849c, c3925e.f49849c);
    }

    public final int hashCode() {
        Drawable drawable = this.f49847a;
        return this.f49849c.hashCode() + ((this.f49848b.hashCode() + ((drawable == null ? 0 : drawable.hashCode()) * 31)) * 31);
    }
}
