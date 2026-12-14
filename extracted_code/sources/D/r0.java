package D;

import android.view.View;
import android.widget.Magnifier;
import q1.InterfaceC4633e;

/* loaded from: classes3.dex */
public final class r0 implements p0 {

    /* renamed from: b, reason: collision with root package name */
    public static final r0 f2988b = new r0(0);

    /* renamed from: c, reason: collision with root package name */
    public static final r0 f2989c = new r0(1);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2990a;

    public /* synthetic */ r0(int i10) {
        this.f2990a = i10;
    }

    @Override // D.p0
    public final o0 a(View view, InterfaceC4633e interfaceC4633e) {
        switch (this.f2990a) {
            case 0:
                return new q0(new Magnifier(view));
            default:
                return new s0(new Magnifier(view));
        }
    }

    @Override // D.p0
    public final boolean b() {
        switch (this.f2990a) {
            case 0:
                return false;
            default:
                return true;
        }
    }
}
