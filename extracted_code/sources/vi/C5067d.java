package vi;

import java.io.Closeable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import v6.C5027a;

/* renamed from: vi.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5067d implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final Mi.a f56859a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f56860b;

    /* renamed from: c, reason: collision with root package name */
    public final Function1 f56861c;

    /* renamed from: d, reason: collision with root package name */
    public Function0 f56862d;

    public C5067d(Mi.a key, Object config, Function1 function1) {
        Intrinsics.d(key, "key");
        Intrinsics.d(config, "config");
        this.f56859a = key;
        this.f56860b = config;
        this.f56861c = function1;
        this.f56862d = new C5027a(8);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f56862d.invoke();
    }
}
