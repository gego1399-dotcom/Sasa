package com.incognia.internal;

import G0.H;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.Enumeration;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class wYG extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public static final wYG f38577b = new wYG();

    public wYG() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        NetworkInterface networkInterface = (NetworkInterface) obj;
        String name = networkInterface.getName();
        Enumeration<InetAddress> inetAddresses = networkInterface.getInetAddresses();
        Intrinsics.d(inetAddresses, "<this>");
        return new zVT(name, al.m.p2(al.m.o2(al.m.a2(new H(inetAddresses)), uyJ.f38304b)));
    }
}
