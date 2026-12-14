package Bk;

/* renamed from: Bk.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public enum EnumC0200a {
    NO_ARGUMENTS(3),
    /* JADX INFO: Fake field, exist only in values array */
    UNLESS_EMPTY(2),
    /* JADX INFO: Fake field, exist only in values array */
    ALWAYS_PARENTHESIZED(true, true);


    /* renamed from: a, reason: collision with root package name */
    public final boolean f2096a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f2097b;

    /* synthetic */ EnumC0200a(int i10) {
        this((i10 & 1) == 0, false);
    }

    EnumC0200a(boolean z5, boolean z6) {
        this.f2096a = z5;
        this.f2097b = z6;
    }
}
