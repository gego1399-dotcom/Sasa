package o;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;
import java.util.Locale;

/* renamed from: o.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4461a implements TransformationMethod {

    /* renamed from: a, reason: collision with root package name */
    public Locale f53316a;

    @Override // android.text.method.TransformationMethod
    public final CharSequence getTransformation(CharSequence charSequence, View view) {
        if (charSequence != null) {
            return charSequence.toString().toUpperCase(this.f53316a);
        }
        return null;
    }

    @Override // android.text.method.TransformationMethod
    public final void onFocusChanged(View view, CharSequence charSequence, boolean z5, int i10, Rect rect) {
    }
}
