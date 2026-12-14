package V3;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Z {

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f16641b = new LinkedHashMap();

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f16642a = new LinkedHashMap();

    public final void a(Y navigator) {
        Intrinsics.d(navigator, "navigator");
        String name = com.bumptech.glide.d.A(navigator.getClass());
        Intrinsics.d(name, "name");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        LinkedHashMap linkedHashMap = this.f16642a;
        Y y6 = (Y) linkedHashMap.get(name);
        if (Intrinsics.areEqual(y6, navigator)) {
            return;
        }
        if (y6 != null && y6.f16640b) {
            throw new IllegalStateException(("Navigator " + navigator + " is replacing an already attached " + y6).toString());
        }
        if (!navigator.f16640b) {
            return;
        }
        throw new IllegalStateException(("Navigator " + navigator + " is already attached to another NavController").toString());
    }

    public final Y b(String name) {
        Intrinsics.d(name, "name");
        if (name.length() <= 0) {
            throw new IllegalArgumentException("navigator name cannot be an empty string");
        }
        Y y6 = (Y) this.f16642a.get(name);
        if (y6 != null) {
            return y6;
        }
        throw new IllegalStateException(A.B.m("Could not find Navigator with name \"", name, "\". You must call NavController.addNavigator() for each navigation type."));
    }
}
