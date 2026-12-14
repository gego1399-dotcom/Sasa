package dc;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.recaptcha.internal.I7;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes3.dex */
public final class Q0 extends AbstractC2947z0 {

    /* renamed from: b, reason: collision with root package name */
    public static final HashSet f41982b = new HashSet(Arrays.asList("GET", "HEAD", "POST", "PUT"));

    /* renamed from: a, reason: collision with root package name */
    public final P f41983a;

    public Q0(C2893L c2893l) {
        this.f41983a = c2893l;
    }

    @Override // dc.AbstractC2947z0
    public final j1 b(I7 i72, j1... j1VarArr) {
        boolean z5 = true;
        Preconditions.checkArgument(true);
        Preconditions.checkArgument(j1VarArr.length == 1);
        Preconditions.checkArgument(j1VarArr[0] instanceof q1);
        j1 c2 = j1VarArr[0].c("url");
        Preconditions.checkArgument(c2 instanceof s1);
        String str = ((s1) c2).f42259b;
        j1 c4 = j1VarArr[0].c("method");
        o1 o1Var = o1.f42197h;
        if (c4 == o1Var) {
            c4 = new s1("GET");
        }
        Preconditions.checkArgument(c4 instanceof s1);
        String str2 = ((s1) c4).f42259b;
        Preconditions.checkArgument(f41982b.contains(str2));
        j1 c10 = j1VarArr[0].c("uniqueId");
        o1 o1Var2 = o1.f42196g;
        Preconditions.checkArgument(c10 == o1Var || c10 == o1Var2 || (c10 instanceof s1));
        String str3 = (c10 == o1Var || c10 == o1Var2) ? null : ((s1) c10).f42259b;
        j1 c11 = j1VarArr[0].c("headers");
        Preconditions.checkArgument(c11 == o1Var || (c11 instanceof q1));
        HashMap hashMap = new HashMap();
        if (c11 == o1Var) {
            hashMap = null;
        } else {
            for (Map.Entry entry : ((q1) c11).f42138a.entrySet()) {
                String str4 = (String) entry.getKey();
                j1 j1Var = (j1) entry.getValue();
                if (j1Var instanceof s1) {
                    hashMap.put(str4, ((s1) j1Var).f42259b);
                } else {
                    AbstractC2931r0.s("Ignore the non-string value of header key " + str4 + ".");
                }
            }
        }
        j1 c12 = j1VarArr[0].c("body");
        if (c12 != o1Var && !(c12 instanceof s1)) {
            z5 = false;
        }
        Preconditions.checkArgument(z5);
        String str5 = c12 != o1Var ? ((s1) c12).f42259b : null;
        if ((str2.equals("GET") || str2.equals("HEAD")) && str5 != null) {
            AbstractC2931r0.s("Body of " + str2 + " hit will be ignored: " + str5 + ".");
        }
        HashMap hashMap2 = hashMap;
        String str6 = str5;
        ((C2893L) this.f41983a).a(str, str2, str3, hashMap2, str6);
        String.format("QueueRequest:\n  url = %s,\n  method = %s,\n  uniqueId = %s,\n  headers = %s,\n  body = %s", str, str2, str3, hashMap2, str6);
        AbstractC2931r0.c(2);
        return o1Var;
    }
}
