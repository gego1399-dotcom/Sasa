package J5;

import com.braze.events.IEventSubscriber;
import com.braze.events.internal.a0;
import com.braze.events.internal.e0;
import com.braze.events.internal.f;
import com.braze.events.internal.f0;
import com.braze.events.internal.g;
import com.braze.events.internal.g0;
import com.braze.events.internal.h0;
import com.braze.events.internal.i;
import com.braze.events.internal.l;
import com.braze.events.internal.m;
import com.braze.events.internal.n;
import com.braze.events.internal.w;
import com.braze.events.internal.y;
import com.braze.events.internal.z;

/* loaded from: classes.dex */
public final /* synthetic */ class a implements IEventSubscriber {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8246a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.braze.events.a f8247b;

    public /* synthetic */ a(com.braze.events.a aVar, int i10) {
        this.f8246a = i10;
        this.f8247b = aVar;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) {
        switch (this.f8246a) {
            case 0:
                com.braze.events.a.a(this.f8247b, (g) obj);
                break;
            case 1:
                com.braze.events.a.a(this.f8247b, null, (Throwable) obj);
                break;
            case 2:
                com.braze.events.a.a(this.f8247b, (a0) obj);
                break;
            case 3:
                com.braze.events.a.a(this.f8247b, (n) obj);
                break;
            case 4:
                com.braze.events.a.a(this.f8247b, (f0) obj);
                break;
            case 5:
                com.braze.events.a.a(this.f8247b, (l) obj);
                break;
            case 6:
                com.braze.events.a.a(this.f8247b, (e0) obj);
                break;
            case 7:
                com.braze.events.a.a(this.f8247b, (y) obj);
                break;
            case 8:
                com.braze.events.a.a(this.f8247b, (m) obj);
                break;
            case 9:
                com.braze.events.a.a(this.f8247b, (w) obj);
                break;
            case 10:
                com.braze.events.a.a(this.f8247b, (com.braze.events.internal.a) obj);
                break;
            case 11:
                com.braze.events.a.a(this.f8247b, (com.braze.exceptions.b) obj);
                break;
            case 12:
                com.braze.events.a.a(this.f8247b, (f) obj);
                break;
            case 13:
                com.braze.events.a.a(this.f8247b, (com.braze.events.internal.d) obj);
                break;
            case 14:
                com.braze.events.a.a(this.f8247b, (com.braze.events.internal.e) obj);
                break;
            case 15:
                com.braze.events.a.a(this.f8247b, (z) obj);
                break;
            case 16:
                com.braze.events.a.a(this.f8247b, (h0) obj);
                break;
            case 17:
                com.braze.events.a.a(this.f8247b, (g0) obj);
                break;
            default:
                com.braze.events.a.a(this.f8247b, (i) obj);
                break;
        }
    }
}
