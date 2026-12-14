package Re;

import Rh.C;
import ak.InterfaceC1184c;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.k0;
import androidx.recyclerview.widget.RecyclerView;
import ci.C1628i;
import d1.M;
import g0.AbstractC3328c;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.o;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class j {
    public static int[] _values() {
        return AbstractC3328c.e(3);
    }

    public static final boolean a(int i10, InterfaceC1184c interfaceC1184c) {
        return (interfaceC1184c.l() != 2) == (i10 == 1);
    }

    public static final void b(int i10, View view, ViewGroup container) {
        Intrinsics.d(view, "view");
        Intrinsics.d(container, "container");
        int d7 = AbstractC3328c.d(i10);
        if (d7 == 0) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                if (k0.L(2)) {
                    view.toString();
                    viewGroup.toString();
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (d7 == 1) {
            if (k0.L(2)) {
                view.toString();
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (k0.L(2)) {
                    view.toString();
                    container.toString();
                }
                container.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (d7 == 2) {
            if (k0.L(2)) {
                view.toString();
            }
            view.setVisibility(8);
        } else {
            if (d7 != 3) {
                return;
            }
            if (k0.L(2)) {
                view.toString();
            }
            view.setVisibility(4);
        }
    }

    public static int c(String str) {
        String str2;
        for (int i10 : AbstractC3328c.e(2)) {
            if (i10 == 1) {
                str2 = "Brightness.light";
            } else {
                if (i10 != 2) {
                    throw null;
                }
                str2 = "Brightness.dark";
            }
            if (str2.equals(str)) {
                return i10;
            }
        }
        throw new NoSuchFieldException(C.p("No such Brightness: ", str));
    }

    public static int d(String str) {
        for (int i10 : AbstractC3328c.e(8)) {
            String str2 = null;
            switch (i10) {
                case 1:
                    break;
                case 2:
                    str2 = "HapticFeedbackType.lightImpact";
                    break;
                case 3:
                    str2 = "HapticFeedbackType.mediumImpact";
                    break;
                case 4:
                    str2 = "HapticFeedbackType.heavyImpact";
                    break;
                case 5:
                    str2 = "HapticFeedbackType.selectionClick";
                    break;
                case 6:
                    str2 = "HapticFeedbackType.successNotification";
                    break;
                case 7:
                    str2 = "HapticFeedbackType.warningNotification";
                    break;
                case 8:
                    str2 = "HapticFeedbackType.errorNotification";
                    break;
                default:
                    throw null;
            }
            if ((str2 == null && str == null) || (str2 != null && str2.equals(str))) {
                return i10;
            }
        }
        throw new NoSuchFieldException(C.p("No such HapticFeedbackType: ", str));
    }

    public static int e(String str) {
        String str2;
        for (int i10 : AbstractC3328c.e(3)) {
            if (i10 == 1) {
                str2 = "SystemSoundType.click";
            } else if (i10 == 2) {
                str2 = "SystemSoundType.tick";
            } else {
                if (i10 != 3) {
                    throw null;
                }
                str2 = "SystemSoundType.alert";
            }
            if (str2.equals(str)) {
                return i10;
            }
        }
        throw new NoSuchFieldException(C.p("No such SoundType: ", str));
    }

    public static int f(String str) {
        String str2;
        for (int i10 : AbstractC3328c.e(4)) {
            if (i10 == 1) {
                str2 = "SystemUiMode.leanBack";
            } else if (i10 == 2) {
                str2 = "SystemUiMode.immersive";
            } else if (i10 == 3) {
                str2 = "SystemUiMode.immersiveSticky";
            } else {
                if (i10 != 4) {
                    throw null;
                }
                str2 = "SystemUiMode.edgeToEdge";
            }
            if (str2.equals(str)) {
                return i10;
            }
        }
        throw new NoSuchFieldException(C.p("No such SystemUiMode: ", str));
    }

    public static final boolean g(int i10) {
        return i10 == 6 || i10 == 4;
    }

    public static /* synthetic */ boolean h(int i10) {
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return false;
        }
        if (i10 == 4 || i10 == 5) {
            return true;
        }
        throw null;
    }

    public static int i(double d7, int i10, int i11) {
        return (android.support.v4.media.session.a.p(Double.valueOf(d7)) + i10) * i11;
    }

    public static int j(int i10, int i11, int i12) {
        int i13 = (i10 * i11) + i12;
        return i13 * i13;
    }

    public static int k(int i10, int i11, int i12, int i13, int i14) {
        int i15 = (i10 * i11) + i12;
        return (i15 * i15 * i13) + i14;
    }

    public static int l(int i10, int i11, M m) {
        return (m.hashCode() + i10) * i11;
    }

    public static Integer m(HashMap hashMap, Integer num, String str, int i10, String str2) {
        hashMap.put(num, str);
        Integer valueOf = Integer.valueOf(i10);
        hashMap.put(valueOf, str2);
        return valueOf;
    }

    public static Object n(Bundle bundle, String str, String str2, String str3, String str4) {
        Intrinsics.d(bundle, str);
        Intrinsics.d(str2, str3);
        return bundle.get(str4);
    }

    public static String o(RecyclerView recyclerView, StringBuilder sb2) {
        sb2.append(recyclerView.A());
        return sb2.toString();
    }

    public static String p(String str, String str2, String str3, String str4) {
        return (str + str2 + str3 + str4).toString();
    }

    public static String q(String str, String str2, String str3, Throwable th2) {
        return str + th2 + str2 + str3;
    }

    public static Set r(String str) {
        return o.i(new am.i(str));
    }

    public static void s(C1628i c1628i) {
        Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(c1628i)));
    }

    public static /* synthetic */ void t(List list) {
        if (list != null) {
            throw new ClassCastException();
        }
    }

    public static /* synthetic */ String u(int i10) {
        if (i10 == 1) {
            return "DETACHED";
        }
        if (i10 == 2) {
            return "RESUMED";
        }
        if (i10 == 3) {
            return "INACTIVE";
        }
        if (i10 == 4) {
            return "HIDDEN";
        }
        if (i10 == 5) {
            return "PAUSED";
        }
        throw null;
    }

    public static /* synthetic */ String v(int i10) {
        if (i10 == 1) {
            return "REMOVED";
        }
        if (i10 == 2) {
            return "VISIBLE";
        }
        if (i10 == 3) {
            return "GONE";
        }
        if (i10 == 4) {
            return "INVISIBLE";
        }
        throw null;
    }

    public static /* synthetic */ String w(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "null" : "UNSPECIFIED" : "FROM_DEFAULT_COUNTRY" : "FROM_NUMBER_WITHOUT_PLUS_SIGN" : "FROM_NUMBER_WITH_IDD" : "FROM_NUMBER_WITH_PLUS_SIGN";
    }

    public static /* synthetic */ String x(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "SYNTHESIZED" : "DELEGATION" : "FAKE_OVERRIDE" : "DECLARATION";
    }

    public static /* synthetic */ String y(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? "null" : "REMOVING" : "ADDING" : "NONE";
    }

    public static /* synthetic */ String z(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "null" : "INVISIBLE" : "GONE" : "VISIBLE" : "REMOVED";
    }
}
