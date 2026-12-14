package Ak;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* loaded from: classes4.dex */
public final class H implements Comparable, Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final Comparable f867a;

    /* renamed from: b, reason: collision with root package name */
    public Object f868b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f869c;

    public H(D d7, Comparable comparable, Object obj) {
        this.f869c = d7;
        this.f867a = comparable;
        this.f868b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f867a.compareTo(((H) obj).f867a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f867a;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f868b;
                    Object value = entry.getValue();
                    if (obj2 == null ? value == null : obj2.equals(value)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f867a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f868b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f867a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f868b;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f869c.b();
        Object obj2 = this.f868b;
        this.f868b = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f867a);
        String valueOf2 = String.valueOf(this.f868b);
        return Rh.C.u(new StringBuilder(valueOf2.length() + valueOf.length() + 1), valueOf, ContainerUtils.KEY_VALUE_DELIMITER, valueOf2);
    }
}
