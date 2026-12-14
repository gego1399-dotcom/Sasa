package C5;

import com.braze.brazeplugin.BrazePlugin;
import com.braze.events.BrazeSdkAuthenticationErrorEvent;
import com.braze.events.IEventSubscriber;
import com.braze.events.internal.c0;
import com.braze.events.internal.y;
import com.braze.managers.y0;

/* loaded from: classes.dex */
public final /* synthetic */ class e implements IEventSubscriber {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2584a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2585b;

    public /* synthetic */ e(int i10, Object obj) {
        this.f2584a = i10;
        this.f2585b = obj;
    }

    @Override // com.braze.events.IEventSubscriber
    public final void trigger(Object obj) {
        switch (this.f2584a) {
            case 0:
                BrazePlugin.initPlugin$lambda$0((BrazePlugin) this.f2585b, (BrazeSdkAuthenticationErrorEvent) obj);
                break;
            case 1:
                com.braze.dispatch.h.a((com.braze.dispatch.h) this.f2585b, (com.braze.events.internal.dispatchmanager.c) obj);
                break;
            case 2:
                com.braze.managers.n.a((com.braze.managers.n) this.f2585b, (y) obj);
                break;
            case 3:
                y0.a((y0) this.f2585b, (com.braze.events.internal.p) obj);
                break;
            default:
                com.braze.triggers.managers.f.a((com.braze.triggers.managers.f) this.f2585b, (c0) obj);
                break;
        }
    }
}
