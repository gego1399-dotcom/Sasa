package gd;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public abstract class n implements h {

    /* renamed from: a, reason: collision with root package name */
    public static final j f45293a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ n[] f45294b;

    static {
        j jVar = new j();
        f45293a = jVar;
        f45294b = new n[]{jVar, new n() { // from class: gd.k
            @Override // gd.h
            public final boolean apply(Object obj) {
                return false;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new n() { // from class: gd.l
            @Override // gd.h
            public final boolean apply(Object obj) {
                return obj == null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new n() { // from class: gd.m
            @Override // gd.h
            public final boolean apply(Object obj) {
                return obj != null;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static n valueOf(String str) {
        return (n) Enum.valueOf(n.class, str);
    }

    public static n[] values() {
        return (n[]) f45294b.clone();
    }
}
