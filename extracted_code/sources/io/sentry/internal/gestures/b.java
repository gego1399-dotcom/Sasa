package io.sentry.internal.gestures;

import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f49156a;

    /* renamed from: b, reason: collision with root package name */
    public final String f49157b;

    /* renamed from: c, reason: collision with root package name */
    public final String f49158c;

    /* renamed from: d, reason: collision with root package name */
    public final String f49159d = "old_view_system";

    public b(View view, String str, String str2) {
        this.f49156a = new WeakReference(view);
        this.f49157b = str;
        this.f49158c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return io.sentry.util.a.g(this.f49157b, bVar.f49157b) && io.sentry.util.a.g(this.f49158c, bVar.f49158c) && io.sentry.util.a.g(null, null);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49156a, this.f49158c, null});
    }
}
