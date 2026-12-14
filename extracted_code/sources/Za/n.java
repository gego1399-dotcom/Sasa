package za;

import java.io.ObjectStreamException;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class n implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f59128a;

    public n(HashMap proxyEvents) {
        Intrinsics.d(proxyEvents, "proxyEvents");
        this.f59128a = proxyEvents;
    }

    private final Object readResolve() throws ObjectStreamException {
        return new o(this.f59128a);
    }
}
