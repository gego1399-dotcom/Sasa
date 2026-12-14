package dc;

import G0.C0398g;
import com.google.android.gms.common.api.Status;

/* renamed from: dc.a1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2898a1 implements Fb.k {

    /* renamed from: a, reason: collision with root package name */
    public final Status f42048a;

    /* renamed from: b, reason: collision with root package name */
    public final int f42049b;

    /* renamed from: c, reason: collision with root package name */
    public final b1 f42050c;

    /* renamed from: d, reason: collision with root package name */
    public final C0398g f42051d;

    public C2898a1(Status status, int i10, b1 b1Var, C0398g c0398g) {
        this.f42048a = status;
        this.f42049b = i10;
        this.f42050c = b1Var;
        this.f42051d = c0398g;
    }

    public final String a() {
        int i10 = this.f42049b;
        if (i10 == 0) {
            return "Network";
        }
        if (i10 == 1) {
            return "Saved file on disk";
        }
        if (i10 == 2) {
            return "Default resource";
        }
        throw new IllegalStateException("Resource source is unknown.");
    }

    @Override // Fb.k
    public final Status getStatus() {
        return this.f42048a;
    }
}
