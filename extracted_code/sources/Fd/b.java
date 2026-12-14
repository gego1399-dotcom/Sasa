package Fd;

import P4.y;
import android.os.Bundle;
import com.google.android.gms.measurement.AppMeasurement;
import hd.E;
import hd.F;
import hd.J;
import hd.S;
import hd.l0;
import nc.AbstractC4418u0;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final S f5137a;

    /* renamed from: b, reason: collision with root package name */
    public static final l0 f5138b;

    /* renamed from: c, reason: collision with root package name */
    public static final l0 f5139c;

    /* renamed from: d, reason: collision with root package name */
    public static final l0 f5140d;

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f5141e;

    /* renamed from: f, reason: collision with root package name */
    public static final l0 f5142f;

    static {
        int i10 = S.f46242c;
        Object[] objArr = new Object[15];
        objArr[0] = "_in";
        objArr[1] = "_xa";
        objArr[2] = "_xu";
        objArr[3] = "_aq";
        objArr[4] = "_aa";
        objArr[5] = "_ai";
        System.arraycopy(new String[]{"_ac", "campaign_details", "_ug", "_iapx", "_exp_set", "_exp_clear", "_exp_activate", "_exp_timeout", "_exp_expire"}, 0, objArr, 6, 9);
        f5137a = S.z(15, objArr);
        F f6 = J.f46228b;
        Object[] objArr2 = {"_e", "_f", "_iap", "_s", "_au", "_ui", "_cd"};
        y.o(7, objArr2);
        f5138b = J.y(7, objArr2);
        Object[] objArr3 = {"auto", "app", "am"};
        y.o(3, objArr3);
        f5139c = J.y(3, objArr3);
        f5140d = J.I("_r", "_dbg");
        E e10 = new E(4);
        e10.c(AbstractC4418u0.f52853h);
        e10.c(AbstractC4418u0.f52854i);
        f5141e = e10.g();
        f5142f = J.I("^_ltv_[A-Z]{3}$", "^_cc[1-5]{1}$");
    }

    public static boolean a(String str) {
        return !f5139c.contains(str);
    }

    public static boolean b(Bundle bundle, String str) {
        if (!f5138b.contains(str)) {
            if (bundle == null) {
                return true;
            }
            l0 l0Var = f5140d;
            int i10 = l0Var.f46304d;
            int i11 = 0;
            while (i11 < i10) {
                boolean containsKey = bundle.containsKey((String) l0Var.get(i11));
                i11++;
                if (containsKey) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean c(String str, String str2) {
        if ("_ce1".equals(str2) || "_ce2".equals(str2)) {
            if (str.equals(AppMeasurement.FCM_ORIGIN) || str.equals("frc")) {
                return true;
            }
        } else if ("_ln".equals(str2)) {
            if (str.equals(AppMeasurement.FCM_ORIGIN) || str.equals(AppMeasurement.FIAM_ORIGIN)) {
                return true;
            }
        } else if (!f5141e.contains(str2)) {
            l0 l0Var = f5142f;
            int i10 = l0Var.f46304d;
            int i11 = 0;
            while (i11 < i10) {
                boolean matches = str2.matches((String) l0Var.get(i11));
                i11++;
                if (matches) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean d(String str, String str2, Bundle bundle) {
        if (!"_cmp".equals(str2)) {
            return true;
        }
        if (a(str) && bundle != null) {
            l0 l0Var = f5140d;
            int i10 = l0Var.f46304d;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    int hashCode = str.hashCode();
                    if (hashCode != 101200) {
                        if (hashCode != 101230) {
                            if (hashCode == 3142703 && str.equals(AppMeasurement.FIAM_ORIGIN)) {
                                bundle.putString("_cis", "fiam_integration");
                                return true;
                            }
                        } else if (str.equals("fdl")) {
                            bundle.putString("_cis", "fdl_integration");
                            return true;
                        }
                    } else if (str.equals(AppMeasurement.FCM_ORIGIN)) {
                        bundle.putString("_cis", "fcm_integration");
                        return true;
                    }
                } else {
                    boolean containsKey = bundle.containsKey((String) l0Var.get(i11));
                    i11++;
                    if (containsKey) {
                        break;
                    }
                }
            }
        }
        return false;
    }
}
