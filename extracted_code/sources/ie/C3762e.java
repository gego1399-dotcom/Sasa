package ie;

import com.google.android.recaptcha.internal.I7;
import ge.k;
import java.util.Comparator;
import le.p;

/* renamed from: ie.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3762e implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ I7 f47147a;

    public C3762e(I7 i72) {
        this.f47147a = i72;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C3759b c3759b = (C3759b) obj;
        C3759b c3759b2 = (C3759b) obj2;
        k.c((c3759b.f47141d == null || c3759b2.f47141d == null) ? false : true);
        return ((le.k) this.f47147a.f31783b).compare(new p(c3759b.f47141d, c3759b.f47139b.f51406a), new p(c3759b2.f47141d, c3759b2.f47139b.f51406a));
    }
}
