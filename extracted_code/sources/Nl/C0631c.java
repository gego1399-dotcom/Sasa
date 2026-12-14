package Nl;

import Vl.C1022m;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* renamed from: Nl.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0631c {

    /* renamed from: d, reason: collision with root package name */
    public static final C1022m f10877d;

    /* renamed from: e, reason: collision with root package name */
    public static final C1022m f10878e;

    /* renamed from: f, reason: collision with root package name */
    public static final C1022m f10879f;

    /* renamed from: g, reason: collision with root package name */
    public static final C1022m f10880g;

    /* renamed from: h, reason: collision with root package name */
    public static final C1022m f10881h;

    /* renamed from: i, reason: collision with root package name */
    public static final C1022m f10882i;

    /* renamed from: a, reason: collision with root package name */
    public final C1022m f10883a;

    /* renamed from: b, reason: collision with root package name */
    public final C1022m f10884b;

    /* renamed from: c, reason: collision with root package name */
    public final int f10885c;

    static {
        C1022m c1022m = C1022m.f17163d;
        f10877d = C5200d.f(":");
        f10878e = C5200d.f(":status");
        f10879f = C5200d.f(":method");
        f10880g = C5200d.f(":path");
        f10881h = C5200d.f(":scheme");
        f10882i = C5200d.f(":authority");
    }

    public C0631c(C1022m name, C1022m value) {
        Intrinsics.d(name, "name");
        Intrinsics.d(value, "value");
        this.f10883a = name;
        this.f10884b = value;
        this.f10885c = value.c() + name.c() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0631c)) {
            return false;
        }
        C0631c c0631c = (C0631c) obj;
        return Intrinsics.areEqual(this.f10883a, c0631c.f10883a) && Intrinsics.areEqual(this.f10884b, c0631c.f10884b);
    }

    public final int hashCode() {
        return this.f10884b.hashCode() + (this.f10883a.hashCode() * 31);
    }

    public final String toString() {
        return this.f10883a.s() + ": " + this.f10884b.s();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0631c(String name, String value) {
        this(C5200d.f(name), C5200d.f(value));
        Intrinsics.d(name, "name");
        Intrinsics.d(value, "value");
        C1022m c1022m = C1022m.f17163d;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0631c(C1022m name, String value) {
        this(name, C5200d.f(value));
        Intrinsics.d(name, "name");
        Intrinsics.d(value, "value");
        C1022m c1022m = C1022m.f17163d;
    }
}
