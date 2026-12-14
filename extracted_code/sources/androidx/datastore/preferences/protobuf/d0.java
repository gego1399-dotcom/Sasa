package androidx.datastore.preferences.protobuf;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* loaded from: classes3.dex */
public final class d0 implements Map.Entry, Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final Comparable f21265a;

    /* renamed from: b, reason: collision with root package name */
    public Object f21266b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ c0 f21267c;

    public d0(c0 c0Var, Map.Entry entry) {
        this(c0Var, (Comparable) entry.getKey(), entry.getValue());
    }

    public final Comparable a() {
        return this.f21265a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f21265a.compareTo(((d0) obj).f21265a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f21265a;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f21266b;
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
        return this.f21265a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f21266b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f21265a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f21266b;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f21267c.b();
        Object obj2 = this.f21266b;
        this.f21266b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f21265a + ContainerUtils.KEY_VALUE_DELIMITER + this.f21266b;
    }

    public d0(c0 c0Var, Comparable comparable, Object obj) {
        this.f21267c = c0Var;
        this.f21265a = comparable;
        this.f21266b = obj;
    }
}
