package Yi;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.Serializable;

/* loaded from: classes4.dex */
public final class b extends com.bumptech.glide.d {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f18943e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f18944f;

    public /* synthetic */ b(int i10, Object obj) {
        this.f18943e = i10;
        this.f18944f = obj;
    }

    @Override // com.bumptech.glide.d
    public final com.bumptech.glide.d i(Serializable serializable) {
        switch (this.f18943e) {
            case 0:
                ((PrintStream) this.f18944f).print(serializable);
                break;
            default:
                ((PrintWriter) this.f18944f).print(serializable);
                break;
        }
        return this;
    }
}
