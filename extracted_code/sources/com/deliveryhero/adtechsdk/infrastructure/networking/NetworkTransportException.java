package com.deliveryhero.adtechsdk.infrastructure.networking;

import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/deliveryhero/adtechsdk/infrastructure/networking/NetworkTransportException;", "Ljava/io/IOException;", "sourceException", "<init>", "(Ljava/io/IOException;)V", "adtechsdk-core_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NetworkTransportException extends IOException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkTransportException(IOException sourceException) {
        super(sourceException.getMessage(), sourceException.getCause());
        Intrinsics.d(sourceException, "sourceException");
    }
}
