package io.sentry.android.replay;

import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class z extends Lambda implements Function0 {

    /* renamed from: d, reason: collision with root package name */
    public static final z f48982d;

    /* renamed from: e, reason: collision with root package name */
    public static final z f48983e;

    /* renamed from: f, reason: collision with root package name */
    public static final z f48984f;

    /* renamed from: g, reason: collision with root package name */
    public static final z f48985g;

    /* renamed from: h, reason: collision with root package name */
    public static final z f48986h;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48987c;

    static {
        int i10 = 0;
        f48982d = new z(i10, 0);
        f48983e = new z(i10, 1);
        f48984f = new z(i10, 2);
        f48985g = new z(i10, 3);
        f48986h = new z(i10, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z(int i10, int i11) {
        super(i10);
        this.f48987c = i11;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, kotlin.Lazy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, kotlin.Lazy] */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Method method;
        switch (this.f48987c) {
            case 0:
                Class cls = (Class) A.f48715a.getValue();
                if (cls == null) {
                    return null;
                }
                Field declaredField = cls.getDeclaredField("mViews");
                declaredField.setAccessible(true);
                return declaredField;
            case 1:
                try {
                    return Class.forName("android.view.WindowManagerGlobal");
                } catch (Throwable th2) {
                    Log.w("WindowManagerSpy", th2);
                    return null;
                }
            case 2:
                Class cls2 = (Class) A.f48715a.getValue();
                if (cls2 == null || (method = cls2.getMethod("getInstance", null)) == null) {
                    return null;
                }
                return method.invoke(null, null);
            case 3:
                try {
                    return Class.forName("com.android.internal.policy.DecorView");
                } catch (Throwable unused) {
                    return null;
                }
            default:
                Class cls3 = (Class) F.f48736a.getValue();
                if (cls3 == null) {
                    return null;
                }
                try {
                    Field declaredField2 = cls3.getDeclaredField("mWindow");
                    declaredField2.setAccessible(true);
                    return declaredField2;
                } catch (NoSuchFieldException unused2) {
                    cls3.toString();
                    return null;
                }
        }
    }
}
