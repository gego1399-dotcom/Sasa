package I1;

import O1.k;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.room.I;
import com.adjust.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class f extends I {

    /* renamed from: i, reason: collision with root package name */
    public static Class f6926i = null;

    /* renamed from: j, reason: collision with root package name */
    public static Constructor f6927j = null;

    /* renamed from: k, reason: collision with root package name */
    public static Method f6928k = null;

    /* renamed from: l, reason: collision with root package name */
    public static Method f6929l = null;
    public static boolean m = false;

    /* renamed from: b, reason: collision with root package name */
    public final Class f6930b;

    /* renamed from: c, reason: collision with root package name */
    public final Constructor f6931c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f6932d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f6933e;

    /* renamed from: f, reason: collision with root package name */
    public final Method f6934f;

    /* renamed from: g, reason: collision with root package name */
    public final Method f6935g;

    /* renamed from: h, reason: collision with root package name */
    public final Method f6936h;

    public f() {
        Method method;
        Constructor<?> constructor;
        Method method2;
        Method method3;
        Method method4;
        Method method5;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            method2 = f2(cls2);
            Class cls3 = Integer.TYPE;
            method3 = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method4 = cls2.getMethod("freeze", null);
            method5 = cls2.getMethod("abortCreation", null);
            method = g2(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e10.getClass().getName()), e10);
            method = null;
            constructor = null;
            method2 = null;
            method3 = null;
            method4 = null;
            method5 = null;
        }
        this.f6930b = cls;
        this.f6931c = constructor;
        this.f6932d = method2;
        this.f6933e = method3;
        this.f6934f = method4;
        this.f6935g = method5;
        this.f6936h = method;
    }

    public static boolean b2(int i10, Object obj, String str, boolean z5) {
        e2();
        try {
            return ((Boolean) f6928k.invoke(obj, str, Integer.valueOf(i10), Boolean.valueOf(z5))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e10) {
            throw new RuntimeException(e10);
        }
    }

    public static void e2() {
        Method method;
        Class<?> cls;
        Method method2;
        if (m) {
            return;
        }
        m = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e10) {
            Log.e("TypefaceCompatApi21Impl", e10.getClass().getName(), e10);
            method = null;
            cls = null;
            method2 = null;
        }
        f6927j = constructor;
        f6926i = cls;
        f6928k = method2;
        f6929l = method;
    }

    public static Method f2(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    public final boolean a2(Context context, Object obj, String str, int i10, int i11, int i12, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f6932d.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface c2(Object obj) {
        try {
            Object newInstance = Array.newInstance((Class<?>) this.f6930b, 1);
            Array.set(newInstance, 0, obj);
            return (Typeface) this.f6936h.invoke(null, newInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean d2(Object obj) {
        try {
            return ((Boolean) this.f6934f.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method g2(Class cls) {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // androidx.room.I
    public final Typeface h0(Context context, H1.e eVar, Resources resources, int i10) {
        Object obj;
        Method method = this.f6932d;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method != null) {
            try {
                obj = this.f6931c.newInstance(null);
            } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                obj = null;
            }
            if (obj != null) {
                H1.f[] fVarArr = eVar.f6059a;
                int length = fVarArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        H1.f fVar = fVarArr[i11];
                        Context context2 = context;
                        if (a2(context2, obj, fVar.f6060a, fVar.f6064e, fVar.f6061b, fVar.f6062c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fVar.f6063d))) {
                            i11++;
                            context = context2;
                        } else {
                            try {
                                this.f6935g.invoke(obj, null);
                                break;
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                    } else if (d2(obj)) {
                        return c2(obj);
                    }
                }
            }
            return null;
        }
        e2();
        try {
            Object newInstance = f6927j.newInstance(null);
            for (H1.f fVar2 : eVar.f6059a) {
                File d02 = za.f.d0(context);
                if (d02 == null) {
                    return null;
                }
                try {
                    if (za.f.z(d02, resources, fVar2.f6065f)) {
                        if (b2(fVar2.f6061b, newInstance, d02.getPath(), fVar2.f6062c)) {
                            d02.delete();
                        }
                    }
                } catch (RuntimeException unused3) {
                } catch (Throwable th2) {
                    d02.delete();
                    throw th2;
                }
                d02.delete();
                return null;
            }
            e2();
            try {
                Object newInstance2 = Array.newInstance((Class<?>) f6926i, 1);
                Array.set(newInstance2, 0, newInstance);
                return (Typeface) f6929l.invoke(null, newInstance2);
            } catch (IllegalAccessException | InvocationTargetException e10) {
                throw new RuntimeException(e10);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // androidx.room.I
    public final Typeface i0(Context context, k[] kVarArr, int i10) {
        Object obj;
        Typeface c2;
        boolean z5;
        if (kVarArr.length >= 1) {
            Method method = this.f6932d;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap hashMap = new HashMap();
                    for (k kVar : kVarArr) {
                        if (kVar.f11042f == 0) {
                            Uri uri = kVar.f11037a;
                            if (!hashMap.containsKey(uri)) {
                                hashMap.put(uri, za.f.n0(context, uri));
                            }
                        }
                    }
                    Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                    try {
                        obj = this.f6931c.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        obj = null;
                    }
                    if (obj != null) {
                        int length = kVarArr.length;
                        int i11 = 0;
                        boolean z6 = false;
                        while (true) {
                            Method method2 = this.f6935g;
                            if (i11 < length) {
                                k kVar2 = kVarArr[i11];
                                ByteBuffer byteBuffer = (ByteBuffer) unmodifiableMap.get(kVar2.f11037a);
                                if (byteBuffer != null) {
                                    try {
                                        z5 = ((Boolean) this.f6933e.invoke(obj, byteBuffer, Integer.valueOf(kVar2.f11038b), null, Integer.valueOf(kVar2.f11039c), Integer.valueOf(kVar2.f11040d ? 1 : 0))).booleanValue();
                                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                                        z5 = false;
                                    }
                                    if (!z5) {
                                        method2.invoke(obj, null);
                                        break;
                                    }
                                    z6 = true;
                                }
                                i11++;
                                z6 = z6;
                            } else if (!z6) {
                                method2.invoke(obj, null);
                            } else if (d2(obj) && (c2 = c2(obj)) != null) {
                                return Typeface.create(c2, i10);
                            }
                        }
                    }
                } else {
                    int i12 = (i10 & 1) == 0 ? Constants.MINIMAL_ERROR_STATUS_CODE : 700;
                    boolean z10 = (i10 & 2) != 0;
                    k kVar3 = null;
                    int i13 = Integer.MAX_VALUE;
                    for (k kVar4 : kVarArr) {
                        int abs = (Math.abs(kotlin.jvm.internal.k.J(kVar4) - i12) * 2) + (kotlin.jvm.internal.k.K(kVar4) == z10 ? 0 : 1);
                        if (kVar3 == null || i13 > abs) {
                            kVar3 = kVar4;
                            i13 = abs;
                        }
                    }
                    ParcelFileDescriptor openFileDescriptor = context.getContentResolver().openFileDescriptor(kVar3.f11037a, "r", null);
                    if (openFileDescriptor != null) {
                        try {
                            Typeface build = new Typeface.Builder(openFileDescriptor.getFileDescriptor()).setWeight(kVar3.f11039c).setItalic(kVar3.f11040d).build();
                            openFileDescriptor.close();
                            return build;
                        } finally {
                        }
                    }
                    if (openFileDescriptor != null) {
                        openFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // androidx.room.I
    public final Typeface l0(Context context, Resources resources, int i10, String str, int i11) {
        Object obj;
        Method method = this.f6932d;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.l0(context, resources, i10, str, i11);
        }
        try {
            obj = this.f6931c.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            obj = null;
        }
        if (obj != null) {
            if (!a2(context, obj, str, 0, -1, -1, null)) {
                try {
                    this.f6935g.invoke(obj, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (d2(obj)) {
                return c2(obj);
            }
        }
        return null;
    }
}
