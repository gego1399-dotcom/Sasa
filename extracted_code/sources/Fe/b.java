package Fe;

import java.util.Collections;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f5150a;

    /* renamed from: b, reason: collision with root package name */
    public final c f5151b;

    public b(Set set, c cVar) {
        this.f5150a = b(set);
        this.f5151b = cVar;
    }

    public static String b(Set set) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            sb2.append(aVar.f5148a);
            sb2.append('/');
            sb2.append(aVar.f5149b);
            if (it.hasNext()) {
                sb2.append(' ');
            }
        }
        return sb2.toString();
    }

    public final String a() {
        Set unmodifiableSet;
        Set unmodifiableSet2;
        String str = this.f5150a;
        c cVar = this.f5151b;
        synchronized (cVar.f5153a) {
            unmodifiableSet = Collections.unmodifiableSet(cVar.f5153a);
        }
        if (unmodifiableSet.isEmpty()) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(' ');
        synchronized (cVar.f5153a) {
            unmodifiableSet2 = Collections.unmodifiableSet(cVar.f5153a);
        }
        sb2.append(b(unmodifiableSet2));
        return sb2.toString();
    }
}
