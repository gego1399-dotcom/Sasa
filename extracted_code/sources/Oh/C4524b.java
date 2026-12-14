package oh;

import io.flutter.plugin.common.MethodChannel;

/* renamed from: oh.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4524b implements d {

    /* renamed from: a, reason: collision with root package name */
    public final MethodChannel.Result f53533a;

    public C4524b(MethodChannel.Result result) {
        this.f53533a = result;
    }

    @Override // oh.d
    public final void b(Object obj, String str) {
        this.f53533a.error("sqlite_error", str, obj);
    }

    @Override // oh.d
    public final void success(Object obj) {
        this.f53533a.success(obj);
    }
}
