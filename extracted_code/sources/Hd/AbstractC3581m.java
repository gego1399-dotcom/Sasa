package hd;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* renamed from: hd.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3581m implements Map.Entry {
    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (Ol.l.w(getKey(), entry.getKey()) && Ol.l.w(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    public final String toString() {
        return getKey() + ContainerUtils.KEY_VALUE_DELIMITER + getValue();
    }
}
