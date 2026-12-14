package d2;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: d2.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2845a {
    public static final boolean a(Context context, String name) {
        Intrinsics.d(context, "context");
        Intrinsics.d(name, "name");
        return context.deleteSharedPreferences(name);
    }
}
