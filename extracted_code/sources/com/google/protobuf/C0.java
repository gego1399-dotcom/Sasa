package com.google.protobuf;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* loaded from: classes3.dex */
public final class C0 implements Map.Entry, Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final Comparable f33368a;

    /* renamed from: b, reason: collision with root package name */
    public Object f33369b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ A0 f33370c;

    public C0(A0 a02, Comparable comparable, Object obj) {
        this.f33370c = a02;
        this.f33368a = comparable;
        this.f33369b = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f33368a.compareTo(((C0) obj).f33368a);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.f33368a;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.f33369b;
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
        return this.f33368a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f33369b;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f33368a;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f33369b;
        return (obj != null ? obj.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f33370c.b();
        Object obj2 = this.f33369b;
        this.f33369b = obj;
        return obj2;
    }

    public final String toString() {
        return this.f33368a + ContainerUtils.KEY_VALUE_DELIMITER + this.f33369b;
    }
}
