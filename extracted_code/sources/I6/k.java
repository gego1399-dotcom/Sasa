package I6;

import android.text.TextUtils;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public final class k implements h {

    /* renamed from: b, reason: collision with root package name */
    public final Map f7541b;

    /* renamed from: c, reason: collision with root package name */
    public volatile Map f7542c;

    public k(Map map) {
        this.f7541b = Collections.unmodifiableMap(map);
    }

    @Override // I6.h
    public final Map a() {
        if (this.f7542c == null) {
            synchronized (this) {
                try {
                    if (this.f7542c == null) {
                        this.f7542c = Collections.unmodifiableMap(b());
                    }
                } finally {
                }
            }
        }
        return this.f7542c;
    }

    public final HashMap b() {
        HashMap hashMap = new HashMap();
        for (Map.Entry entry : this.f7541b.entrySet()) {
            List list = (List) entry.getValue();
            StringBuilder sb2 = new StringBuilder();
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                String str = ((j) list.get(i10)).f7540a;
                if (!TextUtils.isEmpty(str)) {
                    sb2.append(str);
                    if (i10 != list.size() - 1) {
                        sb2.append(',');
                    }
                }
            }
            String sb3 = sb2.toString();
            if (!TextUtils.isEmpty(sb3)) {
                hashMap.put(entry.getKey(), sb3);
            }
        }
        return hashMap;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f7541b.equals(((k) obj).f7541b);
        }
        return false;
    }

    public final int hashCode() {
        return this.f7541b.hashCode();
    }

    public final String toString() {
        return "LazyHeaders{headers=" + this.f7541b + '}';
    }
}
