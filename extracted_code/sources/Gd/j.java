package gd;

/* loaded from: classes3.dex */
public enum j extends n {
    public j() {
        super("ALWAYS_TRUE", 0);
    }

    @Override // gd.h
    public final boolean apply(Object obj) {
        return true;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "Predicates.alwaysTrue()";
    }
}
