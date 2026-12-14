package dc;

import android.net.Uri;
import android.os.RemoteException;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes3.dex */
public final class F0 extends AbstractC2947z0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41909a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f41910b;

    public /* synthetic */ F0(int i10, Object obj) {
        this.f41909a = i10;
        this.f41910b = obj;
    }

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        String str;
        j1 j1Var;
        switch (this.f41909a) {
            case 0:
                Preconditions.checkNotNull(j1VarArr);
                Preconditions.checkArgument(j1VarArr.length > 0);
                Preconditions.checkArgument(j1VarArr[0] instanceof s1);
                String str2 = ((s1) j1VarArr[0]).f42259b;
                HashMap hashMap = new HashMap();
                if (j1VarArr.length >= 2 && (j1Var = j1VarArr[1]) != o1.f42197h) {
                    Preconditions.checkArgument(j1Var instanceof q1);
                    for (Map.Entry entry : ((q1) j1VarArr[1]).f42138a.entrySet()) {
                        Preconditions.checkState(!(entry.getValue() instanceof r1));
                        Preconditions.checkState(!AbstractC2931r0.O((j1) entry.getValue()));
                        hashMap.put((String) entry.getKey(), ((j1) entry.getValue()).a());
                    }
                }
                C2906e0 c2906e0 = (C2906e0) this.f41910b;
                switch (c2906e0.f42073a) {
                    case 1:
                        try {
                            ((sc.h) c2906e0.f42074b.f22491e).r0(str2, hashMap);
                        } catch (RemoteException e10) {
                            String valueOf = String.valueOf(e10.getMessage());
                            AbstractC2931r0.t(valueOf.length() != 0 ? "Error calling customEvaluator proxy:".concat(valueOf) : new String("Error calling customEvaluator proxy:"));
                        }
                        str = null;
                        break;
                    default:
                        try {
                            str = ((sc.h) c2906e0.f42074b.f22491e).p(str2, hashMap);
                            break;
                        } catch (RemoteException e11) {
                            String valueOf2 = String.valueOf(e11.getMessage());
                            AbstractC2931r0.t(valueOf2.length() != 0 ? "Error calling customEvaluator proxy:".concat(valueOf2) : new String("Error calling customEvaluator proxy:"));
                            break;
                        }
                }
                return AbstractC2931r0.Q(str);
            default:
                P p10 = (P) this.f41910b;
                boolean z5 = true;
                Preconditions.checkArgument(true);
                Preconditions.checkArgument(j1VarArr.length > 0);
                j1 j1Var2 = j1VarArr[0];
                Preconditions.checkArgument(!(j1Var2 instanceof o1));
                int length = j1VarArr.length;
                o1 o1Var = o1.f42197h;
                j1 j1Var3 = length > 1 ? j1VarArr[1] : o1Var;
                Preconditions.checkArgument(j1Var3 == o1Var || (j1Var3 instanceof p1));
                j1 j1Var4 = j1VarArr.length > 2 ? j1VarArr[2] : o1Var;
                if (j1Var4 != o1Var && (j1Var4 instanceof o1)) {
                    z5 = false;
                }
                Preconditions.checkArgument(z5);
                Uri.Builder buildUpon = Uri.parse(AbstractC2931r0.D(j1Var2)).buildUpon();
                if (j1Var3 != o1Var) {
                    Iterator it = ((p1) j1Var3).f42209b.iterator();
                    while (it.hasNext()) {
                        j1 j1Var5 = (j1) it.next();
                        Preconditions.checkArgument(j1Var5 instanceof q1);
                        for (Map.Entry entry2 : ((q1) j1Var5).f42138a.entrySet()) {
                            buildUpon.appendQueryParameter(((String) entry2.getKey()).toString(), AbstractC2931r0.D(AbstractC2931r0.f(i72, (j1) entry2.getValue())));
                        }
                    }
                }
                String uri = buildUpon.build().toString();
                if (j1Var4 == o1Var) {
                    ((C2893L) p10).a(uri, null, null, null, null);
                    String valueOf3 = String.valueOf(uri);
                    if (valueOf3.length() != 0) {
                        "SendPixel: url = ".concat(valueOf3);
                    }
                    AbstractC2931r0.c(2);
                } else {
                    String D10 = AbstractC2931r0.D(j1Var4);
                    ((C2893L) p10).a(uri, null, D10, null, null);
                    AbstractC1704b.h(Rh.C.f(Rh.C.f(30, uri), D10), 2);
                }
                return o1Var;
        }
    }
}
