package y5;

import A5.e;
import E1.AbstractC0262b;
import F1.b;
import Rh.p;
import Sh.r;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: y5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5323a implements r {

    /* renamed from: d, reason: collision with root package name */
    public static C5323a f58355d;

    /* renamed from: a, reason: collision with root package name */
    public Activity f58356a;

    /* renamed from: b, reason: collision with root package name */
    public p f58357b;

    /* renamed from: c, reason: collision with root package name */
    public p f58358c;

    public static int b(Context context) {
        Iterator it = c(context).iterator();
        while (it.hasNext()) {
            if (b.c(context, (String) it.next()) == 0) {
                if (Build.VERSION.SDK_INT < 29) {
                    return 4;
                }
                return (e.f(context, "android.permission.ACCESS_BACKGROUND_LOCATION") && b.c(context, "android.permission.ACCESS_BACKGROUND_LOCATION") == 0) ? 4 : 3;
            }
        }
        return 1;
    }

    public static ArrayList c(Context context) {
        boolean f6 = e.f(context, "android.permission.ACCESS_FINE_LOCATION");
        boolean f10 = e.f(context, "android.permission.ACCESS_COARSE_LOCATION");
        if (!f6 && !f10) {
            throw new w5.b();
        }
        ArrayList arrayList = new ArrayList();
        if (f6) {
            arrayList.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (f10) {
            arrayList.add("android.permission.ACCESS_COARSE_LOCATION");
        }
        return arrayList;
    }

    @Override // Sh.r
    public final boolean a(int i10, String[] strArr, int[] iArr) {
        int indexOf;
        if (i10 == 109) {
            Activity activity = this.f58356a;
            if (activity == null) {
                Log.e("Geolocator", "Trying to process permission result without an valid Activity instance");
                p pVar = this.f58357b;
                if (pVar != null) {
                    pVar.onError(1);
                    return false;
                }
            } else {
                int i11 = 4;
                try {
                    ArrayList c2 = c(activity);
                    if (iArr.length != 0) {
                        Iterator it = c2.iterator();
                        char c4 = 65535;
                        boolean z5 = false;
                        boolean z6 = false;
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            int indexOf2 = Arrays.asList(strArr).indexOf(str);
                            if (indexOf2 >= 0) {
                                z5 = true;
                            }
                            if (iArr[indexOf2] == 0) {
                                c4 = 0;
                            }
                            if (AbstractC0262b.l(this.f58356a, str)) {
                                z6 = true;
                            }
                        }
                        if (!z5) {
                            Log.w("Geolocator", "Location permissions not part of permissions send to onRequestPermissionsResult method.");
                            return false;
                        }
                        if (c4 != 0) {
                            i11 = !z6 ? 2 : 1;
                        } else if (Build.VERSION.SDK_INT >= 29 && ((indexOf = Arrays.asList(strArr).indexOf("android.permission.ACCESS_BACKGROUND_LOCATION")) < 0 || iArr[indexOf] != 0)) {
                            i11 = 3;
                        }
                        p pVar2 = this.f58358c;
                        if (pVar2 != null) {
                            pVar2.b(i11);
                        }
                        return true;
                    }
                } catch (w5.b unused) {
                    p pVar3 = this.f58357b;
                    if (pVar3 != null) {
                        pVar3.onError(4);
                    }
                }
            }
        }
        return false;
    }

    public final void d(Activity activity, p pVar, p pVar2) {
        if (activity == null) {
            pVar2.onError(1);
            return;
        }
        int i10 = Build.VERSION.SDK_INT;
        ArrayList c2 = c(activity);
        if (i10 >= 29 && e.f(activity, "android.permission.ACCESS_BACKGROUND_LOCATION") && b(activity) == 3) {
            c2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
        }
        this.f58357b = pVar2;
        this.f58358c = pVar;
        this.f58356a = activity;
        AbstractC0262b.k(activity, (String[]) c2.toArray(new String[0]), 109);
    }
}
