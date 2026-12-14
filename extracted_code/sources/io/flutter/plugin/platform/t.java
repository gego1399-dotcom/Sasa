package io.flutter.plugin.platform;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;

/* loaded from: classes4.dex */
public final class t extends FrameLayout {

    /* renamed from: a, reason: collision with root package name */
    public final C3775a f47483a;

    /* renamed from: b, reason: collision with root package name */
    public final View f47484b;

    public t(Context context, C3775a c3775a, View view) {
        super(context);
        this.f47483a = c3775a;
        this.f47484b = view;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        io.flutter.view.f fVar = this.f47483a.f47413a;
        if (fVar == null) {
            return false;
        }
        return fVar.a(this.f47484b, view, accessibilityEvent);
    }
}
