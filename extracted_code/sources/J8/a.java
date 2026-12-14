package J8;

import Q8.b;
import android.app.Activity;
import android.content.Context;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f8276a;

    /* renamed from: b, reason: collision with root package name */
    public WeakReference f8277b;

    public a(Context configContext) {
        Intrinsics.d(configContext, "configContext");
        Activity a2 = b.a(configContext);
        this.f8276a = a2 != null ? new WeakReference(a2) : null;
    }
}
