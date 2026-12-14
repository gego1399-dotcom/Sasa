package io.flutter.plugin.platform;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.Display;
import android.view.inputmethod.InputMethodManager;

/* loaded from: classes4.dex */
public final class u extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final InputMethodManager f47485a;

    public u(Context context, InputMethodManager inputMethodManager) {
        super(context);
        this.f47485a = inputMethodManager == null ? (InputMethodManager) context.getSystemService("input_method") : inputMethodManager;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context createDisplayContext(Display display) {
        return new u(super.createDisplayContext(display), this.f47485a);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String str) {
        return "input_method".equals(str) ? this.f47485a : super.getSystemService(str);
    }
}
