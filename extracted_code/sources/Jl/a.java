package Jl;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f8603a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f8604b;

    /* renamed from: c, reason: collision with root package name */
    public c f8605c;

    /* renamed from: d, reason: collision with root package name */
    public long f8606d;

    public a(String name, boolean z5) {
        Intrinsics.d(name, "name");
        this.f8603a = name;
        this.f8604b = z5;
        this.f8606d = -1L;
    }

    public abstract long a();

    public final String toString() {
        return this.f8603a;
    }
}
