package I4;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import androidx.window.extensions.core.util.function.Consumer;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.w;
import kotlin.jvm.internal.x;

/* loaded from: classes.dex */
public final class d extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f7484c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f7485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(e eVar, int i10) {
        super(0);
        this.f7484c = i10;
        this.f7485d = eVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z5;
        Class cls;
        boolean z6;
        boolean z10;
        switch (this.f7484c) {
            case 0:
                Class<?> loadClass = this.f7485d.f7486a.loadClass("androidx.window.extensions.layout.FoldingFeature");
                Intrinsics.c(loadClass, "loader.loadClass(FOLDING_FEATURE_CLASS)");
                Method getBoundsMethod = loadClass.getMethod("getBounds", null);
                Method getTypeMethod = loadClass.getMethod("getType", null);
                Method getStateMethod = loadClass.getMethod("getState", null);
                Intrinsics.c(getBoundsMethod, "getBoundsMethod");
                x xVar = w.f50902a;
                if (Vb.c.r(getBoundsMethod, xVar.b(Rect.class)) && Modifier.isPublic(getBoundsMethod.getModifiers())) {
                    Intrinsics.c(getTypeMethod, "getTypeMethod");
                    Class cls2 = Integer.TYPE;
                    if (Vb.c.r(getTypeMethod, xVar.b(cls2)) && Modifier.isPublic(getTypeMethod.getModifiers())) {
                        Intrinsics.c(getStateMethod, "getStateMethod");
                        if (Vb.c.r(getStateMethod, xVar.b(cls2)) && Modifier.isPublic(getStateMethod.getModifiers())) {
                            z5 = true;
                            return Boolean.valueOf(z5);
                        }
                    }
                }
                z5 = false;
                return Boolean.valueOf(z5);
            case 1:
                e eVar = this.f7485d;
                try {
                    cls = eVar.f7487b.b();
                } catch (ClassNotFoundException unused) {
                    cls = null;
                }
                if (cls == null) {
                    return Boolean.FALSE;
                }
                Class<?> loadClass2 = eVar.f7486a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                Intrinsics.c(loadClass2, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method addListenerMethod = loadClass2.getMethod("addWindowLayoutInfoListener", Activity.class, cls);
                Method removeListenerMethod = loadClass2.getMethod("removeWindowLayoutInfoListener", cls);
                Intrinsics.c(addListenerMethod, "addListenerMethod");
                if (Modifier.isPublic(addListenerMethod.getModifiers())) {
                    Intrinsics.c(removeListenerMethod, "removeListenerMethod");
                    if (Modifier.isPublic(removeListenerMethod.getModifiers())) {
                        z6 = true;
                        return Boolean.valueOf(z6);
                    }
                }
                z6 = false;
                return Boolean.valueOf(z6);
            case 2:
                Class<?> loadClass3 = this.f7485d.f7486a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                Intrinsics.c(loadClass3, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Method addListenerMethod2 = loadClass3.getMethod("addWindowLayoutInfoListener", Context.class, Consumer.class);
                Method removeListenerMethod2 = loadClass3.getMethod("removeWindowLayoutInfoListener", Consumer.class);
                Intrinsics.c(addListenerMethod2, "addListenerMethod");
                if (Modifier.isPublic(addListenerMethod2.getModifiers())) {
                    Intrinsics.c(removeListenerMethod2, "removeListenerMethod");
                    if (Modifier.isPublic(removeListenerMethod2.getModifiers())) {
                        z10 = true;
                        return Boolean.valueOf(z10);
                    }
                }
                z10 = false;
                return Boolean.valueOf(z10);
            default:
                e eVar2 = this.f7485d;
                Class<?> loadClass4 = eVar2.f7488c.f3955a.loadClass("androidx.window.extensions.WindowExtensions");
                Intrinsics.c(loadClass4, "loader.loadClass(WindowE….WINDOW_EXTENSIONS_CLASS)");
                Method getWindowLayoutComponentMethod = loadClass4.getMethod("getWindowLayoutComponent", null);
                Class<?> loadClass5 = eVar2.f7486a.loadClass("androidx.window.extensions.layout.WindowLayoutComponent");
                Intrinsics.c(loadClass5, "loader.loadClass(WINDOW_LAYOUT_COMPONENT_CLASS)");
                Intrinsics.c(getWindowLayoutComponentMethod, "getWindowLayoutComponentMethod");
                return Boolean.valueOf(Modifier.isPublic(getWindowLayoutComponentMethod.getModifiers()) && getWindowLayoutComponentMethod.getReturnType().equals(loadClass5));
        }
    }
}
