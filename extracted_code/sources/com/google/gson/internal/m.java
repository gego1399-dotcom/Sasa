package com.google.gson.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;

/* loaded from: classes.dex */
public final class m implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public m f33299a;

    /* renamed from: b, reason: collision with root package name */
    public m f33300b;

    /* renamed from: c, reason: collision with root package name */
    public m f33301c;

    /* renamed from: d, reason: collision with root package name */
    public m f33302d;

    /* renamed from: e, reason: collision with root package name */
    public m f33303e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f33304f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f33305g;

    /* renamed from: h, reason: collision with root package name */
    public Object f33306h;

    /* renamed from: i, reason: collision with root package name */
    public int f33307i;

    public m(boolean z5) {
        this.f33304f = null;
        this.f33305g = z5;
        this.f33303e = this;
        this.f33302d = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f33304f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.f33306h;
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
        return this.f33304f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f33306h;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f33304f;
        int hashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f33306h;
        return (obj2 != null ? obj2.hashCode() : 0) ^ hashCode;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj == null && !this.f33305g) {
            throw new NullPointerException("value == null");
        }
        Object obj2 = this.f33306h;
        this.f33306h = obj;
        return obj2;
    }

    public final String toString() {
        return this.f33304f + ContainerUtils.KEY_VALUE_DELIMITER + this.f33306h;
    }

    public m(boolean z5, m mVar, Object obj, m mVar2, m mVar3) {
        this.f33299a = mVar;
        this.f33304f = obj;
        this.f33305g = z5;
        this.f33307i = 1;
        this.f33302d = mVar2;
        this.f33303e = mVar3;
        mVar3.f33302d = this;
        mVar2.f33303e = this;
    }
}
