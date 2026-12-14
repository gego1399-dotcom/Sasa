package androidx.lifecycle;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1327a extends f0 {
    private final Application application;

    public AbstractC1327a(Application application) {
        this.application = application;
    }

    public <T extends Application> T getApplication() {
        T t9 = (T) this.application;
        Intrinsics.b(t9, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
        return t9;
    }
}
