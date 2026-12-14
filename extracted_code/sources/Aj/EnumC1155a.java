package aj;

import K0.c;
import Yi.d;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: aj.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1155a implements Xi.b {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1155a f19994a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC1155a[] f19995b;

    static {
        EnumC1155a enumC1155a = new EnumC1155a("DISPOSED", 0);
        f19994a = enumC1155a;
        f19995b = new EnumC1155a[]{enumC1155a};
    }

    public static void c(AtomicReference atomicReference) {
        Xi.b bVar;
        Xi.b bVar2 = (Xi.b) atomicReference.get();
        EnumC1155a enumC1155a = f19994a;
        if (bVar2 == enumC1155a || (bVar = (Xi.b) atomicReference.getAndSet(enumC1155a)) == enumC1155a || bVar == null) {
            return;
        }
        bVar.dispose();
    }

    public static void d(AtomicReference atomicReference, Xi.b bVar) {
        while (true) {
            Xi.b bVar2 = (Xi.b) atomicReference.get();
            if (bVar2 == f19994a) {
                if (bVar != null) {
                    bVar.dispose();
                    return;
                }
                return;
            } else {
                while (!atomicReference.compareAndSet(bVar2, bVar)) {
                    if (atomicReference.get() != bVar2) {
                        break;
                    }
                }
                return;
            }
        }
    }

    public static boolean e(AtomicReference atomicReference, Xi.b bVar) {
        Objects.requireNonNull(bVar, "d is null");
        while (!atomicReference.compareAndSet(null, bVar)) {
            if (atomicReference.get() != null) {
                bVar.dispose();
                if (atomicReference.get() == f19994a) {
                    return false;
                }
                c.J(new d("Disposable already set!"));
                return false;
            }
        }
        return true;
    }

    public static boolean f(Xi.b bVar, Xi.b bVar2) {
        if (bVar == null) {
            return true;
        }
        bVar2.dispose();
        c.J(new d("Disposable already set!"));
        return false;
    }

    public static EnumC1155a valueOf(String str) {
        return (EnumC1155a) Enum.valueOf(EnumC1155a.class, str);
    }

    public static EnumC1155a[] values() {
        return (EnumC1155a[]) f19995b.clone();
    }

    @Override // Xi.b
    public final boolean a() {
        return true;
    }

    @Override // Xi.b
    public final void dispose() {
    }
}
