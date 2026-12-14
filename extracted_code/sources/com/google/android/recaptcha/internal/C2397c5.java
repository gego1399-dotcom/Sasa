package com.google.android.recaptcha.internal;

import com.huawei.hms.framework.common.ContainerUtils;
import java.util.Map;
import java.util.Objects;

/* renamed from: com.google.android.recaptcha.internal.c5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2397c5 implements Map.Entry {

    /* renamed from: a, reason: collision with root package name */
    public final Object f32224a;

    /* renamed from: b, reason: collision with root package name */
    public int f32225b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C2415e5 f32226c;

    public C2397c5(C2415e5 c2415e5, int i10) {
        Objects.requireNonNull(c2415e5);
        this.f32226c = c2415e5;
        this.f32224a = c2415e5.a()[i10];
        this.f32225b = i10;
    }

    public final void a() {
        int i10 = this.f32225b;
        Object obj = this.f32224a;
        C2415e5 c2415e5 = this.f32226c;
        if (i10 != -1 && i10 < c2415e5.size()) {
            if (Objects.equals(obj, c2415e5.a()[this.f32225b])) {
                return;
            }
        }
        this.f32225b = c2415e5.h(obj);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            if (Objects.equals(getKey(), entry.getKey()) && Objects.equals(getValue(), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f32224a;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        C2415e5 c2415e5 = this.f32226c;
        Map d7 = c2415e5.d();
        if (d7 != null) {
            return d7.get(this.f32224a);
        }
        a();
        int i10 = this.f32225b;
        if (i10 == -1) {
            return null;
        }
        return c2415e5.b()[i10];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        Object value = getValue();
        return (key == null ? 0 : key.hashCode()) ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        C2415e5 c2415e5 = this.f32226c;
        Map d7 = c2415e5.d();
        Object obj2 = this.f32224a;
        if (d7 != null) {
            return d7.put(obj2, obj);
        }
        a();
        int i10 = this.f32225b;
        if (i10 == -1) {
            c2415e5.put(obj2, obj);
            return null;
        }
        Object obj3 = c2415e5.b()[i10];
        c2415e5.b()[this.f32225b] = obj;
        return obj3;
    }

    public final String toString() {
        String valueOf = String.valueOf(getKey());
        String valueOf2 = String.valueOf(getValue());
        return Rh.C.u(new StringBuilder(valueOf.length() + 1 + valueOf2.length()), valueOf, ContainerUtils.KEY_VALUE_DELIMITER, valueOf2);
    }
}
