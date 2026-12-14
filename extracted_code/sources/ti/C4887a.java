package ti;

import java.io.IOException;
import java.net.ConnectException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lti/a;", "Ljava/net/ConnectException;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: ti.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4887a extends ConnectException {

    /* renamed from: a, reason: collision with root package name */
    public final IOException f55238a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4887a(String message, IOException iOException) {
        super(message);
        Intrinsics.d(message, "message");
        this.f55238a = iOException;
    }

    @Override // java.lang.Throwable
    public final Throwable getCause() {
        return this.f55238a;
    }
}
