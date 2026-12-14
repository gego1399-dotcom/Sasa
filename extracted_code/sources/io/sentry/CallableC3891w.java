package io.sentry;

import java.net.InetAddress;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* renamed from: io.sentry.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class CallableC3891w implements Callable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49677a;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f49677a) {
            case 0:
                return InetAddress.getLocalHost();
            default:
                return new ArrayList();
        }
    }
}
