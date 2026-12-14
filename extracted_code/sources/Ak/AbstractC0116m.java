package Ak;

import java.util.Iterator;
import java.util.Map;

/* renamed from: Ak.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0116m extends AbstractC0115l implements y {

    /* renamed from: b, reason: collision with root package name */
    public C0114k f932b = C0114k.f928c;

    /* renamed from: c, reason: collision with root package name */
    public boolean f933c;

    public final void d(AbstractC0117n abstractC0117n) {
        D d7;
        if (!this.f933c) {
            this.f932b = this.f932b.clone();
            this.f933c = true;
        }
        C0114k c0114k = this.f932b;
        C0114k c0114k2 = abstractC0117n.f934a;
        c0114k.getClass();
        int i10 = 0;
        while (true) {
            d7 = c0114k2.f929a;
            if (i10 >= d7.f859b.size()) {
                break;
            }
            c0114k.g((Map.Entry) d7.f859b.get(i10));
            i10++;
        }
        Iterator it = d7.c().iterator();
        while (it.hasNext()) {
            c0114k.g((Map.Entry) it.next());
        }
    }
}
