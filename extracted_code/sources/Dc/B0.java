package dc;

import android.os.Build;
import androidx.room.C1410o;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import mi.AbstractC4307q;

/* loaded from: classes3.dex */
public final class B0 implements InterfaceC2945y0 {

    /* renamed from: b, reason: collision with root package name */
    public static C1410o f41893b;

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41894a;

    public /* synthetic */ B0(int i10) {
        this.f41894a = i10;
    }

    @Override // dc.InterfaceC2945y0
    public final j1 a(I7 i72, j1... j1VarArr) {
        o1 h6;
        String language;
        switch (this.f41894a) {
            case 0:
                return new m1(Double.valueOf(AbstractC2931r0.D(j1VarArr[0]).compareTo(AbstractC2931r0.D(j1VarArr[1]))));
            case 1:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 2);
                j1 f6 = AbstractC2931r0.f(i72, j1VarArr[0]);
                return !AbstractC2931r0.r(f6) ? f6 : AbstractC2931r0.f(i72, j1VarArr[1]);
            case 2:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 2);
                j1 f10 = AbstractC2931r0.f(i72, j1VarArr[0]);
                return AbstractC2931r0.r(f10) ? f10 : AbstractC2931r0.f(i72, j1VarArr[1]);
            case 3:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 3);
                j1 f11 = AbstractC2931r0.r(AbstractC2931r0.f(i72, j1VarArr[0])) ? AbstractC2931r0.f(i72, j1VarArr[1]) : AbstractC2931r0.f(i72, j1VarArr[2]);
                if (!(f11 instanceof o1) || f11 == o1.f42197h || f11 == o1.f42196g) {
                    return f11;
                }
                throw new IllegalArgumentException("Illegal InternalType passed to Ternary.");
            case 4:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return o1.f42194e;
            case 5:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return o1.f42195f;
            case 6:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 1);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                j1 R5 = i72.R(((s1) j1VarArr[0]).f42259b);
                if (R5 instanceof r1) {
                    throw new IllegalStateException("Illegal Statement type encountered in Get.");
                }
                if (!(R5 instanceof o1) || R5 == o1.f42197h || R5 == o1.f42196g) {
                    return R5;
                }
                throw new IllegalStateException("Illegal InternalType encountered in Get.");
            case 7:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 1);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                C1410o c1410o = f41893b;
                String str = ((s1) j1VarArr[0]).f42259b;
                HashSet hashSet = (HashSet) c1410o.f22495i;
                if (!hashSet.contains(str)) {
                    c1410o.f22488b = 0;
                    return c1410o.i(str);
                }
                String obj = hashSet.toString();
                StringBuilder sb2 = new StringBuilder(Rh.C.f(Rh.C.f(77, str), obj));
                sb2.append("Macro cycle detected.  Current macro reference: ");
                sb2.append(str);
                sb2.append(". Previous macro references: ");
                sb2.append(obj);
                throw new IllegalStateException(sb2.toString());
            case 8:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return o1.f42196g;
            case 9:
                Preconditions.checkArgument(j1VarArr != null);
                ArrayList arrayList = new ArrayList(j1VarArr.length);
                for (j1 j1Var : j1VarArr) {
                    arrayList.add(j1Var);
                }
                return new p1(arrayList);
            case 10:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return o1.f42197h;
            case 11:
                int i10 = 0;
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length > 0);
                int length = j1VarArr.length;
                while (true) {
                    o1 o1Var = o1.f42197h;
                    if (i10 >= length) {
                        return o1Var;
                    }
                    j1 j1Var2 = j1VarArr[i10];
                    Preconditions.checkNotNull(j1Var2);
                    Preconditions.checkArgument(j1Var2 instanceof s1);
                    i72.O(((s1) j1Var2).f42259b, o1Var);
                    i10++;
                }
            case 12:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 4);
                j1 f12 = AbstractC2931r0.f(i72, j1VarArr[3]);
                Preconditions.checkArgument(f12 instanceof p1);
                ArrayList arrayList2 = ((p1) f12).f42209b;
                j1 j1Var3 = j1VarArr[2];
                Preconditions.checkArgument(j1Var3 instanceof l1);
                boolean booleanValue = ((l1) j1Var3).f42160b.booleanValue();
                o1 o1Var2 = o1.f42194e;
                if (booleanValue) {
                    o1 h10 = AbstractC2931r0.h(i72, arrayList2);
                    if (h10 != o1Var2) {
                        if (h10.f42199c) {
                            return h10;
                        }
                    }
                    return o1.f42197h;
                }
                while (AbstractC2931r0.r(AbstractC2931r0.f(i72, j1VarArr[0])) && (h6 = AbstractC2931r0.h(i72, arrayList2)) != o1Var2) {
                    if (h6.f42199c) {
                        return h6;
                    }
                    AbstractC2931r0.f(i72, j1VarArr[1]);
                }
                return o1.f42197h;
            case 13:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return i72.C("gtm.globals.eventName") ? i72.R("gtm.globals.eventName") : o1.f42196g;
            case 14:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return new s1("5.06");
            case 15:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                Locale locale = Locale.getDefault();
                if (locale != null && (language = locale.getLanguage()) != null) {
                    return new s1(language.toLowerCase());
                }
                return new s1("");
            case 16:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return new s1(Locale.getDefault().getCountry());
            case 17:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return new s1(Build.VERSION.RELEASE);
            case 18:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return new s1("Android");
            case 19:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return new s1(AbstractC4307q.e(16, Build.VERSION.SDK_INT, "5.06-"));
            default:
                Preconditions.checkArgument(j1VarArr != null);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return new m1(Double.valueOf(Build.VERSION.SDK_INT));
        }
    }
}
