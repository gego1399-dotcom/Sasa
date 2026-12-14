package s;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* renamed from: s.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4753d implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final Object f54703a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f54704b;

    /* renamed from: c, reason: collision with root package name */
    public C4753d f54705c;

    /* renamed from: d, reason: collision with root package name */
    public C4753d f54706d;

    public C4753d(Object obj, Object obj2) {
        this.f54703a = obj;
        this.f54704b = obj2;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4753d)) {
            return false;
        }
        C4753d c4753d = (C4753d) obj;
        return this.f54703a.equals(c4753d.f54703a) && this.f54704b.equals(c4753d.f54704b);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f54703a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f54704b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.f54703a.hashCode() ^ this.f54704b.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.f54703a + ContainerUtils.KEY_VALUE_DELIMITER + this.f54704b;
    }
}
