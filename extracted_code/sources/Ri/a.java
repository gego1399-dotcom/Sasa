package Ri;

import java.nio.charset.MalformedInputException;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"LRi/a;", "Ljava/nio/charset/MalformedInputException;", "ktor-io"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* loaded from: classes4.dex */
public abstract class a extends MalformedInputException {

    /* renamed from: a, reason: collision with root package name */
    public final String f14553a;

    public a(String str) {
        super(0);
        this.f14553a = str;
    }

    @Override // java.nio.charset.MalformedInputException, java.lang.Throwable
    public final String getMessage() {
        return this.f14553a;
    }
}
