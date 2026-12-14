package Li;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import x8.AbstractC5192a;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f9854a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f9855b;

    /* renamed from: c, reason: collision with root package name */
    public final byte[] f9856c;

    public a(Charset charset) {
        Intrinsics.d(charset, "charset");
        this.f9854a = AbstractC5192a.N("[", charset);
        this.f9855b = AbstractC5192a.N("]", charset);
        this.f9856c = AbstractC5192a.N(",", charset);
    }
}
