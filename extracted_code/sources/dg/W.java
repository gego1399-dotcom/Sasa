package dg;

import android.location.Location;
import com.incognia.internal.d7p;
import com.incognia.internal.tNn;
import com.incognia.internal.toE;
import com.incognia.internal.w5J;
import com.incognia.internal.zZe;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public final /* synthetic */ class W implements d7p {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42537a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f42538b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f42539c;

    public /* synthetic */ W(int i10, Object obj, Object obj2) {
        this.f42537a = i10;
        this.f42538b = obj;
        this.f42539c = obj2;
    }

    @Override // com.incognia.internal.d7p
    public final void run() {
        switch (this.f42537a) {
            case 0:
                tNn.W((tNn) this.f42538b, (toE) this.f42539c);
                break;
            case 1:
                w5J.b((tNn) this.f42538b, (Location) this.f42539c);
                break;
            default:
                zZe.b((Function1) this.f42538b, (zZe) this.f42539c);
                break;
        }
    }
}
