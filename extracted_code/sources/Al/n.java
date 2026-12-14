package al;

import androidx.room.I;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class n implements k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20086a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20087b;

    public n(CharSequence charSequence) {
        this.f20087b = charSequence;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [Cj.h, kotlin.jvm.functions.Function2] */
    @Override // al.k
    public final Iterator iterator() {
        switch (this.f20086a) {
            case 0:
                return I.p1((Cj.h) this.f20087b);
            default:
                return new kotlin.text.e((CharSequence) this.f20087b);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public n(Function2 function2) {
        this.f20087b = (Cj.h) function2;
    }
}
