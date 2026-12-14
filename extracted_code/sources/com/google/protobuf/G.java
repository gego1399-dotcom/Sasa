package com.google.protobuf;

/* loaded from: classes3.dex */
public final class G implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final int f33379a;

    /* renamed from: b, reason: collision with root package name */
    public final V0 f33380b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f33381c;

    public G(O o3, int i10, V0 v02, boolean z5, boolean z6) {
        this.f33379a = i10;
        this.f33380b = v02;
        this.f33381c = z5;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f33379a - ((G) obj).f33379a;
    }
}
