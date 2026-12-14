package ge;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f45328a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public Object f45329b;

    public final String a(String str) {
        StringBuilder o3 = j0.f.o(str, "<value>: ");
        o3.append(this.f45329b);
        o3.append("\n");
        String sb2 = o3.toString();
        HashMap hashMap = this.f45328a;
        if (hashMap.isEmpty()) {
            return j0.f.i(sb2, str, "<empty>");
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            StringBuilder o10 = j0.f.o(sb2, str);
            o10.append(entry.getKey());
            o10.append(":\n");
            o10.append(((i) entry.getValue()).a(str + "\t"));
            o10.append("\n");
            sb2 = o10.toString();
        }
        return sb2;
    }
}
