package aj;

import Wi.d;
import gj.InterfaceC3400a;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: aj.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1156b implements InterfaceC3400a {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1156b f19996a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC1156b[] f19997b;

    static {
        EnumC1156b enumC1156b = new EnumC1156b("INSTANCE", 0);
        f19996a = enumC1156b;
        f19997b = new EnumC1156b[]{enumC1156b, new EnumC1156b("NEVER", 1)};
    }

    public static void c(Throwable th2, d dVar) {
        dVar.c(f19996a);
        dVar.onError(th2);
    }

    public static EnumC1156b valueOf(String str) {
        return (EnumC1156b) Enum.valueOf(EnumC1156b.class, str);
    }

    public static EnumC1156b[] values() {
        return (EnumC1156b[]) f19997b.clone();
    }

    @Override // Xi.b
    public final boolean a() {
        return this == f19996a;
    }

    @Override // gj.InterfaceC3400a
    public final int b() {
        return 2;
    }

    @Override // gj.c
    public final void clear() {
    }

    @Override // Xi.b
    public final void dispose() {
    }

    @Override // gj.c
    public final boolean isEmpty() {
        return true;
    }

    @Override // gj.c
    public final boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // gj.c
    public final Object poll() {
        return null;
    }
}
