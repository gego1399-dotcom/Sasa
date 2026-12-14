package Ig;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* loaded from: classes4.dex */
public final class H implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public H f7967a;

    /* renamed from: b, reason: collision with root package name */
    public H f7968b;

    /* renamed from: c, reason: collision with root package name */
    public H f7969c;

    /* renamed from: d, reason: collision with root package name */
    public H f7970d;

    /* renamed from: e, reason: collision with root package name */
    public H f7971e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f7972f;

    /* renamed from: g, reason: collision with root package name */
    public final int f7973g;

    /* renamed from: h, reason: collision with root package name */
    public Object f7974h;

    /* renamed from: i, reason: collision with root package name */
    public int f7975i;

    public H() {
        this.f7972f = null;
        this.f7973g = -1;
        this.f7971e = this;
        this.f7970d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f7972f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f7974h;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f7972f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f7974h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f7972f;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f7974h;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.f7974h;
        this.f7974h = obj;
        return obj2;
    }

    public final String toString() {
        return this.f7972f + ContainerUtils.KEY_VALUE_DELIMITER + this.f7974h;
    }

    public H(H h6, Object obj, int i10, H h10, H h11) {
        this.f7967a = h6;
        this.f7972f = obj;
        this.f7973g = i10;
        this.f7975i = 1;
        this.f7970d = h10;
        this.f7971e = h11;
        h11.f7970d = this;
        h10.f7971e = this;
    }
}
