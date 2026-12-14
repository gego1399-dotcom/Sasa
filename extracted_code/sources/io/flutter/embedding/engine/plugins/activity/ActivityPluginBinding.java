package io.flutter.embedding.engine.plugins.activity;

import Sh.p;
import Sh.q;
import Sh.r;
import android.app.Activity;
import io.flutter.embedding.engine.plugins.lifecycle.HiddenLifecycleReference;

/* loaded from: classes.dex */
public interface ActivityPluginBinding {
    void a(r rVar);

    void b(p pVar);

    void c(q qVar);

    void d(p pVar);

    void e(r rVar);

    void f(q qVar);

    Activity getActivity();

    HiddenLifecycleReference getLifecycle();
}
