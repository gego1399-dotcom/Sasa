package com.braze.communication;

import com.braze.support.BrazeLogger;
import java.net.InetAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import kotlin.collections.C4073c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f extends SSLSocketFactory {

    /* renamed from: a, reason: collision with root package name */
    public final SSLSocketFactory f24354a;

    public f() {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.init(null, null, null);
        this.f24354a = sSLContext.getSocketFactory();
    }

    public final Socket a(Socket socket) {
        if (socket instanceof SSLSocket) {
            ArrayList arrayList = new ArrayList();
            SSLSocket sSLSocket = (SSLSocket) socket;
            C4073c g8 = A.g(sSLSocket.getSupportedProtocols());
            while (g8.hasNext()) {
                String str = (String) g8.next();
                if (!Intrinsics.areEqual(str, "SSLv3")) {
                    Intrinsics.checkNotNull(str);
                    arrayList.add(str);
                }
            }
            BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) this, BrazeLogger.Priority.f25328V, (Throwable) null, false, (Function0) new D5.e(0, arrayList), 6, (Object) null);
            sSLSocket.setEnabledProtocols((String[]) arrayList.toArray(new String[0]));
        }
        return socket;
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket() {
        Socket createSocket = this.f24354a.createSocket();
        Intrinsics.c(createSocket, "createSocket(...)");
        return a(createSocket);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getDefaultCipherSuites() {
        String[] defaultCipherSuites = this.f24354a.getDefaultCipherSuites();
        Intrinsics.c(defaultCipherSuites, "getDefaultCipherSuites(...)");
        return defaultCipherSuites;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final String[] getSupportedCipherSuites() {
        String[] supportedCipherSuites = this.f24354a.getSupportedCipherSuites();
        Intrinsics.c(supportedCipherSuites, "getSupportedCipherSuites(...)");
        return supportedCipherSuites;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public final Socket createSocket(Socket socket, String host, int i10, boolean z5) {
        Intrinsics.d(socket, "socket");
        Intrinsics.d(host, "host");
        Socket createSocket = this.f24354a.createSocket(socket, host, i10, z5);
        Intrinsics.c(createSocket, "createSocket(...)");
        return a(createSocket);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String host, int i10) {
        Intrinsics.d(host, "host");
        Socket createSocket = this.f24354a.createSocket(host, i10);
        Intrinsics.c(createSocket, "createSocket(...)");
        return a(createSocket);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(String host, int i10, InetAddress localHost, int i11) {
        Intrinsics.d(host, "host");
        Intrinsics.d(localHost, "localHost");
        Socket createSocket = this.f24354a.createSocket(host, i10, localHost, i11);
        Intrinsics.c(createSocket, "createSocket(...)");
        return a(createSocket);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress host, int i10) {
        Intrinsics.d(host, "host");
        Socket createSocket = this.f24354a.createSocket(host, i10);
        Intrinsics.c(createSocket, "createSocket(...)");
        return a(createSocket);
    }

    @Override // javax.net.SocketFactory
    public final Socket createSocket(InetAddress address, int i10, InetAddress localAddress, int i11) {
        Intrinsics.d(address, "address");
        Intrinsics.d(localAddress, "localAddress");
        Socket createSocket = this.f24354a.createSocket(address, i10, localAddress, i11);
        Intrinsics.c(createSocket, "createSocket(...)");
        return a(createSocket);
    }

    public static final String a(List list) {
        return "Enabling SSL protocols: " + list;
    }
}
