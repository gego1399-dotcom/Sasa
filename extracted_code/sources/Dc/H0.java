package dc;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;

/* loaded from: classes3.dex */
public final class H0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41926a;

    /* renamed from: b, reason: collision with root package name */
    public final C2906e0 f41927b;

    public H0(Context context, C2906e0 c2906e0) {
        this.f41926a = 1;
        this.f41927b = c2906e0;
    }

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        j1 j1Var;
        switch (this.f41926a) {
            case 0:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 0);
                ((C2894M) this.f41927b.f42074b.f22497k).f41965f = false;
                return o1.f42197h;
            case 1:
                Preconditions.checkArgument(true);
                if (j1VarArr.length != 0) {
                    j1 j1Var2 = j1VarArr[0];
                    o1 o1Var = o1.f42197h;
                    if (j1Var2 != o1Var) {
                        Object obj = ((C2894M) this.f41927b.f42074b.f22497k).a().get("_ldl");
                        if (obj == null) {
                            return new s1("");
                        }
                        j1 Q7 = AbstractC2931r0.Q(obj);
                        if (!(Q7 instanceof s1)) {
                            return new s1("");
                        }
                        String str = ((s1) Q7).f42259b;
                        if (!Z.a(str, "conv").equals(AbstractC2931r0.D(j1VarArr[0]))) {
                            return new s1("");
                        }
                        String str2 = null;
                        if (j1VarArr.length > 1 && (j1Var = j1VarArr[1]) != o1Var) {
                            str2 = AbstractC2931r0.D(j1Var);
                        }
                        String a2 = Z.a(str, str2);
                        return a2 != null ? new s1(a2) : new s1("");
                    }
                }
                return new s1("");
            case 2:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length == 0);
                return AbstractC2931r0.Q(((C2894M) this.f41927b.f42074b.f22497k).f41960a);
            default:
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length > 0);
                Object obj2 = ((C2894M) this.f41927b.f42074b.f22497k).a().get(AbstractC2931r0.D(j1VarArr[0]));
                Object obj3 = obj2;
                if (obj2 == null) {
                    obj3 = obj2;
                    if (j1VarArr.length > 1) {
                        obj3 = j1VarArr[1];
                    }
                }
                return AbstractC2931r0.Q(obj3);
        }
    }

    public /* synthetic */ H0(C2906e0 c2906e0, int i10) {
        this.f41926a = i10;
        this.f41927b = c2906e0;
    }
}
