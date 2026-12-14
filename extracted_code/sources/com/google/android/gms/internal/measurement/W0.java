package com.google.android.gms.internal.measurement;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* loaded from: classes3.dex */
public final class W0 implements Map.Entry, Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final Comparable f30036a;

    /* renamed from: b, reason: collision with root package name */
    public Object f30037b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ V0 f30038c;

    public W0(V0 v02, Comparable comparable, Object obj) {
        this.f30038c = v02;
        this.f30036a = comparable;
        this.f30037b = obj;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f30036a.compareTo(((W0) obj).f30036a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f30036a;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f30037b;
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
    public final /* synthetic */ Object getKey() {
        return this.f30036a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f30037b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f30036a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f30037b;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f30038c.f();
        Object obj2 = this.f30037b;
        this.f30037b = obj;
        return obj2;
    }

    public final String toString() {
        String valueOf = String.valueOf(this.f30036a);
        String valueOf2 = String.valueOf(this.f30037b);
        return Rh.C.u(new StringBuilder(valueOf.length() + 1 + valueOf2.length()), valueOf, ContainerUtils.KEY_VALUE_DELIMITER, valueOf2);
    }
}
