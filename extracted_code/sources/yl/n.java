package yl;

import D.J;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.descriptors.SerialDescriptor;
import wl.C5176z;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final C5176z f58621a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f58622b;

    public n(SerialDescriptor descriptor) {
        Intrinsics.d(descriptor, "descriptor");
        this.f58621a = new C5176z(descriptor, new J(this));
    }
}
