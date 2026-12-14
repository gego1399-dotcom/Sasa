package io.flutter.view;

import android.os.Build;
import android.util.Log;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityRecord;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final Method f47608a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f47609b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f47610c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f47611d;

    /* renamed from: e, reason: collision with root package name */
    public final Field f47612e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f47613f;

    /* JADX WARN: Multi-variable type inference failed */
    public j() {
        Method method;
        Method method2;
        Method method3;
        Method method4;
        Field field;
        Method method5;
        Method method6 = null;
        try {
            method = AccessibilityNodeInfo.class.getMethod("getSourceNodeId", null);
        } catch (NoSuchMethodException unused) {
            Log.w("AccessibilityBridge", "can't invoke AccessibilityNodeInfo#getSourceNodeId with reflection");
            method = null;
        }
        try {
            method2 = AccessibilityRecord.class.getMethod("getSourceNodeId", null);
        } catch (NoSuchMethodException unused2) {
            Log.w("AccessibilityBridge", "can't invoke AccessibiiltyRecord#getSourceNodeId with reflection");
            method2 = null;
        }
        int i10 = Build.VERSION.SDK_INT;
        Class cls = Integer.TYPE;
        if (i10 > 26) {
            try {
                Field declaredField = AccessibilityNodeInfo.class.getDeclaredField("mChildNodeIds");
                declaredField.setAccessible(true);
                method5 = Class.forName("android.util.LongArray").getMethod("get", cls);
                field = declaredField;
                method4 = null;
            } catch (ClassNotFoundException | NoSuchFieldException | NoSuchMethodException | NullPointerException unused3) {
                Log.w("AccessibilityBridge", "can't access childNodeIdsField with reflection");
                method4 = null;
                field = null;
            }
            this.f47608a = method;
            this.f47609b = method6;
            this.f47610c = method2;
            this.f47611d = method4;
            this.f47612e = field;
            this.f47613f = method5;
        }
        try {
            method3 = AccessibilityNodeInfo.class.getMethod("getParentNodeId", null);
        } catch (NoSuchMethodException unused4) {
            Log.w("AccessibilityBridge", "can't invoke getParentNodeId with reflection");
            method3 = null;
        }
        try {
            method4 = AccessibilityNodeInfo.class.getMethod("getChildId", cls);
            field = null;
        } catch (NoSuchMethodException unused5) {
            Log.w("AccessibilityBridge", "can't invoke getChildId with reflection");
            method4 = null;
            field = null;
        }
        method6 = method3;
        method5 = field;
        this.f47608a = method;
        this.f47609b = method6;
        this.f47610c = method2;
        this.f47611d = method4;
        this.f47612e = field;
        this.f47613f = method5;
    }

    public static Long a(j jVar, AccessibilityRecord accessibilityRecord) {
        Method method = jVar.f47610c;
        if (method != null) {
            try {
                return (Long) method.invoke(accessibilityRecord, null);
            } catch (IllegalAccessException e10) {
                Log.w("AccessibilityBridge", "Failed to access the getRecordSourceNodeId method.", e10);
            } catch (InvocationTargetException e11) {
                Log.w("AccessibilityBridge", "The getRecordSourceNodeId method threw an exception when invoked.", e11);
            }
        }
        return null;
    }

    public static boolean b(int i10, long j10) {
        return (j10 & (1 << i10)) != 0;
    }
}
