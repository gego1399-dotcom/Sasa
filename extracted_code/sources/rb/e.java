package rb;

import android.content.Context;
import wj.InterfaceC5121a;

/* loaded from: classes.dex */
public final class e implements lb.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54593a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC5121a f54594b;

    public /* synthetic */ e(InterfaceC5121a interfaceC5121a, int i10) {
        this.f54593a = i10;
        this.f54594b = interfaceC5121a;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        switch (this.f54593a) {
            case 0:
                String packageName = ((Context) this.f54594b.get()).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
            default:
                return new j((Context) this.f54594b.get(), "com.google.android.datatransport.events", Integer.valueOf(j.f54605d).intValue());
        }
    }
}
