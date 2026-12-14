package Pl;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import kotlin.jvm.internal.Intrinsics;
import xe.C5200d;

/* loaded from: classes.dex */
public class f implements m {

    /* renamed from: f, reason: collision with root package name */
    public static final e f12513f = new e();

    /* renamed from: a, reason: collision with root package name */
    public final Class f12514a;

    /* renamed from: b, reason: collision with root package name */
    public final Method f12515b;

    /* renamed from: c, reason: collision with root package name */
    public final Method f12516c;

    /* renamed from: d, reason: collision with root package name */
    public final Method f12517d;

    /* renamed from: e, reason: collision with root package name */
    public final Method f12518e;

    public f(Class cls) {
        this.f12514a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        Intrinsics.c(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.f12515b = declaredMethod;
        this.f12516c = cls.getMethod("setHostname", String.class);
        this.f12517d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.f12518e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // Pl.m
    public final boolean a(SSLSocket sSLSocket) {
        return this.f12514a.isInstance(sSLSocket);
    }

    @Override // Pl.m
    public final boolean b() {
        boolean z5 = Ol.c.f11569e;
        return Zl.b.B();
    }

    @Override // Pl.m
    public final String c(SSLSocket sSLSocket) {
        if (this.f12514a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f12517d.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, kotlin.text.a.f50919a);
                }
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                Throwable cause = e11.getCause();
                if (!(cause instanceof NullPointerException) || !Intrinsics.areEqual(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    throw new AssertionError(e11);
                }
            }
        }
        return null;
    }

    @Override // Pl.m
    public final void d(SSLSocket sSLSocket, String str, List protocols) {
        Intrinsics.d(protocols, "protocols");
        if (this.f12514a.isInstance(sSLSocket)) {
            try {
                this.f12515b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.f12516c.invoke(sSLSocket, str);
                }
                Method method = this.f12518e;
                Ol.n nVar = Ol.n.f11589a;
                method.invoke(sSLSocket, C5200d.c(protocols));
            } catch (IllegalAccessException e10) {
                throw new AssertionError(e10);
            } catch (InvocationTargetException e11) {
                throw new AssertionError(e11);
            }
        }
    }
}
