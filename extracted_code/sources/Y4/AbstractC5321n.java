package y4;

import android.animation.ObjectAnimator;
import android.animation.TypeConverter;
import android.graphics.Path;
import android.util.Property;

/* renamed from: y4.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5321n {
    public static <T, V> ObjectAnimator a(T t9, Property<T, V> property, Path path) {
        return ObjectAnimator.ofObject(t9, property, (TypeConverter) null, path);
    }
}
