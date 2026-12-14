package io.flutter.plugin.platform;

import android.view.View;

/* loaded from: classes4.dex */
public final class f implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f47422a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f47423b;

    public f(g gVar, View view) {
        this.f47423b = gVar;
        this.f47422a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i10) {
        this.f47422a.post(new H1.j(i10, 5, this));
    }
}
