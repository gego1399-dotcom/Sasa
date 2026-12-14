package j;

import android.content.Context;
import android.content.Intent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class b {
    public abstract Intent createIntent(Context context, Object obj);

    public C3899a getSynchronousResult(Context context, Object obj) {
        Intrinsics.d(context, "context");
        return null;
    }

    public abstract Object parseResult(int i10, Intent intent);
}
