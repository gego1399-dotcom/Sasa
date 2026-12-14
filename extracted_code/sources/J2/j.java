package j2;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* loaded from: classes3.dex */
public final class j implements TransformationMethod {

    /* renamed from: a, reason: collision with root package name */
    public final TransformationMethod f49766a;

    public j(TransformationMethod transformationMethod) {
        this.f49766a = transformationMethod;
    }

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.f49766a;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        if (charSequence == null || h2.j.a().c() != 1) {
            return charSequence;
        }
        h2.j a2 = h2.j.a();
        a2.getClass();
        return a2.g(0, charSequence.length(), 0, charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z5, int i10, Rect rect) {
        TransformationMethod transformationMethod = this.f49766a;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z5, i10, rect);
        }
    }
}
