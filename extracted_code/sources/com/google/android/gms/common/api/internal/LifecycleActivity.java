package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.ContextWrapper;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Objects;

/* loaded from: classes3.dex */
public class LifecycleActivity {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f28828a;

    public LifecycleActivity(Activity activity) {
        Preconditions.checkNotNull(activity, "Activity must not be null");
        this.f28828a = activity;
    }

    public final boolean a() {
        return this.f28828a instanceof androidx.fragment.app.N;
    }

    public final boolean b() {
        return Objects.nonNull(this.f28828a);
    }

    public final Activity c() {
        return this.f28828a;
    }

    public final androidx.fragment.app.N d() {
        return (androidx.fragment.app.N) this.f28828a;
    }

    @Deprecated
    public LifecycleActivity(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }
}
