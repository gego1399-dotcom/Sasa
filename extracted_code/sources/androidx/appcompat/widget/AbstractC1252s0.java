package androidx.appcompat.widget;

import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import java.lang.reflect.Method;

/* renamed from: androidx.appcompat.widget.s0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1252s0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f20597a;

    /* renamed from: b, reason: collision with root package name */
    public static final Method f20598b;

    /* renamed from: c, reason: collision with root package name */
    public static final Method f20599c;

    /* renamed from: d, reason: collision with root package name */
    public static final boolean f20600d;

    static {
        try {
            Class cls = Integer.TYPE;
            Class cls2 = Boolean.TYPE;
            Class cls3 = Float.TYPE;
            Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, cls2, cls3, cls3);
            f20597a = declaredMethod;
            declaredMethod.setAccessible(true);
            Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
            f20598b = declaredMethod2;
            declaredMethod2.setAccessible(true);
            Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
            f20599c = declaredMethod3;
            declaredMethod3.setAccessible(true);
            f20600d = true;
        } catch (NoSuchMethodException e10) {
            e10.printStackTrace();
        }
    }
}
