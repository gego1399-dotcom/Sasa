package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.gms.internal.measurement.w, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2333w {

    /* renamed from: b, reason: collision with root package name */
    public static final C2303t f30473b = new C2303t(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C2333w f30474c;

    /* renamed from: a, reason: collision with root package name */
    public final C2323v f30475a;

    static {
        List list = Collections.EMPTY_LIST;
        f30474c = new C2333w(new C2323v());
    }

    public C2333w(C2323v c2323v) {
        this.f30475a = c2323v;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C2333w) && ((C2333w) obj).f30475a.equals(this.f30475a);
    }

    public final int hashCode() {
        return ~this.f30475a.hashCode();
    }

    public final String toString() {
        return this.f30475a.toString();
    }
}
