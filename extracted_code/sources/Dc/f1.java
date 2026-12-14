package dc;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f42093a;

    /* renamed from: b, reason: collision with root package name */
    public final h1 f42094b;

    public f1(HashMap hashMap, h1 h1Var) {
        this.f42093a = Collections.unmodifiableMap(hashMap);
        this.f42094b = h1Var;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f42093a);
        String valueOf2 = String.valueOf(this.f42094b);
        StringBuilder sb2 = new StringBuilder(valueOf2.length() + valueOf.length() + 32);
        sb2.append("Properties: ");
        sb2.append(valueOf);
        sb2.append(" pushAfterEvaluate: ");
        sb2.append(valueOf2);
        return sb2.toString();
    }
}
