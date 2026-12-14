package io.sentry.transport;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

/* loaded from: classes4.dex */
public final class j extends Authenticator {

    /* renamed from: a, reason: collision with root package name */
    public final String f49569a;

    /* renamed from: b, reason: collision with root package name */
    public final String f49570b;

    /* renamed from: c, reason: collision with root package name */
    public final String f49571c;

    public j(String str, String str2, String str3) {
        this.f49569a = str;
        this.f49570b = str2;
        this.f49571c = str3;
    }

    @Override // java.net.Authenticator
    public final PasswordAuthentication getPasswordAuthentication() {
        if (getRequestorType() != Authenticator.RequestorType.PROXY || !this.f49571c.equals(getRequestingHost())) {
            return null;
        }
        return new PasswordAuthentication(this.f49569a, this.f49570b.toCharArray());
    }
}
