package H1;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import com.adjust.sdk.Constants;
import com.google.firebase.messaging.ServiceStarter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final float[][] f6051a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};

    /* renamed from: b, reason: collision with root package name */
    public static final float[][] f6052b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};

    /* renamed from: c, reason: collision with root package name */
    public static final float[] f6053c = {95.047f, 100.0f, 108.883f};

    /* renamed from: d, reason: collision with root package name */
    public static final float[][] f6054d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    /* renamed from: e, reason: collision with root package name */
    public static final Object f6055e = new Object();

    /* renamed from: f, reason: collision with root package name */
    public static Method f6056f;

    /* renamed from: g, reason: collision with root package name */
    public static boolean f6057g;

    public static int c(Context context, int i10, int i11) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i10, typedValue, true);
        return typedValue.resourceId != 0 ? i10 : i11;
    }

    public static Handler d() {
        return new Handler(Looper.getMainLooper());
    }

    public static ColorStateList e(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        if (!g(xmlPullParser, "tint")) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(1, typedValue);
        int i10 = typedValue.type;
        if (i10 == 2) {
            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
        }
        if (i10 >= 28 && i10 <= 31) {
            return ColorStateList.valueOf(typedValue.data);
        }
        Resources resources = typedArray.getResources();
        int resourceId = typedArray.getResourceId(1, 0);
        ThreadLocal threadLocal = c.f6058a;
        try {
            return c.a(resources, resources.getXml(resourceId), theme);
        } catch (Exception e10) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e10);
            return null;
        }
    }

    public static E6.m f(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i10) {
        E6.m mVar;
        if (g(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i10, typedValue);
            int i11 = typedValue.type;
            if (i11 >= 28 && i11 <= 31) {
                return new E6.m((Shader) null, (ColorStateList) null, typedValue.data);
            }
            try {
                mVar = E6.m.f(typedArray.getResources(), typedArray.getResourceId(i10, 0), theme);
            } catch (Exception e10) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e10);
                mVar = null;
            }
            if (mVar != null) {
                return mVar;
            }
        }
        return new E6.m((Shader) null, (ColorStateList) null, 0);
    }

    public static boolean g(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static int h(float f6) {
        if (f6 < 1.0f) {
            return -16777216;
        }
        if (f6 > 99.0f) {
            return -1;
        }
        float f10 = (f6 + 16.0f) / 116.0f;
        float f11 = f6 > 8.0f ? f10 * f10 * f10 : f6 / 903.2963f;
        float f12 = f10 * f10 * f10;
        boolean z5 = f12 > 0.008856452f;
        float f13 = z5 ? f12 : ((f10 * 116.0f) - 16.0f) / 903.2963f;
        if (!z5) {
            f12 = ((f10 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = f6053c;
        return I1.a.a(f13 * fArr[0], f11 * fArr[1], f12 * fArr[2]);
    }

    public static float i(int i10) {
        float f6 = i10 / 255.0f;
        return (f6 <= 0.04045f ? f6 / 12.92f : (float) Math.pow((f6 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static TypedArray j(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30, types: [android.content.res.TypedArray] */
    public static d m(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        int i10;
        ArrayList arrayList;
        int i11;
        String str;
        String str2;
        List list;
        ?? r42;
        long j10;
        Throwable th2;
        TypedArray typedArray;
        boolean isTerminated;
        do {
            next = xmlPullParser.next();
            i10 = 2;
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        xmlPullParser.require(2, null, "font-family");
        if (!xmlPullParser.getName().equals("font-family")) {
            o(xmlPullParser);
            return null;
        }
        TypedArray obtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), D1.a.f3152b);
        int i12 = 0;
        String string = obtainAttributes.getString(0);
        String string2 = obtainAttributes.getString(5);
        String string3 = obtainAttributes.getString(6);
        String string4 = obtainAttributes.getString(2);
        int resourceId = obtainAttributes.getResourceId(1, 0);
        int i13 = 3;
        int integer = obtainAttributes.getInteger(3, 1);
        int integer2 = obtainAttributes.getInteger(4, ServiceStarter.ERROR_UNKNOWN);
        String string5 = obtainAttributes.getString(7);
        obtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList2 = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        TypedArray obtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), D1.a.f3153c);
                        int i14 = obtainAttributes2.getInt(obtainAttributes2.hasValue(8) ? 8 : 1, Constants.MINIMAL_ERROR_STATUS_CODE);
                        boolean z5 = 1 == obtainAttributes2.getInt(obtainAttributes2.hasValue(6) ? 6 : 2, 0);
                        int i15 = obtainAttributes2.hasValue(9) ? 9 : 3;
                        String string6 = obtainAttributes2.getString(obtainAttributes2.hasValue(7) ? 7 : 4);
                        int i16 = obtainAttributes2.getInt(i15, 0);
                        int i17 = obtainAttributes2.hasValue(5) ? 5 : 0;
                        int resourceId2 = obtainAttributes2.getResourceId(i17, 0);
                        String string7 = obtainAttributes2.getString(i17);
                        obtainAttributes2.recycle();
                        while (xmlPullParser.next() != 3) {
                            o(xmlPullParser);
                        }
                        arrayList2.add(new f(i14, i16, resourceId2, string7, string6, z5));
                    } else {
                        o(xmlPullParser);
                    }
                }
            }
            if (arrayList2.isEmpty()) {
                return null;
            }
            return new e((f[]) arrayList2.toArray(new f[0]));
        }
        List n = n(resources, resourceId);
        ArrayList arrayList3 = new ArrayList();
        while (xmlPullParser.next() != i13) {
            if (xmlPullParser.getEventType() == i10) {
                if (xmlPullParser.getName().equals("fallback")) {
                    TypedArray obtainAttributes3 = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), D1.a.f3154d);
                    int i18 = integer;
                    try {
                        String string8 = obtainAttributes3.getString(i12);
                        String string9 = obtainAttributes3.getString(1);
                        try {
                            String string10 = obtainAttributes3.getString(i10);
                            if (string8 == null) {
                                r42 = obtainAttributes3;
                                j10 = 1;
                                throw new XmlPullParserException("query attribute must be set in fallback element");
                            }
                            while (xmlPullParser.next() != 3) {
                                try {
                                    o(xmlPullParser);
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    typedArray = obtainAttributes3;
                                    j10 = 1;
                                }
                            }
                            list = n;
                            r42 = obtainAttributes3;
                            arrayList = arrayList3;
                            str = string3;
                            str2 = string4;
                            i11 = i18;
                            j10 = 1;
                            try {
                                O1.e eVar = new O1.e(string, string2, string8, string9, string10, list);
                                if (r42 instanceof AutoCloseable) {
                                    ((AutoCloseable) r42).close();
                                } else if (r42 instanceof ExecutorService) {
                                    ExecutorService executorService = (ExecutorService) r42;
                                    if (executorService != ForkJoinPool.commonPool() && !(isTerminated = executorService.isTerminated())) {
                                        executorService.shutdown();
                                        boolean z6 = false;
                                        while (!isTerminated) {
                                            try {
                                                isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                                            } catch (InterruptedException unused) {
                                                if (!z6) {
                                                    executorService.shutdownNow();
                                                    z6 = true;
                                                }
                                            }
                                        }
                                        if (z6) {
                                            Thread.currentThread().interrupt();
                                        }
                                    }
                                } else {
                                    r42.recycle();
                                }
                                arrayList.add(eVar);
                            } catch (Throwable th4) {
                                th = th4;
                            }
                            th = th4;
                        } catch (Throwable th5) {
                            th = th5;
                            r42 = obtainAttributes3;
                            j10 = 1;
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r42 = obtainAttributes3;
                        j10 = 1;
                    }
                    th2 = th;
                    typedArray = r42;
                    if (typedArray == null) {
                        throw th2;
                    }
                    try {
                        if (typedArray instanceof AutoCloseable) {
                            typedArray.close();
                            throw th2;
                        }
                        if (!(typedArray instanceof ExecutorService)) {
                            typedArray.recycle();
                            throw th2;
                        }
                        ExecutorService executorService2 = (ExecutorService) typedArray;
                        if (executorService2 == ForkJoinPool.commonPool()) {
                            throw th2;
                        }
                        boolean isTerminated2 = executorService2.isTerminated();
                        if (isTerminated2) {
                            throw th2;
                        }
                        executorService2.shutdown();
                        boolean z10 = false;
                        while (!isTerminated2) {
                            try {
                                isTerminated2 = executorService2.awaitTermination(j10, TimeUnit.DAYS);
                            } catch (InterruptedException unused2) {
                                if (!z10) {
                                    executorService2.shutdownNow();
                                    z10 = true;
                                }
                            }
                        }
                        if (!z10) {
                            throw th2;
                        }
                        Thread.currentThread().interrupt();
                        throw th2;
                    } catch (Throwable th7) {
                        th2.addSuppressed(th7);
                        throw th2;
                    }
                }
                arrayList = arrayList3;
                i11 = integer;
                str = string3;
                str2 = string4;
                list = n;
                o(xmlPullParser);
                arrayList3 = arrayList;
                n = list;
                string3 = str;
                string4 = str2;
                i10 = 2;
                i13 = 3;
                integer = i11;
                i12 = 0;
            }
        }
        ArrayList arrayList4 = arrayList3;
        int i19 = integer;
        String str3 = string3;
        String str4 = string4;
        List list2 = n;
        if (!arrayList4.isEmpty()) {
            return new g(arrayList4, i19, integer2, string5);
        }
        if (str3 == null) {
            throw new IllegalArgumentException("The provider font XML requires query attribute or fallback children.");
        }
        arrayList4.add(new O1.e(string, string2, str3, null, null, list2));
        if (str4 != null) {
            arrayList4.add(new O1.e(string, string2, str4, null, null, list2));
        }
        return new g(arrayList4, i19, integer2, string5);
    }

    public static List n(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray obtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (obtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (obtainTypedArray.getType(0) == 1) {
                for (int i11 = 0; i11 < obtainTypedArray.length(); i11++) {
                    int resourceId = obtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        String[] stringArray = resources.getStringArray(resourceId);
                        ArrayList arrayList2 = new ArrayList();
                        for (String str : stringArray) {
                            arrayList2.add(Base64.decode(str, 0));
                        }
                        arrayList.add(arrayList2);
                    }
                }
            } else {
                String[] stringArray2 = resources.getStringArray(i10);
                ArrayList arrayList3 = new ArrayList();
                for (String str2 : stringArray2) {
                    arrayList3.add(Base64.decode(str2, 0));
                }
                arrayList.add(arrayList3);
            }
            return arrayList;
        } finally {
            obtainTypedArray.recycle();
        }
    }

    public static void o(XmlPullParser xmlPullParser) {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    public static float p() {
        return ((float) Math.pow((50.0f + 16.0d) / 116.0d, 3.0d)) * 100.0f;
    }

    public void a(int i10) {
        d().post(new j(i10, 0, this));
    }

    public void b(Typeface typeface) {
        d().post(new Aa.c(9, this, typeface));
    }

    public abstract void k(int i10);

    public abstract void l(Typeface typeface);
}
