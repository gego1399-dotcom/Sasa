package io.flutter.plugin.common;

import Jh.g;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public final class a implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f47343a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b f47344b;

    public a(b bVar, g gVar) {
        this.f47344b = bVar;
        this.f47343a = gVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void error(String str, String str2, Object obj) {
        this.f47343a.a(this.f47344b.f47346b.f47341c.f(str, str2, obj));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void notImplemented() {
        this.f47343a.a(null);
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void success(Object obj) {
        this.f47343a.a(this.f47344b.f47346b.f47341c.b(obj));
    }
}
