package A1;

import Rh.C;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.gms.location.LocationRequest;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.oppwa.mobile.connect.BuildConfig;
import g0.AbstractC3328c;
import io.sentry.protocol.User;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.mp4parser.boxes.microsoft.XtraBox;
import org.xmlpull.v1.XmlPullParserException;
import w1.AbstractC5079a;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f503d = {0, 4, 8};

    /* renamed from: e, reason: collision with root package name */
    public static final SparseIntArray f504e;

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f505a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final boolean f506b = true;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f507c = new HashMap();

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f504e = sparseIntArray;
        sparseIntArray.append(76, 25);
        sparseIntArray.append(77, 26);
        sparseIntArray.append(79, 29);
        sparseIntArray.append(80, 30);
        sparseIntArray.append(86, 36);
        sparseIntArray.append(85, 35);
        sparseIntArray.append(58, 4);
        sparseIntArray.append(57, 3);
        sparseIntArray.append(55, 1);
        sparseIntArray.append(94, 6);
        sparseIntArray.append(95, 7);
        sparseIntArray.append(65, 17);
        sparseIntArray.append(66, 18);
        sparseIntArray.append(67, 19);
        sparseIntArray.append(0, 27);
        sparseIntArray.append(81, 32);
        sparseIntArray.append(82, 33);
        sparseIntArray.append(64, 10);
        sparseIntArray.append(63, 9);
        sparseIntArray.append(98, 13);
        sparseIntArray.append(101, 16);
        sparseIntArray.append(99, 14);
        sparseIntArray.append(96, 11);
        sparseIntArray.append(100, 15);
        sparseIntArray.append(97, 12);
        sparseIntArray.append(89, 40);
        sparseIntArray.append(74, 39);
        sparseIntArray.append(73, 41);
        sparseIntArray.append(88, 42);
        sparseIntArray.append(72, 20);
        sparseIntArray.append(87, 37);
        sparseIntArray.append(62, 5);
        sparseIntArray.append(75, 82);
        sparseIntArray.append(84, 82);
        sparseIntArray.append(78, 82);
        sparseIntArray.append(56, 82);
        sparseIntArray.append(54, 82);
        sparseIntArray.append(5, 24);
        sparseIntArray.append(7, 28);
        sparseIntArray.append(23, 31);
        sparseIntArray.append(24, 8);
        sparseIntArray.append(6, 34);
        sparseIntArray.append(8, 2);
        sparseIntArray.append(3, 23);
        sparseIntArray.append(4, 21);
        sparseIntArray.append(2, 22);
        sparseIntArray.append(13, 43);
        sparseIntArray.append(26, 44);
        sparseIntArray.append(21, 45);
        sparseIntArray.append(22, 46);
        sparseIntArray.append(20, 60);
        sparseIntArray.append(18, 47);
        sparseIntArray.append(19, 48);
        sparseIntArray.append(14, 49);
        sparseIntArray.append(15, 50);
        sparseIntArray.append(16, 51);
        sparseIntArray.append(17, 52);
        sparseIntArray.append(25, 53);
        sparseIntArray.append(90, 54);
        sparseIntArray.append(68, 55);
        sparseIntArray.append(91, 56);
        sparseIntArray.append(69, 57);
        sparseIntArray.append(92, 58);
        sparseIntArray.append(70, 59);
        sparseIntArray.append(59, 61);
        sparseIntArray.append(61, 62);
        sparseIntArray.append(60, 63);
        sparseIntArray.append(27, 64);
        sparseIntArray.append(106, 65);
        sparseIntArray.append(33, 66);
        sparseIntArray.append(107, 67);
        sparseIntArray.append(103, 79);
        sparseIntArray.append(1, 38);
        sparseIntArray.append(102, 68);
        sparseIntArray.append(93, 69);
        sparseIntArray.append(71, 70);
        sparseIntArray.append(31, 71);
        sparseIntArray.append(29, 72);
        sparseIntArray.append(30, 73);
        sparseIntArray.append(32, 74);
        sparseIntArray.append(28, 75);
        sparseIntArray.append(LocationRequest.PRIORITY_LOW_POWER, 76);
        sparseIntArray.append(83, 77);
        sparseIntArray.append(108, 78);
        sparseIntArray.append(53, 80);
        sparseIntArray.append(52, 81);
    }

    public static int[] c(Barrier barrier, String str) {
        int i10;
        String[] split = str.split(",");
        Context context = barrier.getContext();
        int[] iArr = new int[split.length];
        int i11 = 0;
        int i12 = 0;
        while (i11 < split.length) {
            String trim = split[i11].trim();
            Object obj = null;
            try {
                i10 = p.class.getField(trim).getInt(null);
            } catch (Exception unused) {
                i10 = 0;
            }
            if (i10 == 0) {
                i10 = context.getResources().getIdentifier(trim, User.JsonKeys.ID, context.getPackageName());
            }
            if (i10 == 0 && barrier.isInEditMode() && (barrier.getParent() instanceof ConstraintLayout)) {
                ConstraintLayout constraintLayout = (ConstraintLayout) barrier.getParent();
                if (trim != null) {
                    HashMap hashMap = constraintLayout.m;
                    if (hashMap != null && hashMap.containsKey(trim)) {
                        obj = constraintLayout.m.get(trim);
                    }
                } else {
                    constraintLayout.getClass();
                }
                if (obj != null && (obj instanceof Integer)) {
                    i10 = ((Integer) obj).intValue();
                }
            }
            iArr[i12] = i10;
            i11++;
            i12++;
        }
        return i12 != split.length ? Arrays.copyOf(iArr, i12) : iArr;
    }

    public static h d(Context context, AttributeSet attributeSet) {
        h hVar = new h();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f508a);
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i10 = 0; i10 < indexCount; i10++) {
            int index = obtainStyledAttributes.getIndex(i10);
            j jVar = hVar.f421c;
            l lVar = hVar.f423e;
            i iVar = hVar.f422d;
            if (index != 1 && 23 != index && 24 != index) {
                jVar.getClass();
                iVar.getClass();
                lVar.getClass();
            }
            SparseIntArray sparseIntArray = f504e;
            int i11 = sparseIntArray.get(index);
            k kVar = hVar.f420b;
            switch (i11) {
                case 1:
                    iVar.f471o = f(obtainStyledAttributes, index, iVar.f471o);
                    break;
                case 2:
                    iVar.f431F = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f431F);
                    break;
                case 3:
                    iVar.n = f(obtainStyledAttributes, index, iVar.n);
                    break;
                case 4:
                    iVar.m = f(obtainStyledAttributes, index, iVar.m);
                    break;
                case 5:
                    iVar.f477v = obtainStyledAttributes.getString(index);
                    break;
                case 6:
                    iVar.f481z = obtainStyledAttributes.getDimensionPixelOffset(index, iVar.f481z);
                    break;
                case 7:
                    iVar.f426A = obtainStyledAttributes.getDimensionPixelOffset(index, iVar.f426A);
                    break;
                case 8:
                    iVar.f432G = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f432G);
                    break;
                case 9:
                    iVar.f475s = f(obtainStyledAttributes, index, iVar.f475s);
                    break;
                case 10:
                    iVar.f474r = f(obtainStyledAttributes, index, iVar.f474r);
                    break;
                case 11:
                    iVar.f437L = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f437L);
                    break;
                case 12:
                    iVar.f438M = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f438M);
                    break;
                case 13:
                    iVar.f434I = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f434I);
                    break;
                case 14:
                    iVar.f436K = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f436K);
                    break;
                case 15:
                    iVar.f439N = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f439N);
                    break;
                case 16:
                    iVar.f435J = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f435J);
                    break;
                case 17:
                    iVar.f456d = obtainStyledAttributes.getDimensionPixelOffset(index, iVar.f456d);
                    break;
                case 18:
                    iVar.f458e = obtainStyledAttributes.getDimensionPixelOffset(index, iVar.f458e);
                    break;
                case 19:
                    iVar.f460f = obtainStyledAttributes.getFloat(index, iVar.f460f);
                    break;
                case 20:
                    iVar.f476t = obtainStyledAttributes.getFloat(index, iVar.f476t);
                    break;
                case 21:
                    iVar.f455c = obtainStyledAttributes.getLayoutDimension(index, iVar.f455c);
                    break;
                case 22:
                    int i12 = obtainStyledAttributes.getInt(index, kVar.f487a);
                    kVar.f487a = i12;
                    kVar.f487a = f503d[i12];
                    break;
                case 23:
                    iVar.f454b = obtainStyledAttributes.getLayoutDimension(index, iVar.f454b);
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    iVar.f428C = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f428C);
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    iVar.f462g = f(obtainStyledAttributes, index, iVar.f462g);
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    iVar.f464h = f(obtainStyledAttributes, index, iVar.f464h);
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    iVar.f427B = obtainStyledAttributes.getInt(index, iVar.f427B);
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    iVar.f429D = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f429D);
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    iVar.f466i = f(obtainStyledAttributes, index, iVar.f466i);
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    iVar.f468j = f(obtainStyledAttributes, index, iVar.f468j);
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    iVar.f433H = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f433H);
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    iVar.f472p = f(obtainStyledAttributes, index, iVar.f472p);
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    iVar.f473q = f(obtainStyledAttributes, index, iVar.f473q);
                    break;
                case 34:
                    iVar.f430E = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f430E);
                    break;
                case 35:
                    iVar.f470l = f(obtainStyledAttributes, index, iVar.f470l);
                    break;
                case 36:
                    iVar.f469k = f(obtainStyledAttributes, index, iVar.f469k);
                    break;
                case 37:
                    iVar.u = obtainStyledAttributes.getFloat(index, iVar.u);
                    break;
                case 38:
                    hVar.f419a = obtainStyledAttributes.getResourceId(index, hVar.f419a);
                    break;
                case 39:
                    iVar.f441P = obtainStyledAttributes.getFloat(index, iVar.f441P);
                    break;
                case 40:
                    iVar.f440O = obtainStyledAttributes.getFloat(index, iVar.f440O);
                    break;
                case 41:
                    iVar.f442Q = obtainStyledAttributes.getInt(index, iVar.f442Q);
                    break;
                case 42:
                    iVar.f443R = obtainStyledAttributes.getInt(index, iVar.f443R);
                    break;
                case 43:
                    kVar.f489c = obtainStyledAttributes.getFloat(index, kVar.f489c);
                    break;
                case 44:
                    lVar.f501k = true;
                    lVar.f502l = obtainStyledAttributes.getDimension(index, lVar.f502l);
                    break;
                case 45:
                    lVar.f492b = obtainStyledAttributes.getFloat(index, lVar.f492b);
                    break;
                case 46:
                    lVar.f493c = obtainStyledAttributes.getFloat(index, lVar.f493c);
                    break;
                case 47:
                    lVar.f494d = obtainStyledAttributes.getFloat(index, lVar.f494d);
                    break;
                case 48:
                    lVar.f495e = obtainStyledAttributes.getFloat(index, lVar.f495e);
                    break;
                case 49:
                    lVar.f496f = obtainStyledAttributes.getDimension(index, lVar.f496f);
                    break;
                case 50:
                    lVar.f497g = obtainStyledAttributes.getDimension(index, lVar.f497g);
                    break;
                case 51:
                    lVar.f498h = obtainStyledAttributes.getDimension(index, lVar.f498h);
                    break;
                case 52:
                    lVar.f499i = obtainStyledAttributes.getDimension(index, lVar.f499i);
                    break;
                case 53:
                    lVar.f500j = obtainStyledAttributes.getDimension(index, lVar.f500j);
                    break;
                case 54:
                    iVar.f444S = obtainStyledAttributes.getInt(index, iVar.f444S);
                    break;
                case 55:
                    iVar.f445T = obtainStyledAttributes.getInt(index, iVar.f445T);
                    break;
                case 56:
                    iVar.f446U = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f446U);
                    break;
                case 57:
                    iVar.f447V = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f447V);
                    break;
                case 58:
                    iVar.f448W = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f448W);
                    break;
                case 59:
                    iVar.f449X = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f449X);
                    break;
                case 60:
                    lVar.f491a = obtainStyledAttributes.getFloat(index, lVar.f491a);
                    break;
                case 61:
                    iVar.f478w = f(obtainStyledAttributes, index, iVar.f478w);
                    break;
                case 62:
                    iVar.f479x = obtainStyledAttributes.getDimensionPixelSize(index, iVar.f479x);
                    break;
                case 63:
                    iVar.f480y = obtainStyledAttributes.getFloat(index, iVar.f480y);
                    break;
                case 64:
                    jVar.f483a = f(obtainStyledAttributes, index, jVar.f483a);
                    break;
                case 65:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                        jVar.getClass();
                        break;
                    } else {
                        String str = AbstractC5079a.f56917a[obtainStyledAttributes.getInteger(index, 0)];
                        jVar.getClass();
                        break;
                    }
                case 66:
                    obtainStyledAttributes.getInt(index, 0);
                    jVar.getClass();
                    break;
                case 67:
                    jVar.f486d = obtainStyledAttributes.getFloat(index, jVar.f486d);
                    break;
                case 68:
                    kVar.f490d = obtainStyledAttributes.getFloat(index, kVar.f490d);
                    break;
                case 69:
                    iVar.f450Y = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 70:
                    iVar.f451Z = obtainStyledAttributes.getFloat(index, 1.0f);
                    break;
                case 71:
                    Log.e("ConstraintSet", "CURRENTLY UNSUPPORTED");
                    break;
                case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                    iVar.f453a0 = obtainStyledAttributes.getInt(index, iVar.f453a0);
                    break;
                case 73:
                    iVar.b0 = obtainStyledAttributes.getDimensionPixelSize(index, iVar.b0);
                    break;
                case 74:
                    iVar.f459e0 = obtainStyledAttributes.getString(index);
                    break;
                case 75:
                    iVar.f467i0 = obtainStyledAttributes.getBoolean(index, iVar.f467i0);
                    break;
                case 76:
                    jVar.f484b = obtainStyledAttributes.getInt(index, jVar.f484b);
                    break;
                case 77:
                    iVar.f461f0 = obtainStyledAttributes.getString(index);
                    break;
                case 78:
                    kVar.f488b = obtainStyledAttributes.getInt(index, kVar.f488b);
                    break;
                case 79:
                    jVar.f485c = obtainStyledAttributes.getFloat(index, jVar.f485c);
                    break;
                case 80:
                    iVar.f463g0 = obtainStyledAttributes.getBoolean(index, iVar.f463g0);
                    break;
                case 81:
                    iVar.f465h0 = obtainStyledAttributes.getBoolean(index, iVar.f465h0);
                    break;
                case 82:
                    Log.w("ConstraintSet", "unused attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
                default:
                    Log.w("ConstraintSet", "Unknown attribute 0x" + Integer.toHexString(index) + "   " + sparseIntArray.get(index));
                    break;
            }
        }
        obtainStyledAttributes.recycle();
        return hVar;
    }

    public static int f(TypedArray typedArray, int i10, int i11) {
        int resourceId = typedArray.getResourceId(i10, i11);
        return resourceId == -1 ? typedArray.getInt(i10, -1) : resourceId;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void a(ConstraintLayout constraintLayout) {
        int i10;
        HashSet hashSet;
        int i11;
        int i12;
        String str;
        m mVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = mVar.f507c;
        HashSet hashSet2 = new HashSet(hashMap.keySet());
        int i13 = 0;
        while (i13 < childCount) {
            View childAt = constraintLayout.getChildAt(i13);
            int id2 = childAt.getId();
            if (!hashMap.containsKey(Integer.valueOf(id2))) {
                StringBuilder sb2 = new StringBuilder("id unknown ");
                try {
                    str = childAt.getContext().getResources().getResourceEntryName(childAt.getId());
                } catch (Exception unused) {
                    str = GrsBaseInfo.CountryCodeSource.UNKNOWN;
                }
                sb2.append(str);
                Log.w("ConstraintSet", sb2.toString());
            } else {
                if (mVar.f506b && id2 == -1) {
                    throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
                }
                if (id2 != -1 && hashMap.containsKey(Integer.valueOf(id2))) {
                    hashSet2.remove(Integer.valueOf(id2));
                    h hVar = (h) hashMap.get(Integer.valueOf(id2));
                    if (childAt instanceof Barrier) {
                        hVar.f422d.c0 = 1;
                    }
                    i iVar = hVar.f422d;
                    k kVar = hVar.f420b;
                    l lVar = hVar.f423e;
                    int i14 = iVar.c0;
                    if (i14 != -1 && i14 == 1) {
                        Barrier barrier = (Barrier) childAt;
                        barrier.setId(id2);
                        barrier.setType(iVar.f453a0);
                        barrier.setMargin(iVar.b0);
                        barrier.setAllowsGoneWidget(iVar.f467i0);
                        int[] iArr = iVar.f457d0;
                        if (iArr != null) {
                            barrier.setReferencedIds(iArr);
                        } else {
                            String str2 = iVar.f459e0;
                            if (str2 != null) {
                                int[] c2 = c(barrier, str2);
                                iVar.f457d0 = c2;
                                barrier.setReferencedIds(c2);
                            }
                        }
                    }
                    d dVar = (d) childAt.getLayoutParams();
                    dVar.a();
                    hVar.a(dVar);
                    HashMap hashMap2 = hVar.f424f;
                    Class<?> cls = childAt.getClass();
                    for (String str3 : hashMap2.keySet()) {
                        a aVar = (a) hashMap2.get(str3);
                        int i15 = childCount;
                        String p10 = C.p("set", str3);
                        HashSet hashSet3 = hashSet2;
                        try {
                            int d7 = AbstractC3328c.d(aVar.f333a);
                            Class cls2 = Integer.TYPE;
                            Class cls3 = Float.TYPE;
                            switch (d7) {
                                case 0:
                                    i12 = i13;
                                    cls.getMethod(p10, cls2).invoke(childAt, Integer.valueOf(aVar.f334b));
                                    break;
                                case 1:
                                    i12 = i13;
                                    cls.getMethod(p10, cls3).invoke(childAt, Float.valueOf(aVar.f335c));
                                    break;
                                case 2:
                                    i12 = i13;
                                    cls.getMethod(p10, cls2).invoke(childAt, Integer.valueOf(aVar.f338f));
                                    break;
                                case 3:
                                    Method method = cls.getMethod(p10, Drawable.class);
                                    i12 = i13;
                                    try {
                                        ColorDrawable colorDrawable = new ColorDrawable();
                                        colorDrawable.setColor(aVar.f338f);
                                        method.invoke(childAt, colorDrawable);
                                    } catch (IllegalAccessException e10) {
                                        e = e10;
                                        StringBuilder v10 = C.v(" Custom Attribute \"", str3, "\" not found on ");
                                        v10.append(cls.getName());
                                        Log.e("TransitionLayout", v10.toString());
                                        e.printStackTrace();
                                        childCount = i15;
                                        hashSet2 = hashSet3;
                                        i13 = i12;
                                    } catch (NoSuchMethodException e11) {
                                        e = e11;
                                        Log.e("TransitionLayout", e.getMessage());
                                        Log.e("TransitionLayout", " Custom Attribute \"" + str3 + "\" not found on " + cls.getName());
                                        Log.e("TransitionLayout", cls.getName() + " must have a method " + p10);
                                        childCount = i15;
                                        hashSet2 = hashSet3;
                                        i13 = i12;
                                    } catch (InvocationTargetException e12) {
                                        e = e12;
                                        StringBuilder v11 = C.v(" Custom Attribute \"", str3, "\" not found on ");
                                        v11.append(cls.getName());
                                        Log.e("TransitionLayout", v11.toString());
                                        e.printStackTrace();
                                        childCount = i15;
                                        hashSet2 = hashSet3;
                                        i13 = i12;
                                    }
                                case 4:
                                    cls.getMethod(p10, CharSequence.class).invoke(childAt, aVar.f336d);
                                    i12 = i13;
                                    break;
                                case 5:
                                    cls.getMethod(p10, Boolean.TYPE).invoke(childAt, Boolean.valueOf(aVar.f337e));
                                    i12 = i13;
                                    break;
                                case 6:
                                    cls.getMethod(p10, cls3).invoke(childAt, Float.valueOf(aVar.f335c));
                                    i12 = i13;
                                    break;
                                default:
                                    i12 = i13;
                                    break;
                            }
                        } catch (IllegalAccessException e13) {
                            e = e13;
                            i12 = i13;
                        } catch (NoSuchMethodException e14) {
                            e = e14;
                            i12 = i13;
                        } catch (InvocationTargetException e15) {
                            e = e15;
                            i12 = i13;
                        }
                        childCount = i15;
                        hashSet2 = hashSet3;
                        i13 = i12;
                    }
                    i10 = childCount;
                    hashSet = hashSet2;
                    i11 = i13;
                    childAt.setLayoutParams(dVar);
                    if (kVar.f488b == 0) {
                        childAt.setVisibility(kVar.f487a);
                    }
                    childAt.setAlpha(kVar.f489c);
                    childAt.setRotation(lVar.f491a);
                    childAt.setRotationX(lVar.f492b);
                    childAt.setRotationY(lVar.f493c);
                    childAt.setScaleX(lVar.f494d);
                    childAt.setScaleY(lVar.f495e);
                    if (!Float.isNaN(lVar.f496f)) {
                        childAt.setPivotX(lVar.f496f);
                    }
                    if (!Float.isNaN(lVar.f497g)) {
                        childAt.setPivotY(lVar.f497g);
                    }
                    childAt.setTranslationX(lVar.f498h);
                    childAt.setTranslationY(lVar.f499i);
                    childAt.setTranslationZ(lVar.f500j);
                    if (lVar.f501k) {
                        childAt.setElevation(lVar.f502l);
                    }
                    i13 = i11 + 1;
                    mVar = this;
                    childCount = i10;
                    hashSet2 = hashSet;
                }
            }
            i10 = childCount;
            hashSet = hashSet2;
            i11 = i13;
            i13 = i11 + 1;
            mVar = this;
            childCount = i10;
            hashSet2 = hashSet;
        }
        Iterator it = hashSet2.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            h hVar2 = (h) hashMap.get(num);
            i iVar2 = hVar2.f422d;
            int i16 = iVar2.c0;
            if (i16 != -1 && i16 == 1) {
                Barrier barrier2 = new Barrier(constraintLayout.getContext());
                barrier2.setId(num.intValue());
                int[] iArr2 = iVar2.f457d0;
                if (iArr2 != null) {
                    barrier2.setReferencedIds(iArr2);
                } else {
                    String str4 = iVar2.f459e0;
                    if (str4 != null) {
                        int[] c4 = c(barrier2, str4);
                        iVar2.f457d0 = c4;
                        barrier2.setReferencedIds(c4);
                    }
                }
                barrier2.setType(iVar2.f453a0);
                barrier2.setMargin(iVar2.b0);
                d a2 = ConstraintLayout.a();
                barrier2.g();
                hVar2.a(a2);
                constraintLayout.addView(barrier2, a2);
            }
            if (iVar2.f452a) {
                View oVar = new o(constraintLayout.getContext());
                oVar.setId(num.intValue());
                d a10 = ConstraintLayout.a();
                hVar2.a(a10);
                constraintLayout.addView(oVar, a10);
            }
        }
    }

    public final void b(ConstraintLayout constraintLayout) {
        m mVar = this;
        int childCount = constraintLayout.getChildCount();
        HashMap hashMap = mVar.f507c;
        hashMap.clear();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = constraintLayout.getChildAt(i10);
            d dVar = (d) childAt.getLayoutParams();
            int id2 = childAt.getId();
            if (mVar.f506b && id2 == -1) {
                throw new RuntimeException("All children of ConstraintLayout must have ids to use ConstraintSet");
            }
            if (!hashMap.containsKey(Integer.valueOf(id2))) {
                hashMap.put(Integer.valueOf(id2), new h());
            }
            h hVar = (h) hashMap.get(Integer.valueOf(id2));
            HashMap hashMap2 = new HashMap();
            Class<?> cls = childAt.getClass();
            HashMap hashMap3 = mVar.f505a;
            for (String str : hashMap3.keySet()) {
                a aVar = (a) hashMap3.get(str);
                try {
                    if (str.equals("BackgroundColor")) {
                        hashMap2.put(str, new a(aVar, Integer.valueOf(((ColorDrawable) childAt.getBackground()).getColor())));
                    } else {
                        hashMap2.put(str, new a(aVar, cls.getMethod("getMap" + str, null).invoke(childAt, null)));
                    }
                } catch (IllegalAccessException e10) {
                    e10.printStackTrace();
                } catch (NoSuchMethodException e11) {
                    e11.printStackTrace();
                } catch (InvocationTargetException e12) {
                    e12.printStackTrace();
                }
            }
            hVar.f424f = hashMap2;
            k kVar = hVar.f420b;
            i iVar = hVar.f422d;
            l lVar = hVar.f423e;
            hVar.f419a = id2;
            iVar.f462g = dVar.f376d;
            iVar.f464h = dVar.f378e;
            iVar.f466i = dVar.f380f;
            iVar.f468j = dVar.f382g;
            iVar.f469k = dVar.f384h;
            iVar.f470l = dVar.f386i;
            iVar.m = dVar.f388j;
            iVar.n = dVar.f390k;
            iVar.f471o = dVar.f392l;
            iVar.f472p = dVar.f394p;
            iVar.f473q = dVar.f395q;
            iVar.f474r = dVar.f396r;
            iVar.f475s = dVar.f397s;
            iVar.f476t = dVar.f403z;
            iVar.u = dVar.f346A;
            iVar.f477v = dVar.f347B;
            iVar.f478w = dVar.m;
            iVar.f479x = dVar.n;
            iVar.f480y = dVar.f393o;
            iVar.f481z = dVar.f361P;
            iVar.f426A = dVar.f362Q;
            iVar.f427B = dVar.f363R;
            iVar.f460f = dVar.f375c;
            iVar.f456d = dVar.f372a;
            iVar.f458e = dVar.f374b;
            iVar.f454b = ((ViewGroup.MarginLayoutParams) dVar).width;
            iVar.f455c = ((ViewGroup.MarginLayoutParams) dVar).height;
            iVar.f428C = ((ViewGroup.MarginLayoutParams) dVar).leftMargin;
            iVar.f429D = ((ViewGroup.MarginLayoutParams) dVar).rightMargin;
            iVar.f430E = ((ViewGroup.MarginLayoutParams) dVar).topMargin;
            iVar.f431F = ((ViewGroup.MarginLayoutParams) dVar).bottomMargin;
            iVar.f440O = dVar.f350E;
            iVar.f441P = dVar.f349D;
            iVar.f443R = dVar.f352G;
            iVar.f442Q = dVar.f351F;
            iVar.f463g0 = dVar.f364S;
            iVar.f465h0 = dVar.f365T;
            iVar.f444S = dVar.f353H;
            iVar.f445T = dVar.f354I;
            iVar.f446U = dVar.f357L;
            iVar.f447V = dVar.f358M;
            iVar.f448W = dVar.f355J;
            iVar.f449X = dVar.f356K;
            iVar.f450Y = dVar.f359N;
            iVar.f451Z = dVar.f360O;
            iVar.f461f0 = dVar.f366U;
            iVar.f435J = dVar.u;
            iVar.f437L = dVar.f400w;
            iVar.f434I = dVar.f398t;
            iVar.f436K = dVar.f399v;
            iVar.f439N = dVar.f401x;
            iVar.f438M = dVar.f402y;
            iVar.f432G = dVar.getMarginEnd();
            iVar.f433H = dVar.getMarginStart();
            kVar.f487a = childAt.getVisibility();
            kVar.f489c = childAt.getAlpha();
            lVar.f491a = childAt.getRotation();
            lVar.f492b = childAt.getRotationX();
            lVar.f493c = childAt.getRotationY();
            lVar.f494d = childAt.getScaleX();
            lVar.f495e = childAt.getScaleY();
            float pivotX = childAt.getPivotX();
            float pivotY = childAt.getPivotY();
            if (pivotX != 0.0d || pivotY != 0.0d) {
                lVar.f496f = pivotX;
                lVar.f497g = pivotY;
            }
            lVar.f498h = childAt.getTranslationX();
            lVar.f499i = childAt.getTranslationY();
            lVar.f500j = childAt.getTranslationZ();
            if (lVar.f501k) {
                lVar.f502l = childAt.getElevation();
            }
            if (childAt instanceof Barrier) {
                Barrier barrier = (Barrier) childAt;
                iVar.f467i0 = barrier.f21115i.f58035g0;
                iVar.f457d0 = barrier.getReferencedIds();
                iVar.f453a0 = barrier.getType();
                iVar.b0 = barrier.getMargin();
            }
            i10++;
            mVar = this;
        }
    }

    public final void e(Context context, int i10) {
        XmlResourceParser xml = context.getResources().getXml(i10);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    h d7 = d(context, Xml.asAttributeSet(xml));
                    if (name.equalsIgnoreCase("Guideline")) {
                        d7.f422d.f452a = true;
                    }
                    this.f507c.put(Integer.valueOf(d7.f419a), d7);
                }
            }
        } catch (IOException e10) {
            e10.printStackTrace();
        } catch (XmlPullParserException e11) {
            e11.printStackTrace();
        }
    }
}
