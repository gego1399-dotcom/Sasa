package androidx.compose.animation;

import B.A;
import B.AbstractC0130d;
import androidx.recyclerview.widget.LinearLayoutManager;
import q1.AbstractC4629a;
import q1.r;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final long f20661a;

    static {
        long j10 = LinearLayoutManager.INVALID_OFFSET;
        f20661a = (j10 & 4294967295L) | (j10 << 32);
    }

    public static InterfaceC4837r a(InterfaceC4837r interfaceC4837r, A a2, int i10) {
        if ((i10 & 1) != 0) {
            long j10 = 1;
            a2 = AbstractC0130d.i(400.0f, new r((j10 & 4294967295L) | (j10 << 32)), 1);
        }
        return AbstractC4629a.c(interfaceC4837r).d(new SizeAnimationModifierElement(a2));
    }
}
