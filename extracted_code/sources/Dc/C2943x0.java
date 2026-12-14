package dc;

import com.google.android.recaptcha.internal.I7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: dc.x0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2943x0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public I7 f42291a = null;

    /* renamed from: b, reason: collision with root package name */
    public final String f42292b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f42293c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f42294d;

    public C2943x0(String str, ArrayList arrayList, ArrayList arrayList2) {
        this.f42292b = str;
        this.f42293c = arrayList;
        this.f42294d = arrayList2;
    }

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        o1 o1Var = o1.f42197h;
        ArrayList arrayList = this.f42293c;
        try {
            I7 i73 = this.f42291a;
            i73.getClass();
            I7 i74 = new I7(i73);
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (j1VarArr.length > i10) {
                    i74.O((String) arrayList.get(i10), j1VarArr[i10]);
                } else {
                    i74.O((String) arrayList.get(i10), o1Var);
                }
            }
            i74.O("arguments", new p1(Arrays.asList(j1VarArr)));
            Iterator it = this.f42294d.iterator();
            while (it.hasNext()) {
                j1 g8 = AbstractC2931r0.g(i74, (r1) it.next());
                if ((g8 instanceof o1) && ((o1) g8).f42199c) {
                    return ((o1) g8).f42200d;
                }
            }
            return o1Var;
        } catch (RuntimeException e10) {
            String message = e10.getMessage();
            String str = this.f42292b;
            StringBuilder sb2 = new StringBuilder(Rh.C.f(Rh.C.f(33, str), message));
            sb2.append("Internal error - Function call: ");
            sb2.append(str);
            sb2.append("\n");
            sb2.append(message);
            AbstractC2931r0.t(sb2.toString());
            return o1Var;
        }
    }

    public final String toString() {
        String obj = this.f42293c.toString();
        String obj2 = this.f42294d.toString();
        String str = this.f42292b;
        StringBuilder sb2 = new StringBuilder(Rh.C.f(Rh.C.f(Rh.C.f(26, str), obj), obj2));
        sb2.append(str);
        sb2.append("\n\tparams: ");
        sb2.append(obj);
        sb2.append("\n\t: statements: ");
        sb2.append(obj2);
        return sb2.toString();
    }
}
