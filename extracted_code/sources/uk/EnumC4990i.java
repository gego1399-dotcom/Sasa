package uk;

/* renamed from: uk.i, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC4990i implements Ak.r {
    CLASS(0),
    INTERFACE(1),
    ENUM_CLASS(2),
    /* JADX INFO: Fake field, exist only in values array */
    ENUM_ENTRY(3),
    ANNOTATION_CLASS(4),
    /* JADX INFO: Fake field, exist only in values array */
    OBJECT(5),
    COMPANION_OBJECT(6);


    /* renamed from: a, reason: collision with root package name */
    public final int f56294a;

    EnumC4990i(int i10) {
        this.f56294a = i10;
    }

    @Override // Ak.r
    public final int getNumber() {
        return this.f56294a;
    }
}
