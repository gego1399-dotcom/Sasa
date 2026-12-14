package androidx.appcompat.widget;

import android.widget.AbsListView;
import java.lang.reflect.Field;

/* renamed from: androidx.appcompat.widget.v0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1258v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Field f20611a;

    static {
        Field field = null;
        try {
            field = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
            field.setAccessible(true);
        } catch (NoSuchFieldException e10) {
            e10.printStackTrace();
        }
        f20611a = field;
    }
}
