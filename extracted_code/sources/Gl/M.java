package Gl;

import java.net.InetSocketAddress;
import java.net.Proxy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class M {

    /* renamed from: a, reason: collision with root package name */
    public final C0404a f5873a;

    /* renamed from: b, reason: collision with root package name */
    public final Proxy f5874b;

    /* renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f5875c;

    public M(C0404a c0404a, Proxy proxy, InetSocketAddress socketAddress) {
        Intrinsics.d(socketAddress, "socketAddress");
        this.f5873a = c0404a;
        this.f5874b = proxy;
        this.f5875c = socketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof M)) {
            return false;
        }
        M m = (M) obj;
        return Intrinsics.areEqual(m.f5873a, this.f5873a) && Intrinsics.areEqual(m.f5874b, this.f5874b) && Intrinsics.areEqual(m.f5875c, this.f5875c);
    }

    public final int hashCode() {
        return this.f5875c.hashCode() + ((this.f5874b.hashCode() + ((this.f5873a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.f5875c + '}';
    }
}
