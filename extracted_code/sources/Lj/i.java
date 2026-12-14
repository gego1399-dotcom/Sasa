package lj;

import com.google.android.gms.internal.measurement.M8;
import mj.InterfaceC4326a;

/* loaded from: classes4.dex */
public final class i implements j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M8 f51506a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f51507b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4326a f51508c;

    public i(M8 m8, String str, InterfaceC4326a interfaceC4326a) {
        this.f51506a = m8;
        this.f51507b = str;
        this.f51508c = interfaceC4326a;
    }

    @Override // lj.j
    public final void destroy() {
        this.f51506a.b(this.f51507b, this.f51508c);
    }
}
