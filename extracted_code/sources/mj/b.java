package mj;

import com.google.android.gms.internal.measurement.M8;

/* loaded from: classes4.dex */
public final class b implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    public final String f52078a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4326a f52079b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M8 f52080c;

    public b(M8 m8, String str, InterfaceC4326a interfaceC4326a) {
        this.f52080c = m8;
        this.f52078a = str;
        this.f52079b = interfaceC4326a;
    }

    @Override // mj.InterfaceC4326a
    public final void call(Object... objArr) {
        this.f52080c.b(this.f52078a, this);
        this.f52079b.call(objArr);
    }
}
