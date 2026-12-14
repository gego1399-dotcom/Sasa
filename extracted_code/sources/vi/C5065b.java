package vi;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import oi.C4526b;
import v6.C5027a;

/* renamed from: vi.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5065b {

    /* renamed from: a, reason: collision with root package name */
    public final C4526b f56851a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f56852b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f56853c;

    /* renamed from: d, reason: collision with root package name */
    public final C5027a f56854d;

    public C5065b(Mi.a key, C4526b client, Object pluginConfig) {
        Intrinsics.d(key, "key");
        Intrinsics.d(client, "client");
        Intrinsics.d(pluginConfig, "pluginConfig");
        this.f56851a = client;
        this.f56852b = pluginConfig;
        this.f56853c = new ArrayList();
        this.f56854d = new C5027a(7);
    }

    public final void a(InterfaceC5064a hook, Cj.i iVar) {
        Intrinsics.d(hook, "hook");
        this.f56853c.add(new C5068e(hook, iVar));
    }
}
