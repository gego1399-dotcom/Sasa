package dc;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.ArrayList;
import java.util.HashMap;

/* renamed from: dc.v0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2939v0 {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f42281a;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("_cn", new C2941w0("contains"));
        hashMap.put("_ew", new C2941w0("endsWith"));
        hashMap.put("_eq", new C2941w0("equals"));
        hashMap.put("_ge", new C2941w0("greaterEquals"));
        hashMap.put("_gt", new C2941w0("greaterThan"));
        hashMap.put("_le", new C2941w0("lessEquals"));
        hashMap.put("_lt", new C2941w0("lessThan"));
        hashMap.put("_re", new C2941w0(new String[]{"arg0", "arg1", "ignore_case"}));
        hashMap.put("_sw", new C2941w0("startsWith"));
        f42281a = hashMap;
    }

    public static r1 a(String str, HashMap hashMap) {
        HashMap hashMap2 = f42281a;
        if (!hashMap2.containsKey(str)) {
            throw new RuntimeException(AbstractC1704b.g("Fail to convert ", Rh.C.f(47, str), str, " to the internal representation"));
        }
        C2941w0 c2941w0 = (C2941w0) hashMap2.get(str);
        String[] strArr = c2941w0.f42285b;
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < strArr.length; i10++) {
            if (hashMap.containsKey(strArr[i10])) {
                arrayList.add((j1) hashMap.get(strArr[i10]));
            } else {
                arrayList.add(o1.f42197h);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new s1("gtmUtils"));
        r1 r1Var = new r1("15", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(r1Var);
        arrayList3.add(new s1("mobile"));
        r1 r1Var2 = new r1("17", arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(r1Var2);
        arrayList4.add(new s1(c2941w0.f42284a));
        arrayList4.add(new p1(arrayList));
        return new r1("2", arrayList4);
    }
}
